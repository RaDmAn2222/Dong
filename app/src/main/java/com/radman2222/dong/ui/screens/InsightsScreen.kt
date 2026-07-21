package com.radman2222.dong.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.radman2222.dong.domain.Currency
import com.radman2222.dong.ui.components.BottomBar
import com.radman2222.dong.ui.components.InsightCard
import com.radman2222.dong.util.formatMoney
import com.radman2222.dong.viewmodel.DongViewModel

@Composable
fun InsightsScreen(
    navController: NavController,
    viewModel: DongViewModel = viewModel()
) {
    LaunchedEffect(Unit) {
        viewModel.loadInsights()
    }

    val totalUSD by viewModel.totalExpensesUSD.collectAsState()
    val totalIRT by viewModel.totalExpensesIRT.collectAsState()
    val biggestUSD by viewModel.biggestExpenseUSD.collectAsState()
    val biggestIRT by viewModel.biggestExpenseIRT.collectAsState()
    val averageUSD by viewModel.averageExpenseUSD.collectAsState()
    val averageIRT by viewModel.averageExpenseIRT.collectAsState()
    val topUSD by viewModel.whoPaidMostUSD.collectAsState()
    val topIRT by viewModel.whoPaidMostIRT.collectAsState()
    val activeGroup by viewModel.mostActiveGroup.collectAsState()

    Scaffold(

        bottomBar = {
            BottomBar(navController)
        },

        containerColor = MaterialTheme.colorScheme.background

    ) { padding ->

        LazyColumn(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp),

            verticalArrangement = Arrangement.spacedBy(16.dp)

        ) {

            item { Spacer(Modifier.height(16.dp)) }

            item {

                Text(
                    text = "Insights",
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.primary
                )

            }

            item {

                Text(
                    text = "Your spending statistics",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

            }

            item { Spacer(Modifier.height(8.dp)) }

            // ---------------- General ----------------

            item {

                SectionHeader("General")

            }

            item {

                InsightCard(
                    title = "Most Active Group",
                    value = activeGroup
                )

            }

            // ---------------- USD ----------------

            item {

                Spacer(Modifier.height(20.dp))

                SectionHeader("USD")

            }

            item {

                InsightCard(
                    title = "Total Spent",
                    value = "${Currency.USD.symbol}${totalUSD.formatMoney()}"
                )

            }

            item {

                InsightCard(
                    title = "Biggest Expense",
                    value = "${Currency.USD.symbol}${biggestUSD.formatMoney()}"
                )

            }

            item {

                InsightCard(
                    title = "Average Expense",
                    value = "${Currency.USD.symbol}${averageUSD.formatMoney()}"
                )

            }

            item {

                InsightCard(
                    title = "Top Spender",
                    value = topUSD
                )

            }

            // ---------------- IRT ----------------

            item {

                Spacer(Modifier.height(20.dp))

                SectionHeader("IRT")

            }

            item {

                InsightCard(
                    title = "Total Spent",
                    value = "${totalIRT.formatMoney()} ${Currency.IRT.symbol}"
                )

            }

            item {

                InsightCard(
                    title = "Biggest Expense",
                    value = "${biggestIRT.formatMoney()} ${Currency.IRT.symbol}"
                )

            }

            item {

                InsightCard(
                    title = "Average Expense",
                    value = "${averageIRT.formatMoney()} ${Currency.IRT.symbol}"
                )

            }

            item {

                InsightCard(
                    title = "Top Spender",
                    value = topIRT
                )

            }

            item {

                Spacer(Modifier.height(100.dp))

            }

        }

    }

}

@Composable
private fun SectionHeader(
    title: String
) {

    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.primary
        )
    ) {

        Text(
            text = title,
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 16.dp,
                    vertical = 14.dp
                ),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onPrimary
        )

    }

}