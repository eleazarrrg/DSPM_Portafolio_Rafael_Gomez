//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    // Variables del pasajero
    var nombre = ""
    var apellido = ""
    var edad = 0
    var genero = ""
    var tipoPago = ""
    var pasajeroRegistrado = false

    var opcion: Int

    do {
        println("\n===== MENÚ PRINCIPAL =====")
        println("1. Registrar pasajero")
        println("2. Realizar compra del boleto")
        println("3. Salir")
        print("Seleccione una opción: ")
        opcion = readLine()!!.toIntOrNull() ?: 0

        when (opcion) {
            1 -> {
                println("\n--- REGISTRO DE PASAJERO ---")
                print("Ingrese su nombre: ")
                nombre = readLine()!!.trim()

                print("Ingrese su apellido: ")
                apellido = readLine()!!.trim()

                print("Ingrese su edad: ")
                edad = readLine()!!.toIntOrNull() ?: 0

                print("Ingrese su género (M/F): ")
                genero = readLine()!!.trim().uppercase()

                pasajeroRegistrado = true
                println("\n✔ Pasajero registrado exitosamente.")
            }

            2 -> {
                if (!pasajeroRegistrado) {
                    println("\n⚠ Debe registrar un pasajero primero.")
                } else {
                    val precioBase = 20.00
                    var descuento = 0.0
                    var descripcionDescuento = "Sin descuento"

                    // Validar descuento por edad y género
                    when {
                        edad < 12 -> {
                            descuento = 0.05
                            descripcionDescuento = "5% (menor de 12 años)"
                        }
                        (genero == "F" && edad > 57) -> {
                            descuento = 0.15
                            descripcionDescuento = "15% (dama mayor de 57)"
                        }
                        (genero == "M" && edad > 62) -> {
                            descuento = 0.15
                            descripcionDescuento = "15% (caballero mayor de 62)"
                        }
                    }

                    val montoDescuento = precioBase * descuento
                    val precioFinal = precioBase - montoDescuento

                    println("\n--- TIPO DE PAGO ---")
                    println("1. Visa")
                    println("2. Clave")
                    println("3. Cheque")
                    println("4. Efectivo")
                    println("5. Transferencia bancaria")
                    print("Seleccione tipo de pago: ")

                    val opcionPago = readLine()!!.toIntOrNull() ?: 0
                    tipoPago = when (opcionPago) {
                        1 -> "Visa"
                        2 -> "Clave"
                        3 -> "Cheque"
                        4 -> "Efectivo"
                        5 -> "Transferencia Bancaria"
                        else -> "No especificado"
                    }

                    val nombreCompleto = "$nombre $apellido"

                    // Imprimir recibo
                    println("\n")
                    println("------- TRANSPORTE UTP S.A. -------")
                    println("       RUC: 01-2531-4507")
                    println()
                    println("        TERMINAL PRINCIPAL")
                    println()
                    println("CLIENTE  : $nombreCompleto")
                    println("EDAD     : $edad años")
                    println("GÉNERO   : ${if (genero == "F") "Femenino" else "Masculino"}")
                    println("DESCUENTO: $descripcionDescuento")
                    println("COSTO    : B/ ${"%.2f".format(precioFinal)}")
                    println("PAGO     : $tipoPago")
                    println()
                    println("        ¡BUEN VIAJE!")
                    println("-----------------------------------")
                }
            }

            3 -> println("\nSaliendo del sistema. ¡Hasta luego!")

            else -> println("\n⚠ Opción no válida. Intente de nuevo.")
        }

    } while (opcion != 3)
}