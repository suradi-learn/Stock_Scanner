package com.suradi.stockscanner.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.suradi.stockscanner.data.dummy.dummyStocks
import com.suradi.stockscanner.data.model.Stock
import com.suradi.stockscanner.data.model.StockFilter
import com.suradi.stockscanner.ui.component.FilterChips
import com.suradi.stockscanner.ui.component.StockCard
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onFilterClick: () -> Unit = {},
    currentFilter: StockFilter = StockFilter(),
    ihsgValue: String = "7245.32",
    ihsgChange: String = "+45.21",
    ihsgChangePercent: String = "+0.63%",
    lastUpdated: String = "Update: 10 Apr 2026, 09:30 WIB",
    isLoadingIHSG: Boolean = false
) {
    var selectedFilter by remember { mutableStateOf(FilterType.ALL) }

    val filteredStocks = remember(selectedFilter) {
        applyFilter(dummyStocks, selectedFilter)
    }

    val isPositive = !ihsgChange.startsWith("-")

    val changeColor = if (isPositive) {
        Color (0xFF1B8A3C)
    } else {
        Color(0xFFC62828)
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Stock Scanner",
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color.White
                )
            )
        },
        containerColor = Color(0xFFF6F7FB)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF6F7FB))
                .padding(innerPadding)
                .padding(horizontal = 16.dp)
        ) {
            IHSGCard(
                ihsgValue = ihsgValue,
                ihsgChange = ihsgChange,
                ihsgChangePercent = ihsgChangePercent,
                lastUpdated = lastUpdated,
                isLoading = isLoadingIHSG,
                changeColor = changeColor
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = onFilterClick,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF1E3A5F),
                    contentColor = Color.White
                ),
                contentPadding = PaddingValues(vertical = 14.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Tune,
                    contentDescription = "Filter"
                )
                Text(
                    text = "  Buka Filter "
                )
            }

            Text(
                text = if (filteredStocks.isEmpty())
                    "Tidak ada saham yang sesuai filter"
                else
                    "Hasil Scan: ${filteredStocks.size} saham",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray,
                modifier = Modifier.padding(top = 12.dp)
            )

            LazyColumn(
                modifier = Modifier
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(vertical = 16.dp)
            ) {

                item {
                    Column{
                        Text(
                            text = "Menampilkan: ${selectedFilter.label}",
                            style = MaterialTheme.typography.labelLarge
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        FilterChips(
                            selectedFilter = selectedFilter,
                            onFilterSelected = { selectedFilter = it }
                        )
                    }
                }

                // LIST SAHAM
                items(filteredStocks) { stock ->
                    StockCard(
                        stock = stock,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
            }
        }
    }
}

fun applyFilter(stocks: List<Stock>, filter: FilterType): List<Stock> {
    return when (filter) {
        FilterType.ALL -> stocks

        FilterType.BREAKOUT -> {
            stocks.filter { it.breakout }
        }

        FilterType.OVERSOLD -> {
            stocks.filter { it.rsi < 30.0 }
        }

        FilterType.OVERBOUGHT -> {
            stocks.filter { it.rsi > 70.0 }
        }

        FilterType.BULLISH -> {
            stocks.filter { it.ma20 > it.ma50 }
        }
    }
}

@Composable
fun IHSGCard(
    ihsgValue: String,
    ihsgChange: String,
    ihsgChangePercent: String,
    lastUpdated: String,
    isLoading: Boolean,
    changeColor: Color
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 12.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp)
        ) {
            Text(
                text = "IHSG",
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFF1A1A1A)
            )

            Spacer(modifier = Modifier.height(10.dp))

            if (isLoading) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(20.dp),
                        strokeWidth = 2.dp
                    )

                    Spacer(modifier = Modifier.width(10.dp))

                    Text(
                        text = "Memuat data IHSG...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Gray
                    )
                }
            } else {
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.Bottom,
                ) {
                    Text(
                        text = ihsgValue,
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color(0xFF1E3A5F)
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Text(
                        text = ihsgChange,
                        style = MaterialTheme.typography.titleMedium,
                        color = changeColor,
                        modifier = Modifier.padding(bottom = 2.dp)
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Text(
                        text = ihsgChangePercent,
                        style = MaterialTheme.typography.titleMedium,
                        color = changeColor,
                        modifier = Modifier.padding(bottom = 2.dp)
                        )
                    }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = lastUpdated,
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF7A7A7A)
                )
            }
        }
    }
}