package com.suradi.stockscanner.data.model

data class Stock(
    val code: String,
    val name: String,
    val price: Double,
    val changePercent: Double,
    val volume: Long,
    val ma20: Double,
    val ma50: Double,
    val rsi: Double,
    val signal: String
)
