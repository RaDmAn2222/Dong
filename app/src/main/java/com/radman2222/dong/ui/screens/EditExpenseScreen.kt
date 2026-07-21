package com.radman2222.dong.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.text.KeyboardOptions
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
import com.radman2222.dong.viewmodel.DongViewModel
import java.math.BigDecimal
import java.time.Instant
import java.time.ZoneId

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditExpenseScreen(
    navController: NavController,
    viewModel: DongViewModel,
    groupID: Int,
    expenseID: Int
) {

    LaunchedEffect(groupID, expenseID) {
        viewModel.loadExpense(groupID, expenseID)
        viewModel.loadPeople(groupID)
    }

    val expense by viewModel.selectedExpense.collectAsState()
    val people by viewModel.people.collectAsState()

    var title by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var purchaser by remember { mutableStateOf<Person?>(null) }
    var selectedDate by remember { mutableStateOf<java.time.LocalDate?>(null) }
    var note by remember { mutableStateOf("") }

    var purchaserExpanded by remember { mutableStateOf(false) }
    var showDatePicker by remember { mutableStateOf(false) }

    val selectedPeople = remember {
        mutableStateMapOf<Person, Boolean>()
    }

    var titleError by remember { mutableStateOf(false) }
    var amountError by remember { mutableStateOf(false) }
    var purchaserError by remember { mutableStateOf(false) }
    var participantsError by remember { mutableStateOf(false) }

    LaunchedEffect(expense, people) {

        expense?.let { exp ->

            title = exp.title
            amount = exp.amount.toPlainString()
            purchaser = exp.purchaser
            selectedDate = exp.date
            note = exp.note ?: ""

            selectedPeople.clear()

            val participantIds = exp.participants.map { it.id }.toSet()

            people.forEach { person ->
                selectedPeople[person] = person.id in participantIds
            }
        }
    }

    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis =
            selectedDate
                ?.atStartOfDay(ZoneId.systemDefault())
                ?.toInstant()
                ?.toEpochMilli()
    )

    if (showDatePicker) {

        DatePickerDialog(
            onDismissRequest = {
                showDatePicker = false
            },

            confirmButton = {

                TextButton(
                    onClick = {

                        datePickerState.selectedDateMillis?.let {

                            selectedDate = Instant
                                .ofEpochMilli(it)
                                .atZone(ZoneId.systemDefault())
                                .toLocalDate()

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

            DatePicker(state = datePickerState)

        }

    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        text = "Edit Expense",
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
                            contentDescription = null
                        )

                    }

                }

            )

        }

    ) { padding ->

        Text(
            text = "Update the expense details below.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(Modifier.height(32.dp))

        Column(

            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(padding)
                .padding(24.dp)

        ) {

            OutlinedTextField(
                value = title,
                onValueChange = {
                    title = it
                    if (it.isNotBlank()) titleError = false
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
                value = amount,
                onValueChange = {
                    amount = it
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

            ExposedDropdownMenuBox(
                expanded = purchaserExpanded,
                onExpandedChange = {
                    purchaserExpanded = !purchaserExpanded
                }
            ) {

                OutlinedTextField(
                    value = purchaser?.name ?: "",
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
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    shape = MaterialTheme.shapes.large
                ) {

                    people.forEach { person ->

                        DropdownMenuItem(
                            text = {
                                Text(person.name)
                            },
                            onClick = {
                                purchaser = person
                                purchaserExpanded = false
                                purchaserError = false
                            }
                        )

                    }

                }

            }

            if (purchaserError) {
                Text(
                    text = "Please select a purchaser.",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Spacer(Modifier.height(20.dp))

            Text(
                text = "Split Between",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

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
                                value = selectedPeople[person] ?: false,
                                onValueChange = {
                                    selectedPeople[person] = it
                                }
                            )
                            .padding(vertical = 10.dp),

                        verticalAlignment = Alignment.CenterVertically

                    ) {

                        Checkbox(
                            checked = selectedPeople[person] ?: false,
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

            if (participantsError) {
                Text(
                    text = "Select at least one participant.",
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Spacer(Modifier.height(20.dp))

            OutlinedTextField(
                value = selectedDate?.toString() ?: "",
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
                            painter = painterResource(R.drawable.ic_calendar),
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
                value = note,
                onValueChange = {
                    note = it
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

            val hasChanges =
                expense != null &&
                        (
                                title != expense!!.title ||
                                        amount != expense!!.amount.toPlainString() ||
                                        purchaser != expense!!.purchaser ||
                                        selectedDate != expense!!.date ||
                                        note != (expense!!.note ?: "") ||
                                        people.any { person ->
                                            (selectedPeople[person] ?: false) !=
                                                    expense!!.participants.contains(person)
                                        }
                                )

            Spacer(Modifier.height(20.dp))

            HorizontalDivider()

            Spacer(Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                OutlinedButton(

                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp),

                    onClick = {
                        navController.popBackStack()
                    }

                ) {

                    Text(
                        "Cancel",
                        style = MaterialTheme.typography.labelLarge
                    )

                }

                Button(

                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp),

                    enabled = hasChanges,

                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary,
                        disabledContainerColor = MaterialTheme.colorScheme.outline,
                        disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant
                    ),

                    onClick = {

                        val amountValue = amount.toBigDecimalOrNull()

                        titleError = title.isBlank()
                        amountError =
                            amountValue == null || amountValue <= BigDecimal.ZERO
                        purchaserError = purchaser == null
                        participantsError =
                            selectedPeople.none { it.value }

                        if (
                            titleError ||
                            amountError ||
                            purchaserError ||
                            participantsError
                        ) {
                            return@Button
                        }

                        viewModel.updateExpense(
                            groupID = groupID,
                            expenseID = expenseID,
                            title = title,
                            purchaser = purchaser,
                            participants = selectedPeople,
                            amount = amount,
                            date = selectedDate,
                            note = note
                        )

                        navController.popBackStack()

                    }

                ) {

                    Text(
                        "Save Changes",
                        style = MaterialTheme.typography.labelLarge
                    )

                }

            }

            Spacer(modifier = Modifier.height(20.dp))

        }

    }

}