package com.suradi.stockscanner.ui.component

import android.icu.text.DecimalFormat
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.suradi.stockscanner.data.model.Stock

@Composable
fun StockCard(
    stock: Stock,
    modifier: Modifier = Modifier
) {
    val priceFormat = DecimalFormat("#,##0.##")
    val volumeFormat = DecimalFormat("#,###")

    val changeColor = if (stock.changePercent >= 0) Color(0xFF1B8F3A) else Color(0xFFC62828)
    val signalText = when {
        stock.breakout -> "Breakout"
        stock.rsi < 30 -> "Oversold"
        stock.rsi > 70 -> "Overbought"
        stock.ma20 > stock.ma50 -> "Bullish"
        else -> "Neutral"
    }

    val signalColor = when (signalText) {
        "Breakout" -> Color(0xFF2E7D32)
        "Oversold" -> Color(0xFF1565C0)
        "Overbought" -> Color(0xFFE65100)
        "Bullish" -> Color(0xFF1B8F3A)
        else -> Color(0xFF6D4C41)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stock.code,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = stock.name,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Gray
                    )
                }

                SignalBadge(
                    text = signalText,
                    backgroundColor = signalColor.copy(alpha = 0.15f),
                    textColor = signalColor
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "Harga",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.Gray
                    )
                    Text(
                        text = "Rp ${priceFormat.format(stock.price)}",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "Perubahan",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.Gray
                    )
                    Text(
                        text = "${if (stock.changePercent >= 0) "+" else ""}${"%.2f".format(stock.changePercent)}%",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = changeColor
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            HorizontalDivider(color = Color(0xFFEAEAEA))
            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IndicatorItem(label = "MA20", value = priceFormat.format(stock.ma20))
                IndicatorItem(label = "MA50", value = priceFormat.format(stock.ma50))
                IndicatorItem(label = "RSI", value = "%.1f".format(stock.rsi))
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Volume: ${volumeFormat.format(stock.volume)}",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.DarkGray
            )
        }
    }
}
@Composable
fun IndicatorItem(
    label: String,
    value: String
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = Color.Gray
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun SignalBadge(
    text: String,
    backgroundColor: Color,
    textColor: Color
) {
    Box(
        modifier = Modifier
            .background(
                color = backgroundColor,
                shape = RoundedCornerShape(12.dp)
            )
            .padding(horizontal = 10.dp, vertical = 6.dp)
    ) {
        Text(
            text = text,
            color = textColor,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold
        )
    }
}

