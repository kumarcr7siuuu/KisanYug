package com.example.sih.ui.theme.landing

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController


//@OptIn(ExperimentalMaterial3Api::class)




@Composable
fun MobileVerificationScreen(navController: NavHostController, phoneNumber: String) {
    var otpValues by remember { mutableStateOf(List(5) { "" }) }
    val focusRequesters = remember { List(5) { FocusRequester() } }
    var focusedIndex by remember { mutableStateOf(-1) }
    val maskedPhone = remember(phoneNumber) {
        if (OtpStore.isValidPhoneNumber(phoneNumber)) {
            "******" + phoneNumber.takeLast(4)
        } else "**********"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(29.dp))
        // Back arrow
        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = "Back",
            tint = Color.Black,
            modifier = Modifier
                .size(28.dp)
                .clickable { /* Handle back navigation */ }
        )

        Spacer(modifier = Modifier.height(180.dp))

        // Title
        Text(
            text = "Check your mobile",
            fontSize = 32.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Black,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Description text
        Text(
            text = "We sent a code to " + maskedPhone + " enter the 5 digit code mentioned in the message",
            fontSize = 16.sp,
            color = Color.Gray,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            lineHeight = 22.sp
        )

        Spacer(modifier = Modifier.height(48.dp))

        // OTP Input Fields
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally)
        ) {
            repeat(5) { index ->
                OTPInputField(
                    value = otpValues[index],
                    onValueChange = { newValue ->
                        if (newValue.length <= 1 && newValue.all { it.isDigit() }) {
                            val newOtpValues = otpValues.toMutableList()
                            newOtpValues[index] = newValue
                            otpValues = newOtpValues

                            // Auto-focus next field
                            if (newValue.isNotEmpty() && index < 4) {
                                focusRequesters[index + 1].requestFocus()
                            }
                        }
                    },
                    isFocused = focusedIndex == index,
                    focusRequester = focusRequesters[index],
                    onFocusChanged = { isFocused ->
                        focusedIndex = if (isFocused) index else -1
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(48.dp))

        // Submit Button
        Button(
            onClick = {
                val otpCode = otpValues.joinToString("")
                val expected = OtpStore.getOtpFor(phoneNumber)
                if (expected != null && otpCode == expected) {
                    navController.navigate("detail")
                }
            },
            modifier = Modifier
                .width(170.dp)
                .height(56.dp)
                .align(Alignment.CenterHorizontally),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF007AFF)
            ),
            shape = RoundedCornerShape(28.dp)
        ) {
            Text(
                text = "Submit",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        // Resend code text
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Haven't got the message? ",
                fontSize = 16.sp,
                color = Color.Gray
            )
            Text(
                text = "Resend Code",
                fontSize = 16.sp,
                color = Color(0xFF007AFF),
                modifier = Modifier.clickable {
                    // Handle resend code
                }
            )
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

// No fallback overload to avoid ambiguous resolutions in navigation usage

@Composable
fun OTPInputField(
    value: String,
    onValueChange: (String) -> Unit,
    isFocused: Boolean,
    focusRequester: FocusRequester,
    onFocusChanged: (Boolean) -> Unit
) {
    Box(
        modifier = Modifier
            .size(56.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFFF5F5F5))
            .border(
                width = 2.dp,
                color = if (isFocused) Color(0xFF007AFF) else Color.Transparent,
                shape = RoundedCornerShape(12.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .focusRequester(focusRequester)
                .onFocusChanged { focusState ->
                    onFocusChanged(focusState.isFocused)
                },
            textStyle = TextStyle(
                fontSize = 24.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Black,
                textAlign = TextAlign.Center
            ),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            cursorBrush = SolidColor(Color.Transparent),
            visualTransformation = PasswordVisualTransformation('●')
        )
    }
}

