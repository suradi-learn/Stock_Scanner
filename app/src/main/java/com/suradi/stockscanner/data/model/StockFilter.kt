package com.suradi.stockscanner.data.model

data class StockFilter(
    val minPrice: String = "",
    val maxPrice: String = "",
    val minVolume: String = "",
    val selectedTrend: String = "Semua",
    val maBullish: Boolean = false,
    val rsiOversold: Boolean = false,
    val rsiOverbought: Boolean = false,
    val breakout: Boolean = false
)