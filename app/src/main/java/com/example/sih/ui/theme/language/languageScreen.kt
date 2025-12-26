package com.example.sih.ui.theme.language


import com.example.sih.R

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

@Composable
fun LanguageScreen(navController: NavHostController) {

    // 1. State to hold the currently selected language
    var selectedLanguage by remember { mutableStateOf("English") }

    // 2. Conditional strings based on the selected language
    // This is the "if condition" you requested
    val titleText = if (selectedLanguage == "Hindi") {
        "भाषा"
    } else {
        "Language"
    }

    val subtitleText = if (selectedLanguage == "Hindi") {
        "अपने ऐप के लिए एक भाषा चुनें।"
    } else {
        "Select a language for your app."
    }

    val submitText = if (selectedLanguage == "Hindi") {
        "जमा करें"
    } else {
        "Submit"
    }

    val hindiText = "हिंदी"
    val englishText = "English"

    // 3. Main layout
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 32.dp, vertical = 64.dp), // Padding from screen edges
    ) {

        // --- Top Text ---
        Text(
            text = titleText,
            fontSize = 42.sp,
            fontWeight = FontWeight.Bold,
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = subtitleText,
            fontSize = 18.sp,
            color = Color.Gray
        )

//        Spacer(modifier = Modifier.height(128.dp)) // Space before selector

Column(
    modifier = Modifier
        .height(500.dp)
        .fillMaxWidth(),
    verticalArrangement = Arrangement.Center,
    horizontalAlignment = Alignment.CenterHorizontally
){
    LanguageSelector(
        hindiText = hindiText,
        englishText = englishText,
        selectedLanguage = selectedLanguage,
        onLanguageChange = { newLanguage ->
            selectedLanguage = newLanguage
        },
        modifier = Modifier.align(Alignment.CenterHorizontally)
//            .background(Color.Green)


    )

}

        Spacer(modifier = Modifier.weight(1f)) // Pushes the button to the bottom


        Button(
            onClick = { navController.navigate("selector") },
            shape = CircleShape,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF3F8CFF) // Blue from image
            ),
            modifier = Modifier
                .width(170.dp)
                .height(56.dp)
//                .align(Alignment.CenterHorizontally)
                .align(Alignment.End)
        ) {
            Text(
                modifier = Modifier
                    .width(108.dp)
                    .height(28.dp)
                    .padding(horizontal = 20.dp, vertical = 2.dp),
                text = submitText,
                textAlign = TextAlign.Center,
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = Color.White
            )
        }
    }
}

/**
 * A custom composable for the language toggle switch.
 */
@Composable
fun LanguageSelector(
    hindiText: String,
    englishText: String,
    selectedLanguage: String,
    onLanguageChange: (String) -> Unit,
    modifier: Modifier = Modifier,

) {
    Surface(
        shape = CircleShape,
        color = Color(0xFFEFEFF0),
        modifier = modifier.height(69.dp)
            .fillMaxWidth()
            .width(281.dp)

    ) {
        Row(
            modifier = Modifier.padding(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            LanguageToggleOption(
                text = hindiText,
                isSelected = selectedLanguage == "Hindi",
                onClick = { onLanguageChange("Hindi") },
                modifier = Modifier.weight(1f)
            )


            LanguageToggleOption(
                text = englishText,
                isSelected = selectedLanguage == "English",
                onClick = { onLanguageChange("English") },
                modifier = Modifier.weight(1f)
            )
        }
    }
}


@Composable
fun LanguageToggleOption(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // This Surface is either Blue (if selected) or Transparent (if not)
    Surface(
        shape = CircleShape,
        color = if (isSelected) Color(0xFF3F8CFF) else Color.Transparent, // Blue or transparent
        modifier = modifier
            .clip(CircleShape)
            .clickable(onClick = onClick)
    ) {
        Box(
            modifier = Modifier
                .width(142.dp)
                .height(69.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                modifier = Modifier,
                text = text,
                color = if (isSelected) Color.White else Color.Black,
//                fontWeight = FontWeight.SemiBold,
                fontSize = 24.sp,
                fontFamily = FontFamily(Font(R.font.sf_semibold)),
                fontWeight = FontWeight(590),
//                fontSize = 24.sp
            )
        }
    }
}




