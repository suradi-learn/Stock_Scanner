package com.suradi.stockscanner.data.model

data class Stock(
    val code: String,
    val name: String,
    val price: Int,
    val changePercent: Double,
    val volume: Int,
    val ma20: Double,
    val ma50: Double,
    val rsi: Double,
    val breakout: Boolean
)
