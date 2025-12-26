package com.example.sih.ui.theme.selectorScreen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.sih.R

// You can define an enum for clarity, or just use strings as I do below.
enum class UserRole {
    Farmer, Retailer, Consumer
}

@Composable
fun RoleSelectorScreen(navController: NavHostController) {
    // State to hold the currently selected role. Null means no selection.
    var selectedRole by remember { mutableStateOf<UserRole?>(null) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
        ) {
            Spacer(modifier = Modifier.height(18.dp))
            // Top Section: Title and Back Arrow
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "Join as",
                        style = TextStyle(
                            fontSize = 41.sp,
                            fontFamily = FontFamily(Font(R.font.sf_bold)),
                            fontWeight = FontWeight(590),
                            color = Color(0xFF000000),
                            )
                        ,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Select a role using the app.",
                        style = TextStyle(
                            fontSize = 19.sp,
                            fontFamily = FontFamily(Font(R.font.sf_semibold)),
                            fontWeight = FontWeight(590),
                            color = Color(0xFF000000),

                            )
                        ,
                        color = Color.Gray
                    )
                }
                IconButton(onClick = { /* TODO: Handle back navigation */ }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        modifier = Modifier.size(28.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(48.dp))

            // Role Cards
            RoleCard(
                title = "Farmer",
                description = "You have the power to list your harvest, set your own prices, and tell the story behind your food.",
                isSelected = selectedRole == UserRole.Farmer,
                // Only apply opacity if a selection has been made *and* this card is not it
                alpha = if (selectedRole != null && selectedRole != UserRole.Farmer) 0.5f else 1f,
                onClick = { selectedRole = UserRole.Farmer }
            )

            Spacer(modifier = Modifier.height(16.dp))

            RoleCard(
                title = "Retailer",
                description = "Use the platform to efficiently source a wide variety of products at wholesale prices.",
                isSelected = selectedRole == UserRole.Retailer,
                alpha = if (selectedRole != null && selectedRole != UserRole.Retailer) 0.5f else 1f,
                onClick = { selectedRole = UserRole.Retailer }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Note: The consumer description in your image is the same as the farmer's.
            // This code replicates that exactly.
            RoleCard(
                title = "Consumer",
                description = "You have the power to list your harvest, set your own prices, and tell the story behind your food.",
                isSelected = selectedRole == UserRole.Consumer,
                alpha = if (selectedRole != null && selectedRole != UserRole.Consumer) 0.5f else 1f,
                onClick = { selectedRole = UserRole.Consumer }
            )

            // Spacer to push the button to the bottom
            Spacer(modifier = Modifier.weight(1f))

            // Submit Button
            Button(
            onClick = {
                selectedRole?.let { role ->
                    navController.currentBackStackEntry?.savedStateHandle?.set("selected_role", role.name)
                }
                navController.navigate("login")
            },
                modifier = Modifier
                    .width(170.dp)
                    .height(56.dp)
                    .align(Alignment.End),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF3F8CFF) // Blue from image
                ),
                shape = RoundedCornerShape(28.dp),
                // Button is enabled only if a role is selected
                enabled = selectedRole != null
            ) {
                Text(
                    text = "Submit",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun RoleCard(
    title: String,
    description: String,
    isSelected: Boolean,
    alpha: Float,
    onClick: () -> Unit
) {
    // Determine border based on selection
    val border = if (isSelected) {
        BorderStroke(2.dp, color = Color(0xFF3F8CFF)) // Blue (primary) border
    } else {
        BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.5f)) // Default faint border
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer(alpha = alpha) // Apply the calculated opacity
            .clickable(onClick = onClick)
            .height(180.dp),
        shape = RoundedCornerShape(16.dp),
        border = border,
        shadowElevation = 4.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = title,
                style = TextStyle(
                    fontSize = 31.sp,
                    fontFamily = FontFamily(Font(R.font.sf_bold)),
                    fontWeight = FontWeight(590),
                    color = Color(0xFF000000),
                ),
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = description,
                style = TextStyle(
                    fontSize = 16.sp,
                    lineHeight = 18.08.sp,
                    fontFamily = FontFamily(Font(R.font.sf_medium)),
                    fontWeight = FontWeight(510),
                    color = Color(0x9C000000),

                    ),
                color = MaterialTheme.colorScheme.onSurfaceVariant // Softer than black
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Read more",
                color = MaterialTheme.colorScheme.primary, // Blue "Read more"
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.align(Alignment.End)
            )
        }
    }
}

