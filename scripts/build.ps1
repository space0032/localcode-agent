$ErrorActionPreference = 'Stop'
Push-Location "$PSScriptRoot\..\backend"
try { mvn clean package } finally { Pop-Location }
