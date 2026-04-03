# Script interactivo para probar la API de Pagos
# Asegúrate de que la aplicación Spring Boot esté corriendo en el puerto 8082

$baseUrl = "http://localhost:8082"

function Write-Header($text) {
    Write-Host "`n========================================" -ForegroundColor Cyan
    Write-Host " $text" -ForegroundColor White -BackgroundColor Blue
    Write-Host "========================================`n" -ForegroundColor Cyan
}

function Write-Success($text) {
    Write-Host "`n[OK] $text`n" -ForegroundColor Green
}

function Write-Error-Msg($text) {
    Write-Host "`n[ERROR] $text`n" -ForegroundColor Red
}

Clear-Host
Write-Header "SISTEMA DE PAGOS - TEST INTERACTIVO"

Write-Header "PASO 1: REGISTRAR USUARIO"
$userId = Read-Host "Ingresa el ID del usuario (ej. 1)"
$userName = Read-Host "Ingresa el nombre del usuario"
$userEmail = Read-Host "Ingresa el email del usuario"

$userBody = @{
    id = [long]$userId
    nombre = $userName
    email = $userEmail
} | ConvertTo-Json

try {
    $resUser = Invoke-RestMethod -Uri "$baseUrl/usuarios/registrar" -Method Post -Body $userBody -ContentType "application/json"
    Write-Success "Usuario registrado: $($resUser.nombre) (ID: $($resUser.id))"
} catch {
    Write-Error-Msg "No se pudo registrar el usuario. ¿Está corriendo el servidor?"
    exit
}

# 2. CREAR PEDIDO
Write-Header "PASO 2: CREAR PEDIDO"
$pedidoId = Read-Host "Ingresa el ID para el nuevo pedido (ej. 101)"

try {
    $resPedido = Invoke-RestMethod -Uri "$baseUrl/pedidos/crear?id=$pedidoId&usuarioId=$userId" -Method Post
    Write-Success $resPedido
} catch {
    Write-Error-Msg "Error al crear el pedido."
}

# 3. AGREGAR DETALLE AL PEDIDO
Write-Header "PASO 3: AGREGAR DETALLE AL PEDIDO"
$producto = Read-Host "Nombre del producto"
$precio = Read-Host "Precio unitario"
$cantidad = Read-Host "Cantidad"

$detalleBody = @{
    producto = $producto
    precio = [double]$precio
    cantidad = [int]$cantidad
} | ConvertTo-Json

try {
    $resDetalle = Invoke-RestMethod -Uri "$baseUrl/pedidos/$pedidoId/agregar-detalle" -Method Post -Body $detalleBody -ContentType "application/json"
    Write-Success $resDetalle
} catch {
    Write-Error-Msg "Error al agregar detalle."
}

# 4. ASIGNAR ENVÍO (POLIMORFISMO)
Write-Header "PASO 4: ASIGNAR ENVÍO (POLIMORFISMO)"
Write-Host "Tipos disponibles: ESTANDAR, EXPRES, INTERNACIONAL, POR_DRON"
$tipoEnvio = Read-Host "Tipo de envío"
$peso = Read-Host "Peso del paquete"
$volumen = Read-Host "Volumen del paquete"

$envioBody = @{
    tipo = $tipoEnvio
    peso = [double]$peso
    volumen = [double]$volumen
} | ConvertTo-Json

try {
    $resEnvio = Invoke-RestMethod -Uri "$baseUrl/envios/asignar/$pedidoId" -Method Post -Body $envioBody -ContentType "application/json"
    Write-Success "Envío asignado. Costo calculado: $($resEnvio.costoCalculado)"
} catch {
    Write-Error-Msg "Error al asignar envío. Verifica el tipo (ej. ESTANDAR)."
}

# 5. REGISTRAR PAGO (ENCAPSULAMIENTO)
Write-Header "PASO 5: REGISTRAR PAGO"
$pagoId = Read-Host "ID de la transacción de pago (ej. 5001)"
$montoPago = Read-Host "Monto a pagar (debe ser > 0)"

try {
    $resPago = Invoke-RestMethod -Uri "$baseUrl/pagos/registrar/$pedidoId?id=$pagoId&monto=$montoPago&pedidoAsociado=PEDIDO-$pedidoId" -Method Post
    Write-Success $resPago
} catch {
    Write-Error-Msg "Error al registrar el pago. Recuerda que el monto debe ser mayor a cero."
}

# 6. VER RESUMEN FINAL
Write-Header "PASO 6: RESUMEN FINAL DEL PEDIDO"
try {
    $pedidos = Invoke-RestMethod -Uri "$baseUrl/pedidos" -Method Get
    $miPedido = $pedidos | Where-Object { $_.id -eq $pedidoId }
    
    if ($miPedido) {
        Write-Host "----------------------------------------"
        Write-Host "RESUMEN DEL PEDIDO ID: $($miPedido.id)"
        Write-Host "USUARIO: $($miPedido.usuario.nombre)"
        Write-Host "ESTADO PAGO: $($miPedido.pago.estado)"
        Write-Host "ENVIO: $($miPedido.envio.tipo) (Costo: $($miPedido.envio.costoCalculado))"
        Write-Host "TOTAL PRODUCTOS: $($miPedido.total)"
        Write-Host "----------------------------------------"
    }
} catch {
    Write-Error-Msg "No se pudo obtener el resumen."
}

Write-Host "`n¡Prueba finalizada con éxito!`n" -ForegroundColor Yellow
