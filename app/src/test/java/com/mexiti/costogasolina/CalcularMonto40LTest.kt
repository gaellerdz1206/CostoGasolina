package com.mexiti.costogasolina

import junit.framework.TestCase.assertEquals
import org.junit.Test
import java.text.NumberFormat

class CalcularMonto40LTest {

    @Test
    fun calcularMonto40l_22_35(){
        val precio = 22.35
        val cantLitros = 40.0
        val darPropina = false

        val montoEsperado = NumberFormat.getCurrencyInstance().format(894.0)
        val montoActual = calcularMonto(precio, cantLitros, darPropina, 0.0)

        assertEquals("El monto calculado no coincide", montoEsperado, montoActual)
    }
}