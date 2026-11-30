$ErrorActionPreference = 'Stop'
$sourceFiles = Get-ChildItem -Path .\src -Recurse -File -Filter *.java
if (-not $sourceFiles) {
    Write-Error 'No Java files found. Open the folder that contains the src directory.'
    exit 1
}
New-Item -ItemType Directory -Force -Path .\out | Out-Null
javac -d .\out $sourceFiles.FullName
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
Write-Host 'Compilation successful.' -ForegroundColor Green
