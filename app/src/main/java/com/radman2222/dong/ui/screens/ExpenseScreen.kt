package com.radman2222.dong.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import java.time.format.DateTimeFormatter
import java.util.Locale
import com.radman2222.dong.R
import com.radman2222.dong.ui.navigation.Routes
import com.radman2222.dong.util.formatMoney
import com.radman2222.dong.viewmodel.DongViewModel
import com.radman2222.dong.domain.Currency
import com.radman2222.dong.ui.theme.extraColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpensesScreen(
    navController: NavController,
    viewModel: DongViewModel,
    groupID: Int,
    expenseID: Int
) {

    LaunchedEffect(groupID) {
        viewModel.loadGroup(groupID)
    }

    val group by viewModel.selectedGroup.collectAsState()

    val currency = group?.currency ?: Currency.USD

    val formatter = remember {
        DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.ENGLISH)
    }

    LaunchedEffect(groupID, expenseID) {
        viewModel.loadExpense(groupID, expenseID)
    }

    val expense by viewModel.selectedExpense.collectAsState()

    var showDeleteDialog by remember {
        mutableStateOf(false)
    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {
                    Text(
                        text = "Expense",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                },

                navigationIcon = {

                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {

                        Icon(
                            painter = painterResource(R.drawable.ic_chevron_left),
                            contentDescription = "Back"
                        )

                    }

                },

                actions = {

                    IconButton(
                        onClick = {
                            navController.navigate(Routes.editExpense(groupID, expenseID))
                        }
                    ) {

                        Icon(
                            painter = painterResource(R.drawable.ic_pencil),
                            contentDescription = "Edit"
                        )

                    }

                    IconButton(
                        onClick = {
                            showDeleteDialog = true
                        }
                    ) {

                        Icon(
                            painter = painterResource(R.drawable.ic_trash),
                            contentDescription = "Delete",
                            tint = MaterialTheme.colorScheme.error
                        )

                    }

                }

            )

        }

    ) { padding ->

        LazyColumn(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp),

            verticalArrangement = Arrangement.spacedBy(20.dp)

        ) {

            item {

                Column {

                    Text(
                        text = expense?.title.orEmpty(),
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Spacer(Modifier.height(4.dp))

                    Text(
                        text = expense?.date?.format(formatter).orEmpty(),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

            }

            item {

                ElevatedCard(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.elevatedCardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        if (currency == Currency.IRT) {
                            Text(
                                text = expense?.amount?.formatMoney() + " " + currency.symbol,
                                style = MaterialTheme.typography.displaySmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        } else {
                            Text(
                                text = currency.symbol + expense?.amount?.formatMoney(),
                                style = MaterialTheme.typography.displaySmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }

                        Spacer(Modifier.height(8.dp))

                        Text(
                            text = "Total Expense",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

            }

            item {

                ExpenseSection("Paid by") {

                    Text(
                        text = expense?.purchaser?.name.orEmpty(),
                        style = MaterialTheme.typography.bodyLarge
                    )

                }

            }

            item {
                if (currency == Currency.IRT) {
                    ExpenseSection("Split") {

                        Text(
                            text = "Each participant owes ${expense?.share?.formatMoney() + " " + currency.symbol}",
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                } else {
                    ExpenseSection("Split") {

                        Text("Each participant owes ${currency.symbol + expense?.share
                            ?.formatMoney()}")
                    }
                }
            }

            item {

                ElevatedCard(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.elevatedCardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {

                    Column(
                        Modifier.padding(20.dp)
                    ) {

                        Text(
                            text = "Participants",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )

                        Spacer(Modifier.height(16.dp))

                        expense?.participants?.forEach {

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {

                                Surface(
                                    modifier = Modifier.size(36.dp),
                                    shape = CircleShape,
                                    color = MaterialTheme.extraColors.dongNavy300
                                ) {

                                    Box(
                                        contentAlignment = Alignment.Center
                                    ) {

                                        Text(
                                            text = it.name.first().uppercase(),
                                            style = MaterialTheme.typography.titleMedium,
                                            color = MaterialTheme.colorScheme.primary
                                        )

                                    }

                                }

                                Spacer(Modifier.width(12.dp))

                                Text(
                                    text = it.name,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurface
                                )

                            }
                        }
                    }
                }

            }

            if (expense?.note?.isNotBlank() ?: false) {

                item {

                    ElevatedCard(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.elevatedCardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    ) {

                        Column(
                            Modifier.padding(18.dp)
                        ) {

                            Text(
                                text = "Note",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary
                            )

                            Spacer(Modifier.height(10.dp))

                            Text(
                                text = expense!!.note.orEmpty(),
                                style = MaterialTheme.typography.bodyLarge
                            )

                        }

                    }

                }

            }

            item {

                Spacer(Modifier.height(40.dp))

            }

        }

        if (showDeleteDialog) {

            AlertDialog(

                containerColor = MaterialTheme.colorScheme.surface,

                onDismissRequest = {
                    showDeleteDialog = false
                },

                title = {
                    Text(
                        "Delete Expense?",
                        style = MaterialTheme.typography.titleLarge
                    )
                },

                text = {
                    Text(
                        text = "This action cannot be undone. This expense will be permanently deleted.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                },

                confirmButton = {

                    TextButton(

                        onClick = {

                            showDeleteDialog = false

                            viewModel.deleteExpense(groupID, expenseID)

                            navController.popBackStack()

                        }

                    ) {

                        Text(
                            text = "Delete",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.error
                        )

                    }

                },

                dismissButton = {

                    TextButton(

                        onClick = {
                            showDeleteDialog = false
                        }

                    ) {

                        Text(
                            text = "Cancel",
                            style = MaterialTheme.typography.labelLarge
                        )

                    }

                }

            )

        }

    }

}

@Composable
fun ExpenseSection(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(
            Modifier.padding(20.dp)
        ) {

            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(Modifier.height(16.dp))

            content()
        }
    }
}