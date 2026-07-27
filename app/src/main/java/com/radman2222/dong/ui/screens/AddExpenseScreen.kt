package com.radman2222.dong.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.radman2222.dong.R
import com.radman2222.dong.domain.Person
import com.radman2222.dong.ui.navigation.Routes
import com.radman2222.dong.viewmodel.DongViewModel
import java.math.BigDecimal
import java.time.Instant
import java.time.ZoneId

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddExpenseScreen(
    navController: NavController,
    viewModel: DongViewModel,
    groupID: Int
) {

    LaunchedEffect(groupID) {
        viewModel.loadPeople(groupID)
    }

    val people by viewModel.people.collectAsState()

    val uiState by viewModel.addExpenseUiState.collectAsState()

    var purchaserExpanded by remember {
        mutableStateOf(false)
    }

    var showDatePicker by remember {
        mutableStateOf(false)
    }

    var titleError by remember {
        mutableStateOf(false)
    }

    var amountError by remember {
        mutableStateOf(false)
    }

    var purchaserError by remember {
        mutableStateOf(false)
    }

    var participantsError by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(people) {
        viewModel.initializeExpenseParticipants(people)
    }

    val datePickerState = rememberDatePickerState()

    if (showDatePicker) {

        DatePickerDialog(

            onDismissRequest = {
                showDatePicker = false
            },

            confirmButton = {

                TextButton(

                    onClick = {

                        datePickerState.selectedDateMillis?.let { millis ->

                            val date = Instant
                                .ofEpochMilli(millis)
                                .atZone(ZoneId.systemDefault())
                                .toLocalDate()

                            viewModel.updateExpenseDateUiState(date)

                        }

                        showDatePicker = false

                    }

                ) {

                    Text("OK")

                }

            },

            dismissButton = {

                TextButton(

                    onClick = {

                        showDatePicker = false

                    }

                ) {

                    Text("Cancel")

                }

            }

        ) {

            DatePicker(
                state = datePickerState
            )

        }

    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        text = "Add Expense",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                },

                navigationIcon = {

                    IconButton(

                        onClick = {

                            viewModel.clearAddExpenseUiState()

                            navController.popBackStack()

                        }

                    ) {

                        Icon(
                            painter = painterResource(
                                R.drawable.ic_chevron_left
                            ),
                            contentDescription = "Back"
                        )

                    }

                }

            )

        }

    ) { padding ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(
                    rememberScrollState()
                )
                .padding(padding)
                .padding(24.dp)

        ) {

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            OutlinedTextField(
                value = uiState.title,
                onValueChange = {
                    viewModel.updateExpenseTitleUiState(it)
                    if (it.isNotBlank()) {
                        titleError = false
                    }
                },
                label = {
                    Text("Expense Name")
                },
                modifier = Modifier.fillMaxWidth(),
                isError = titleError,
                supportingText = {
                    if (titleError) {
                        Text("Expense name is required.")
                    }
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    focusedLabelColor = MaterialTheme.colorScheme.primary,
                    cursorColor = MaterialTheme.colorScheme.primary
                ),
                shape = MaterialTheme.shapes.large
            )

            Spacer(Modifier.height(20.dp))

            OutlinedTextField(
                value = uiState.amount,
                onValueChange = {
                    viewModel.updateExpenseAmountUiState(it)
                    amountError = false
                },
                label = {
                    Text("Amount")
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Decimal
                ),
                modifier = Modifier.fillMaxWidth(),
                isError = amountError,
                supportingText = {
                    if (amountError) {
                        Text("Enter a valid amount.")
                    }
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    focusedLabelColor = MaterialTheme.colorScheme.primary,
                    cursorColor = MaterialTheme.colorScheme.primary
                ),
                shape = MaterialTheme.shapes.large
            )

            Spacer(Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                TextButton(
                    onClick = {
                        navController.navigate(
                            Routes.addPerson(groupID)
                        )
                    }
                ) {

                    Text(
                        text = "+ Add Person",
                        style = MaterialTheme.typography.labelLarge
                    )

                }

            }

            Spacer(Modifier.height(8.dp))

            ExposedDropdownMenuBox(
                expanded = purchaserExpanded,
                onExpandedChange = {
                    purchaserExpanded = !purchaserExpanded
                }
            ) {

                OutlinedTextField(
                    value = uiState.purchaser?.name ?: "",
                    onValueChange = {},
                    readOnly = true,
                    label = {
                        Text("Purchaser")
                    },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth(),
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(
                            expanded = purchaserExpanded
                        )
                    },
                    isError = purchaserError,
                    supportingText = {
                        if (purchaserError) {
                            Text("Please select a purchaser.")
                        }
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        focusedLabelColor = MaterialTheme.colorScheme.primary,
                        cursorColor = MaterialTheme.colorScheme.primary
                    ),
                    shape = MaterialTheme.shapes.large
                )

                ExposedDropdownMenu(
                    expanded = purchaserExpanded,
                    onDismissRequest = {
                        purchaserExpanded = false
                    },
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ) {

                    people.forEach { person ->

                        DropdownMenuItem(
                            text = {
                                Text(person.name)
                            },
                            onClick = {

                                viewModel.updateExpensePurchaserUiState(person)

                                purchaserExpanded = false

                                purchaserError = false

                            }
                        )

                    }

                }

            }

            Spacer(Modifier.height(20.dp))

            Text(
                text = "Split Between",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            if (participantsError) {

                Spacer(Modifier.height(4.dp))

                Text(
                    text = "Select at least one participant.",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )

            }

            Spacer(Modifier.height(8.dp))

            people.forEach { person ->

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.background
                    )
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .toggleable(
                                value = uiState.participants[person] ?: false,
                                onValueChange = { checked ->

                                    viewModel.updateExpenseParticipantUiState(
                                        person,
                                        checked
                                    )

                                    participantsError = false

                                }
                            )
                            .padding(vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Checkbox(
                            checked = uiState.participants[person] ?: false,
                            onCheckedChange = null,
                            colors = CheckboxDefaults.colors(
                                checkedColor = MaterialTheme.colorScheme.primary
                            )
                        )

                        Spacer(Modifier.width(12.dp))

                        Text(
                            text = person.name,
                            style = MaterialTheme.typography.bodyLarge
                        )

                    }

                }

            }

            Spacer(Modifier.height(20.dp))

            OutlinedTextField(
                value = uiState.date?.toString() ?: "",
                onValueChange = {},
                readOnly = true,
                label = {
                    Text("Date (Optional)")
                },
                modifier = Modifier.fillMaxWidth(),
                trailingIcon = {

                    IconButton(
                        onClick = {
                            showDatePicker = true
                        }
                    ) {

                        Icon(
                            painter = painterResource(
                                R.drawable.ic_calendar
                            ),
                            contentDescription = "Select date"
                        )

                    }

                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    focusedLabelColor = MaterialTheme.colorScheme.primary,
                    cursorColor = MaterialTheme.colorScheme.primary
                ),
                shape = MaterialTheme.shapes.large
            )

            Spacer(Modifier.height(20.dp))

            OutlinedTextField(
                value = uiState.note,
                onValueChange = {
                    viewModel.updateExpenseNoteUiState(it)
                },
                label = {
                    Text("Note (Optional)")
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 100.dp),
                maxLines = 4,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    focusedLabelColor = MaterialTheme.colorScheme.primary,
                    cursorColor = MaterialTheme.colorScheme.primary
                ),
                shape = MaterialTheme.shapes.large
            )

            Spacer(Modifier.height(20.dp))

            HorizontalDivider()

            Spacer(Modifier.height(20.dp))

            Button(

                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),

                shape = MaterialTheme.shapes.large,

                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),

                onClick = {

                    val amountValue = uiState.amount.toBigDecimalOrNull()

                    titleError =
                        uiState.title.isBlank()

                    amountError =
                        amountValue == null ||
                                amountValue <= BigDecimal.ZERO

                    purchaserError =
                        uiState.purchaser == null

                    participantsError =
                        uiState.participants.none { it.value }

                    if (
                        titleError ||
                        amountError ||
                        purchaserError ||
                        participantsError
                    ) {
                        return@Button
                    }

                    val participants = mutableStateMapOf<Person, Boolean>().apply {
                        putAll(uiState.participants)
                    }

                    viewModel.addExpense(

                        groupID = groupID,

                        title = uiState.title,

                        purchaser = uiState.purchaser,

                        participants = participants,

                        amount = uiState.amount,

                        date = uiState.date,

                        note = uiState.note

                    ) {

                        viewModel.clearAddExpenseUiState()

                        navController.navigate(
                            Routes.group(groupID)
                        ) {

                            popUpTo(
                                Routes.group(groupID)
                            ) {
                                inclusive = false
                            }

                            launchSingleTop = true

                        }

                    }

                }

            ) {

                Text(
                    text = "Save Expense",
                    style = MaterialTheme.typography.titleMedium
                )

            }

            Spacer(
                modifier = Modifier.height(20.dp)
            )

        }

    }

}