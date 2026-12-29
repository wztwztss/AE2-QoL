param(
  [string]$JavaHome = 'E:\java17',
  [string]$Version = '4.5.0-fix37',
  [string]$MixinJar = 'E:\wzt\MC\PL genmulu\GT New Horizons 2.9.0_migrated\.minecraft\mods\+unimixins-all-1.7.10-0.3.1.jar'
)
$ErrorActionPreference = 'Stop'
$root=(Resolve-Path (Join-Path $PSScriptRoot '../..')).Path
$build=Join-Path $root 'build/audit-local'
if (!(Test-Path -LiteralPath $build)) { New-Item -ItemType Directory -Path $build | Out-Null }
$out=Join-Path $build ('machindex-regression-' + [Guid]::NewGuid().ToString())
New-Item -ItemType Directory -Path $out | Out-Null
if (!(Test-Path -LiteralPath $MixinJar -PathType Leaf)) { throw 'Set -MixinJar to local UniMixins jar' }
$cache=Join-Path $HOME '.gradle/caches/modules-2/files-2.1'
$cp=@((Join-Path $root "build/libs/AE2-QoL-$Version-dev.jar"),
      (Join-Path $root 'build/rfg/recompiled_minecraft-1.7.10.jar'),
      (Join-Path $root 'libs/appliedenergistics2-rv3-beta-1104-GTNH.jar'),
      (Join-Path $root 'libs/gregtech-5.09.54.279.jar'),
      (Join-Path $root 'libs/gtnhlib-0.11.60.jar'),
      (Join-Path $root 'libs/modularui2-2.3.99-1.7.10.jar'),
      (Join-Path $root 'libs/modularui-1.3.5.jar'),
      (Join-Path $root 'libs/structurelib-1.4.47.jar'),
      $MixinJar)
foreach ($p in @('org.apache.logging.log4j/log4j-api/2.0-beta9-fixed','org.apache.logging.log4j/log4j-core/2.0-beta9-fixed','com.google.guava/guava/17.0','org.apache.commons/commons-lang3/3.3.2','com.google.code.gson/gson/2.2.4','it.unimi.dsi/fastutil/8.5.18','org.joml/joml/1.10.8','io.netty/netty-all/4.0.10.Final')) {
    $jar=Get-ChildItem -LiteralPath (Join-Path $cache $p) -Recurse -Filter '*.jar' -ErrorAction SilentlyContinue | Select-Object -First 1
    if ($jar) { $cp += $jar.FullName }
}
$classpath=$cp -join ';'
Push-Location -LiteralPath $out
try {
    & (Join-Path $JavaHome 'bin/javac.exe') -proc:none -encoding UTF-8 -cp $classpath -d . (Join-Path $PSScriptRoot 'MachIndexRegression.java')
    if ($LASTEXITCODE -ne 0) { throw 'Regression compilation failed' }
    & (Join-Path $JavaHome 'bin/java.exe') -cp ('.;' + $classpath) com.wztwzt.ae2_qof.machindex.network.MachIndexRegression
    if ($LASTEXITCODE -ne 0) { throw 'Regression failed' }
    $file=(Resolve-Path 'index-config/ae2_qof/machindex/cache.dat').Path
    $hash=(Get-FileHash -LiteralPath $file -Algorithm SHA256).Hash
    $lock=[IO.File]::Open($file,[IO.FileMode]::Open,[IO.FileAccess]::Read,[IO.FileShare]::Read)
    try {
        & (Join-Path $JavaHome 'bin/java.exe') -cp ('.;' + $classpath) com.wztwzt.ae2_qof.machindex.network.MachIndexRegression locked
        if ($LASTEXITCODE -ne 0) { throw 'Locked cache regression failed' }
    } finally { $lock.Dispose() }
    if ((Get-FileHash -LiteralPath $file -Algorithm SHA256).Hash -ne $hash) { throw 'Old cache hash changed' }
    Write-Output 'PASS locked cache SHA256 unchanged'
    Write-Output "Regression artifacts: $out"
} finally { Pop-Location }