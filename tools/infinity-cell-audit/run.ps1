param([string]$JavaHome = 'E:\java17', [string]$Version = '4.5.0-fix32')
$ErrorActionPreference = 'Stop'
$root = (Resolve-Path (Join-Path $PSScriptRoot '../..')).Path
$build = Join-Path $root 'build/audit-local'
if (!(Test-Path -LiteralPath $build)) { New-Item -ItemType Directory -Path $build | Out-Null }
$out = Join-Path $build ('storage-regression-' + [Guid]::NewGuid().ToString())
New-Item -ItemType Directory -Path $out | Out-Null
$cache = Join-Path $HOME '.gradle/caches/modules-2/files-2.1'
$cp = @((Join-Path $root "build/libs/AE2-QoL-$Version-dev.jar"),
        (Join-Path $root 'build/rfg/recompiled_minecraft-1.7.10.jar'),
        (Join-Path $root 'libs/appliedenergistics2-rv3-beta-1104-GTNH.jar'),
        (Join-Path $root 'libs/thaumicenergistics-1.8.2-GTNH.jar'),
        (Join-Path $root 'libs/Thaumcraft-1.7.10-4.2.3.5.jar'))
foreach ($p in @('org.apache.logging.log4j/log4j-api/2.0-beta9-fixed','org.apache.logging.log4j/log4j-core/2.0-beta9-fixed','com.google.guava/guava/17.0','org.apache.commons/commons-lang3/3.3.2')) {
    $jar = Get-ChildItem -LiteralPath (Join-Path $cache $p) -Recurse -Filter '*.jar' -ErrorAction SilentlyContinue | Select-Object -First 1
    if ($jar) { $cp += $jar.FullName }
}
$classpath = $cp -join ';'
$javac = Join-Path $JavaHome 'bin/javac.exe'
$java = Join-Path $JavaHome 'bin/java.exe'
$probe = Join-Path $PSScriptRoot 'InfinityStorageRegression.java'
Push-Location -LiteralPath $out
try {
    & $javac -proc:none -encoding UTF-8 -cp $classpath -d . $probe
    if ($LASTEXITCODE -ne 0) { throw 'Regression compilation failed' }
    $main = 'cn.dancingsnow.aeinfinitycell.storage.InfinityStorageRegression'
    & $java -cp ('.;' + $classpath) $main $out normal
    if ($LASTEXITCODE -ne 0) { throw 'Regression failed' }
    $target = Join-Path $out 'locked/12345678-1111-2222-3333-123456789abc.dat'
    $before = (Get-FileHash -LiteralPath $target).Hash
    # Windows ReadWrite sharing deliberately excludes Delete sharing, forcing replacement failure.
    $lock = [IO.File]::Open($target, [IO.FileMode]::Open, [IO.FileAccess]::Read, [IO.FileShare]::ReadWrite)
    try {
        & $java -cp ('.;' + $classpath) $main $out locked
        if ($LASTEXITCODE -ne 0) { throw 'Locked-file regression failed' }
    } finally { $lock.Dispose() }
    if ($before -ne (Get-FileHash -LiteralPath $target).Hash) { throw 'Locked file hash changed' }
    Write-Output 'PASS locked original SHA256 unchanged'
    Write-Output "Regression artifacts: $out"
} finally { Pop-Location }