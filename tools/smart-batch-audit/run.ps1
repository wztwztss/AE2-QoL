param(
  [string]$JavaHome = 'E:\java17',
  [string]$Version = '4.5.0-fix34',
  [string]$MixinJar = 'E:\wzt\MC\PL genmulu\GT New Horizons 2.9.0_migrated\.minecraft\mods\+unimixins-all-1.7.10-0.3.1.jar'
)
$ErrorActionPreference = 'Stop'
$root=(Resolve-Path (Join-Path $PSScriptRoot '../..')).Path
$build=Join-Path $root 'build/audit-local'
if (!(Test-Path -LiteralPath $build)) { New-Item -ItemType Directory -Path $build | Out-Null }
$out=Join-Path $build ('smart-batch-regression-' + [Guid]::NewGuid().ToString())
New-Item -ItemType Directory -Path $out | Out-Null
if (!(Test-Path -LiteralPath $MixinJar -PathType Leaf)) { throw 'Set -MixinJar to local UniMixins jar' }
$cache=Join-Path $HOME '.gradle/caches/modules-2/files-2.1'
$cp=@((Join-Path $root "build/libs/AE2-QoL-$Version-dev.jar"),
      (Join-Path $root 'build/rfg/recompiled_minecraft-1.7.10.jar'),
      (Join-Path $root 'libs/appliedenergistics2-rv3-beta-1104-GTNH.jar'),
      $MixinJar)
foreach ($p in @('org.apache.logging.log4j/log4j-api/2.0-beta9-fixed','org.apache.logging.log4j/log4j-core/2.0-beta9-fixed','com.google.guava/guava/17.0','org.apache.commons/commons-lang3/3.3.2')) {
    $jar=Get-ChildItem -LiteralPath (Join-Path $cache $p) -Recurse -Filter '*.jar' -ErrorAction SilentlyContinue | Select-Object -First 1
    if ($jar) { $cp += $jar.FullName }
}
$classpath=$cp -join ';'
Push-Location -LiteralPath $out
try {
    & (Join-Path $JavaHome 'bin/javac.exe') -proc:none -encoding UTF-8 -cp $classpath -d . (Join-Path $PSScriptRoot 'SmartBatchRegression.java')
    if ($LASTEXITCODE -ne 0) { throw 'Regression compilation failed' }
    & (Join-Path $JavaHome 'bin/java.exe') -cp ('.;' + $classpath) SmartBatchRegression
    if ($LASTEXITCODE -ne 0) { throw 'Regression failed' }
    $ph = Join-Path $root 'libs/programmablehatches-0.3.0p1.jar'
    & (Join-Path $JavaHome 'bin/java.exe') -cp ('.;' + $classpath + ';' + $ph) SmartBatchRegression --with-ph
    if ($LASTEXITCODE -ne 0) { throw 'PH regression failed' }
    Write-Output "Regression artifacts: $out"
} finally { Pop-Location }
