package com.example.sih.ui.theme.landing

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.sih.R

@Composable
fun LoginScreen(navController: NavHostController) {
    var phoneNumber by remember { mutableStateOf("") }
    val focusManager = LocalFocusManager.current

//    Column {
//
//    }
    Box(
        modifier = Modifier
            .fillMaxSize()
//            .imePadding()
            .background(Color.Gray),
        contentAlignment = Alignment.BottomCenter
    ) {
        Image(
            painter = painterResource(id = R.drawable.bg_landing),
            contentDescription = null,
            modifier = Modifier
                .height(920.dp)
                .width(412.dp),
            contentScale = ContentScale.Crop
        )
//        input column
        Column(
            modifier = Modifier
                .fillMaxWidth()
                // 1. Give the column a more reasonable height
                .fillMaxHeight(0.4f)
                .clip(RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp))
                .background(Color.White)
                // 2. Make the content area scrollable
                .verticalScroll(rememberScrollState())
                // 3. Apply padding for the keyboard *after* scrolling
                .imePadding()
                // 4. Add padding for the content itself
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
//            Column(
//                horizontalAlignment = Alignment.CenterHorizontally,
//                        modifier = Modifier
//                            .imePadding()
//
//            ) {

                Text(
                    text = "Welcome",
                    fontSize = 36.sp,
                    fontFamily = FontFamily(Font(R.font.sf_bold)),
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

            Spacer(modifier = Modifier.height(24.dp))

                // no Input
                OutlinedTextField(
                    value = phoneNumber,
                    onValueChange = {
                        if (it.length <= 10 && it.all { char -> char.isDigit() }) {
                            phoneNumber = it
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text(text = "Phone no.", fontFamily = FontFamily(Font(R.font.sf_semibold))) },
                    shape = RoundedCornerShape(12.dp),
                    colors = TextFieldDefaults.colors(
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent,
                        focusedContainerColor = Color(0xFFF0F0F0),
                        unfocusedContainerColor = Color(0xFFF0F0F0)
                    ),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number,
                        imeAction = ImeAction.Done
                    ),
                    keyboardActions = KeyboardActions(
                        onDone = {
                            focusManager.clearFocus()
                        }
                    )
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Sign In Button
                Button(
                    onClick = {
                        if (OtpStore.isValidPhoneNumber(phoneNumber)) {
                            // Generate/fetch fixed OTP for this phone (per requirement it's hardcoded)
                            val otp = OtpStore.getOtpFor(phoneNumber)
                            if (otp != null) {
                                navController.navigate("otp/$phoneNumber")
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF2979FF),
                        contentColor = Color.White
                    )
                ) {
                    Text("Sign in", fontSize = 16.sp, fontFamily = FontFamily(Font(R.font.sf_semibold)))
                }
        }
        }
    }
//}


