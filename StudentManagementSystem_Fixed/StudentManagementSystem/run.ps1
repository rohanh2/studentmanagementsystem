$ErrorActionPreference = 'Stop'
& .\compile.ps1
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
java -cp .\out com.example.sms.StudentManagementApp
