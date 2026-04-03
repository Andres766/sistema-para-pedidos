# Script para poblar la base de datos de Render con 10 usuarios y pedidos
$baseUrl = "http://localhost:8082"

Write-Host "Iniciando población de datos en Render..." -ForegroundColor Cyan

$productos = @("Laptop", "Mouse", "Teclado", "Monitor", "Audifonos", "Webcam", "Disco Duro", "Memoria RAM", "Silla Gamer", "Escritorio")
$tiposEnvio = @("ESTANDAR", "EXPRES", "INTERNACIONAL", "POR_DRON")

for ($i = 1; $i -le 10; $i++) {
    # 1. Registrar Usuario
    $userBody = @{
        id = [long]$i
        nombre = "Usuario $i"
        email = "usuario$i@ejemplo.com"
        direccion = "Calle $i #$i-$i"
    } | ConvertTo-Json
    
    Invoke-RestMethod -Uri "$baseUrl/usuarios/registrar" -Method Post -Body $userBody -ContentType "application/json" | Out-Null
    Write-Host "Usuario $i creado." -ForegroundColor Green

    # 2. Crear Pedido
    $pedidoId = [long](100 + $i)
    Invoke-RestMethod -Uri "$baseUrl/pedidos/crear?id=$pedidoId&usuarioId=$i" -Method Post | Out-Null
    Write-Host "Pedido $pedidoId creado para Usuario $i." -ForegroundColor Green

    # 3. Agregar Detalle
    $detalleBody = @{
        producto = $productos[$i-1]
        precioUnitario = [double](50000 * $i)
        cantidad = $i
    } | ConvertTo-Json
    Invoke-RestMethod -Uri "$baseUrl/pedidos/$pedidoId/agregar-detalle" -Method Post -Body $detalleBody -ContentType "application/json" | Out-Null

    # 4. Asignar Envío
    $envioBody = @{
        tipo = $tiposEnvio[$i % 4]
        peso = [double](2.5 * $i)
        volumen = [double](1.5 * $i)
    } | ConvertTo-Json
    Invoke-RestMethod -Uri "$baseUrl/envios/asignar/$pedidoId" -Method Post -Body $envioBody -ContentType "application/json" | Out-Null

    # 5. Registrar Pago
    $pagoId = [long](5000 + $i)
    $monto = [double](50000 * $i * $i)
    Invoke-RestMethod -Uri "$baseUrl/pagos/registrar/$pedidoId?id=$pagoId&monto=$monto&pedidoAsociado=PEDIDO-$pedidoId" -Method Post | Out-Null
    Write-Host "Pago $pagoId registrado para Pedido $pedidoId." -ForegroundColor Green
    Write-Host "----------------------------------------"
}

Write-Host "¡Base de datos poblada exitosamente en Render!" -ForegroundColor Yellow
