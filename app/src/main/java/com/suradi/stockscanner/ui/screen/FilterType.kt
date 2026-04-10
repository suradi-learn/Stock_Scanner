package com.suradi.stockscanner.ui.screen

enum class FilterType(val label: String) {
    ALL("All"),
    BREAKOUT("Breakout"),
    OVERSOLD("RSI < 30"),
    OVERBOUGHT("RSI > 70"),
    BULLISH("MA20 > MA50")
}