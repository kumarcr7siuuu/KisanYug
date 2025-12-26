package com.example.sih.ui.theme.landing

object OtpStore {
    // Hardcoded 5-digit OTP per requirements
    private const val fixedOtp: String = "12345"

    fun isValidPhoneNumber(phoneNumber: String): Boolean {
        return phoneNumber.length == 10 && phoneNumber.all { it.isDigit() }
    }

    fun getOtpFor(phoneNumber: String): String? {
        return if (isValidPhoneNumber(phoneNumber)) fixedOtp else null
    }
}


