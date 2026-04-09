package com.suradi.stockscanner.data.dummy

import com.suradi.stockscanner.data.model.Stock

val dummyStocks = listOf(
    Stock(
        code = "BBCA",
        name = "Bank Central Asia",
        price = 9650.0,
        changePercent = 1.25,
        volume = 24500000,
        ma20 = 9500.0,
        ma50 = 9300.0,
        rsi = 62.4,
        signal = "Bullish"
    ),
    Stock(
        code = "BBRI",
        name = "Bank Rakyat Indonesia",
        price = 5150.0,
        changePercent = -0.80,
        volume = 38200000,
        ma20 = 5200.0,
        ma50 = 5100.0,
        rsi = 41.8,
        signal = "Watchlist"
    ),
    Stock(
        code = "TLKM",
        name = "Telkom Indonesia",
        price = 3780.0,
        changePercent = -1.10,
        volume = 19800000,
        ma20 = 3850.0,
        ma50 = 3920.0,
        rsi = 28.6,
        signal = "Oversold"
    ),
    Stock(
        code = "ASII",
        name = "Astra International",
        price = 4920.0,
        changePercent = 2.10,
        volume = 31000000,
        ma20 = 4800.0,
        ma50 = 4700.0,
        rsi = 67.1,
        signal = "Bullish"
    ),
    Stock(
        code = "MDKA",
        name = "Merdeka Copper Gold",
        price = 2240.0,
        changePercent = 3.45,
        volume = 44500000,
        ma20 = 2100.0,
        ma50 = 2050.0,
        rsi = 71.5,
        signal = "Overbought"
    )
)
