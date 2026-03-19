$ErrorActionPreference = "Stop"

$projectRoot = Split-Path -Parent $PSScriptRoot
$srcRoot = Join-Path $projectRoot "src"
$outRoot = Join-Path $projectRoot "out"
$libPattern = Join-Path $projectRoot "lib\*"

if (Test-Path $outRoot) {
    Remove-Item -Recurse -Force $outRoot
}

New-Item -ItemType Directory -Path $outRoot | Out-Null

$javaFiles = Get-ChildItem -Path $srcRoot -Recurse -Filter *.java | ForEach-Object { $_.FullName }

if ($javaFiles.Count -eq 0) {
    throw "Nenhum arquivo .java encontrado em $srcRoot"
}

javac -cp $libPattern -d $outRoot $javaFiles
