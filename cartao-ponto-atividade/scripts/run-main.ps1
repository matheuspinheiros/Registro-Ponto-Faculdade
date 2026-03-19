$ErrorActionPreference = "Stop"

$projectRoot = Split-Path -Parent $PSScriptRoot
$outRoot = Join-Path $projectRoot "out"
$libPattern = Join-Path $projectRoot "lib\*"
$mainClass = "br.univille.cartaoponto.app.Main"

if (-not (Test-Path $outRoot)) {
    & (Join-Path $PSScriptRoot "compile.ps1")
}

java -cp "$outRoot;$libPattern" $mainClass
