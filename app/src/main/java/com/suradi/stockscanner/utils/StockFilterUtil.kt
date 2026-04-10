package com.suradi.stockscanner.utils

import com.suradi.stockscanner.data.model.Stock
import com.suradi.stockscanner.data.model.StockFilter
import kotlin.math.abs

fun filterStocks(
    stocks: List<Stock>,
    filter: StockFilter
): List<Stock> {
    return stocks.filter { stock ->
        val minPrice = filter.minPrice.toIntOrNull()
        val maxPrice = filter.maxPrice.toIntOrNull()
        val minVolume = filter.minVolume.toIntOrNull()

        val matchesMinPrice = minPrice == null || stock.price >= minPrice
        val matchesMaxPrice = maxPrice == null || stock.price <= maxPrice
        val matchesMinVolume = minVolume == null || stock.volume >= minVolume

        val matchesTrend = when (filter.selectedTrend) {
            "Uptrend" -> stock.ma20 > stock.ma50
            "Downtrend" -> stock.ma20 < stock.ma50
            "Sideways" -> abs(stock.ma20 - stock.ma50) < 1
            else -> true
        }

        val matchesMaBullish = !filter.maBullish || stock.ma20 > stock.ma50
        val matchesRsiOversold = !filter.rsiOversold || stock.rsi < 30
        val matchesRsiOverbought = !filter.rsiOverbought || stock.rsi > 70
        val matchesBreakout = !filter.breakout || stock.breakout

        matchesMinPrice &&
                matchesMaxPrice &&
                matchesMinVolume &&
                matchesTrend &&
                matchesMaBullish &&
                matchesRsiOversold &&
                matchesRsiOverbought &&
                matchesBreakout
    }
}