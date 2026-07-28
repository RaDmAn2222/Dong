package com.radman2222.dong.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.compose.foundation.layout.IntrinsicSize
import com.radman2222.dong.R
import com.radman2222.dong.domain.Currency
import com.radman2222.dong.domain.Group
import com.radman2222.dong.ui.components.EmptyExpenses
import com.radman2222.dong.ui.components.EmptyPeople
import com.radman2222.dong.ui.components.EmptyPayments
import com.radman2222.dong.ui.components.ExpenseCard
import com.radman2222.dong.ui.components.PaymentCard
import com.radman2222.dong.ui.components.PersonCard
import com.radman2222.dong.ui.navigation.Routes
import com.radman2222.dong.util.formatMoney
import com.radman2222.dong.viewmodel.DongViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GroupScreen(
    navController: NavController,
    viewModel: DongViewModel = viewModel(),
    groupID: Int
) {

    var selectedTab by remember {
        mutableIntStateOf(0)
    }

    var showDeleteDialog by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(groupID) {
        viewModel.loadGroup(groupID)
    }

    val group by viewModel.selectedGroup.collectAsState()

    group?.let {
        Scaffold(

            floatingActionButton = {

                if (selectedTab != 3) {

                    FloatingActionButton(
                        onClick = {

                            when (selectedTab) {
                                0, 1 -> {
                                    navController.navigate(Routes.addExpense(groupID))
                                    viewModel.clearAddExpenseUiState()
                                }
                                2 -> navController.navigate(Routes.addPerson(groupID))
                            }
                        },
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    ) {

                        Icon(
                            painter = painterResource(R.drawable.ic_circle_plus),
                            contentDescription = null
                        )

                    }

                }

            },

            bottomBar = {

                NavigationBar(
                    containerColor = MaterialTheme.colorScheme.surface
                ) {

                    NavigationBarItem(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        icon = {
                            Icon(
                                painter = painterResource(R.drawable.ic_eye),
                                contentDescription = "Overview"
                            )
                        },
                        label = {
                            Text("Overview")
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )

                    NavigationBarItem(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        icon = {
                            Icon(
                                painter = painterResource(R.drawable.ic_receipt),
                                contentDescription = "Expenses"
                            )
                        },
                        label = {
                            Text("Expenses")
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )

                    NavigationBarItem(
                        selected = selectedTab == 2,
                        onClick = { selectedTab = 2 },
                        icon = {
                            Icon(
                                painter = painterResource(R.drawable.ic_users),
                                contentDescription = "People"
                            )
                        },
                        label = {
                            Text("People")
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )

                    NavigationBarItem(
                        selected = selectedTab == 3,
                        onClick = { selectedTab = 3 },
                        icon = {
                            Icon(
                                painter = painterResource(R.drawable.ic_credit_card),
                                contentDescription = "Payments"
                            )
                        },
                        label = {
                            Text("Payments")
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )

                }

            }

        ) { padding ->

            Column(

                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)

            ) {

                TopAppBar(

                    title = {

                        Text(
                            text = group!!.name,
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
                                navController.navigate(Routes.editGroup(groupID))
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

                Box(
                    modifier = Modifier.weight(1f)
                ) {

                    when (selectedTab) {

                        0 -> OverviewTab(
                            navController = navController,
                            group = group,
                            onShowExpenses = { selectedTab = 1 },
                            onShowPayments = { selectedTab = 3 }
                        )

                        1 -> ExpensesTab(navController, group)

                        2 -> PeopleTab(navController, group)

                        3 -> PaymentsTab(navController, group)

                    }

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
                            text = "Delete Group?",
                            style = MaterialTheme.typography.titleLarge
                        )
                    },

                    text = {
                        Text(
                            text = "This action cannot be undone. All expenses and data in this group will be permanently deleted.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    },

                    confirmButton = {

                        TextButton(

                            onClick = {

                                showDeleteDialog = false

                                viewModel.removeGroup(groupID)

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

}

@Composable
private fun OverviewTab(
    navController: NavController,
    group: Group?,
    onShowExpenses: () -> Unit,
    onShowPayments: () -> Unit
) {
    if (group != null) {

        LazyColumn(

            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),

            verticalArrangement = Arrangement.spacedBy(20.dp)

        ) {

            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(IntrinsicSize.Min),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    ElevatedCard(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                        colors = CardDefaults.elevatedCardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Total Expenses",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Spacer(Modifier.height(8.dp))

                            val currency = group.currency
                            if (currency == Currency.IRT) {
                                Text(
                                    text = group.totalExpenses().formatMoney() + " " + currency.symbol,
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = MaterialTheme.colorScheme.secondary,
                                )
                            } else {
                                Text(

                                    text = currency.symbol + group.totalExpenses().formatMoney(),
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }
                        }
                    }

                    ElevatedCard(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                        colors = CardDefaults.elevatedCardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Total People",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Spacer(Modifier.height(8.dp))

                            Text(
                                text = group.people.size.toString(),
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }

            item {

                Text(
                    text = "Recent Expenses",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )

            }

            if (group.expenses.isEmpty()) {

                item {
                    EmptyExpenses()
                }

            } else {

                items(group.expenses.takeLast(3).reversed()) { expense ->

                    ExpenseCard(
                        expense = expense,
                        currency = group.currency,
                        onClick = {
                            navController.navigate(Routes.expense(group.id, expense.id))
                        }
                    )
                }
                item {
                    TextButton(
                        onClick = {
                            onShowExpenses()
                        }
                    ) {
                        if (group.expenses.size > 3) {
                            Text(
                                text = "See all",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                }
            }

            item {
                HorizontalDivider(
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                )
                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    text = "Recent Payments",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            val payments = group.calculatePayments()

            if (payments.isEmpty()) {

                item {
                    EmptyPayments()
                }

            } else {

                items(payments.takeLast(3).reversed()) { payment ->
                    PaymentCard(payment, group.currency)
                }

                item {
                    TextButton(
                        onClick = {
                            onShowPayments()
                        }
                    ) {
                        if (payments.size > 3) {
                            Text(
                                text = "See all",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                }
            }
        }
    }

}

@Composable
private fun ExpensesTab(navController: NavController, group: Group?) {
    if (group != null) {

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            if (group.expenses.isEmpty()) {

                item {
                    EmptyExpenses()
                }

            } else {

                items(group.expenses.reversed()) { expense ->

                    ExpenseCard(
                        expense = expense,
                        currency = group.currency,
                        onClick = {
                            navController.navigate(Routes.expense(group.id, expense.id))
                        }
                    )


                }
            }
        }
    }

}

@Composable
private fun PeopleTab(navController: NavController, group: Group?) {
    if (group != null) {

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            if (group.people.isEmpty()) {
                item {
                    EmptyPeople()
                }
            } else {

                items(group.people.toList().reversed()) { person ->

                    PersonCard(
                        person = person,
                        onClick = {
                            navController.navigate(Routes.person(group.id, person.id))
                        }
                    )

                }
            }
        }
    }

}

@Composable
private fun PaymentsTab(navController: NavController, group: Group?) {
    if (group != null) {

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            val payments = group.calculatePayments()

            if (payments.isEmpty()) {
                item {
                    EmptyPayments()
                }
            } else {

                items(group.calculatePayments().reversed()) { payment ->

                    PaymentCard(payment = payment, group.currency)

                }
            }
        }
    }

}