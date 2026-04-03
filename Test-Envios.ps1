# Test-Envios.ps1
$headers = @{
    "Content-Type" = "application/json"
}

Write-Host "--- 1. GET /envios/ejemplo ---"
$ejemplo = Invoke-RestMethod -Uri "http://localhost:8082/envios/ejemplo" -Method Get
$ejemplo | ConvertTo-Json -Depth 10

Write-Host "`n--- 2. POST /envios (ESTANDAR) ---"
$body1 = @{
    tipo = "ESTANDAR"
    peso = 3.0
    volumen = 2.0
} | ConvertTo-Json
$post1 = Invoke-RestMethod -Uri "http://localhost:8082/envios" -Method Post -Headers $headers -Body $body1
$post1 | ConvertTo-Json

Write-Host "`n--- 3. POST /envios (EXPRES) ---"
$body2 = @{
    tipo = "EXPRES"
    peso = 3.0
    volumen = 2.0
} | ConvertTo-Json
$post2 = Invoke-RestMethod -Uri "http://localhost:8082/envios" -Method Post -Headers $headers -Body $body2
$post2 | ConvertTo-Json

Write-Host "`n--- 4. POST /envios (INVALIDO) ---"
try {
    $body3 = @{
        tipo = "INVALIDO"
        peso = 3.0
        volumen = 2.0
    } | ConvertTo-Json
    Invoke-RestMethod -Uri "http://localhost:8082/envios" -Method Post -Headers $headers -Body $body3
} catch {
    $_.ErrorDetails.Message
}

Write-Host "`n--- 5. GET /envios ---"
$todos = Invoke-RestMethod -Uri "http://localhost:8082/envios" -Method Get
$todos | ConvertTo-Json -Depth 10
