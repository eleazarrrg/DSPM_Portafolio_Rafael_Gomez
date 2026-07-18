# Registro de Pasajeros

Ejercicio de consola en Kotlin (sin interfaz gráfica) que simula el registro de un
pasajero y la compra de un boleto de transporte.

## Qué hace

- Registra los datos del pasajero (nombre, apellido, edad, género).
- Calcula el precio del boleto aplicando descuentos según edad y género
  (menores de 12 años, damas mayores de 57, caballeros mayores de 62).
- Permite elegir el tipo de pago (Visa, Clave, Cheque, Efectivo, Transferencia).
- Imprime un recibo final con el detalle de la compra.

## Tecnologías

- Kotlin puro (sin Android), ejecutado desde consola con `readLine()`.
- Lógica de menús con `when` y bucles `do-while`.

## Cómo correrlo

Abre `src/Main1.kt` en IntelliJ IDEA o Android Studio y ejecuta la función `main`.
