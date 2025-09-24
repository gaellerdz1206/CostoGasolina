package com.mexiti.costogasolina

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextInput
import com.mexiti.costogasolina.ui.theme.CostoGasolinaTheme
import org.junit.Rule
import org.junit.Test
import java.text.NumberFormat

class CalcularMonto40LUITest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun calcularMonto40l_22_35(){
        composeTestRule.setContent {
            CostoGasolinaTheme {
                CostGasLayout()
            }
        }

        // Simulamos entrada de datos
        composeTestRule.onNodeWithText("Gasolina por Litro")
            .performTextInput("22.35")
        composeTestRule.onNodeWithText("Litros")
            .performTextInput("40")

        // Verificamos resultado esperado
        val montoEsperado = NumberFormat.getCurrencyInstance().format(894.0)
        composeTestRule.onNodeWithText("Monto Total: 894.0")
            .assertExists()
    }
}