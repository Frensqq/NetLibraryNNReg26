package com.example.netlibrary.domain.model

data class OTPReq(
    val email: String
)
data class OTPReqResponse(
    val otpId: String
)



data class OTPRes(
    val otpId: String,
    val password: String
)
data class OTPResResponse(
    val token: String,
    val record: User
)