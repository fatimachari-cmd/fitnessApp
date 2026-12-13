package com.fatimachari.appfitness

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.fatimachari.appfitness.ui.theme.AppFitnessTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class FitnessAppNavigationTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun navegarEntrePantalles_canviaElContingutCorrectament() {
        composeTestRule.setContent {
            AppFitnessTheme {
                FitnessApp()
            }
        }

        // Pantalla inicial: Editar perfil
        composeTestRule.onNodeWithText("Editar perfil").assertIsDisplayed()
        composeTestRule.onNodeWithText("Dades personals").assertIsDisplayed()

        // Navegar a Pes
        composeTestRule.onNode(hasText("Pes") and hasClickAction()).performClick()
        composeTestRule.onNodeWithText("Registra un nou pes").assertIsDisplayed()
        composeTestRule.onNodeWithText("Pes actual").assertIsDisplayed()

        // Navegar a Exercicis
        composeTestRule.onNode(hasText("Exercicis") and hasClickAction()).performClick()
        composeTestRule.onNodeWithText("Entrenament").assertIsDisplayed()

        // Navegar a Rutina
        composeTestRule.onNode(hasText("Rutina") and hasClickAction()).performClick()
        composeTestRule.onNodeWithText("La meva rutina").assertIsDisplayed()

        // Tornar a Perfil
        composeTestRule.onNode(hasText("Perfil") and hasClickAction()).performClick()
        composeTestRule.onNodeWithText("Editar perfil").assertIsDisplayed()
    }
}
