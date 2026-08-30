$ErrorActionPreference = 'Stop'
$backend = Start-Process mvn -ArgumentList 'spring-boot:run' -WorkingDirectory "$PSScriptRoot\..\backend" -PassThru -WindowStyle Hidden
try { npm --prefix "$PSScriptRoot\..\frontend" run dev } finally { Stop-Process -Id $backend.Id -ErrorAction SilentlyContinue }
