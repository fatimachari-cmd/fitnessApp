package com.fatimachari.appfitness

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextClearance
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.fatimachari.appfitness.ui.screen.WeightTrackingScreen
import com.fatimachari.appfitness.ui.theme.AppFitnessTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class WeightTrackingIntegrationTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun afegirNouPes_actualitzaPesActualIAfegeixUnRegistre() {
        composeTestRule.setContent {
            AppFitnessTheme {
                WeightTrackingScreen(
                    pesActual = 60.0,
                    pesObjectiu = 58.0,
                    alçada = 170
                )
            }
        }

        // Comprovar pes actual inicial
        composeTestRule.onNodeWithText("60.0 kg").assertIsDisplayed()

        // Introduir un nou pes
        composeTestRule.onNodeWithText("Nou pes (kg)").performTextClearance()
        composeTestRule.onNodeWithText("Nou pes (kg)").performTextInput("62.5")

        // Fer clic al botó Guardar pes
        composeTestRule.onNodeWithText("Guardar pes").performClick()

        // Verificar que el pes actual s'ha actualitzat i que s'ha afegit un registre
        composeTestRule.onAllNodesWithText("62.5 kg").assertCountEquals(2)
        composeTestRule.onNodeWithText("60.0 kg").assertDoesNotExist()
    }
}
