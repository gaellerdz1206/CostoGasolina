package com.mexiti.costogasolina

import junit.framework.TestCase.assertEquals
import org.junit.Test
import java.text.NumberFormat

class CalcularMontoTest{

    @Test
    fun calcularMonto20l_23_94(){
        val precio = 24.93
        val cantLitros = 20.0
        val darPropina = false

        val montoEsperado = NumberFormat.getCurrencyInstance().format(498.6)
        val montoActual = calcularMonto(precio,cantLitros,darPropina,0.0)

        assertEquals("Comparación entre montos", montoEsperado, montoActual)

    }
}