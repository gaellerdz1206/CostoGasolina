package com.mexiti.costogasolina

import androidx.compose.ui.res.stringResource
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextInput
import com.mexiti.costogasolina.ui.theme.CostoGasolinaTheme
import org.junit.Rule
import org.junit.Test
import java.text.NumberFormat
import org.junit.Assert.*

class CalcularMontoUITest {
    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun calcularMonto20l_23_94(){
        composeTestRule.setContent {
            CostoGasolinaTheme {
                CostGasLayout()
            }
        }

        composeTestRule.onNodeWithText("Gasolina por Litro")
            .performTextInput("24.93")
        composeTestRule.onNodeWithText("Litros")
            .performTextInput("20")

        val montoEsperado = NumberFormat.getCurrencyInstance().format(498.6)
        composeTestRule.onNodeWithText("Monto Total:", substring = true)
            .assertExists()
        composeTestRule.onNodeWithText("894", substring = true)
            .assertExists()
    }
}