package com.radman2222.dong.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.radman2222.dong.R
import com.radman2222.dong.viewmodel.DongViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditPersonScreen(
    navController: NavController,
    viewModel: DongViewModel,
    groupID: Int,
    personID: Int
) {

    LaunchedEffect(groupID, personID) {
        viewModel.loadPerson(groupID, personID)
    }

    val person by viewModel.selectedPerson.collectAsState()

    var personName by rememberSaveable(personID) {
        mutableStateOf(person?.name)
    }

    var showNameError by remember {
        mutableStateOf(false)
    }

    val hasChanges = personName != person?.name

    Scaffold(

        topBar = {

            TopAppBar(

                title = {
                    Text(
                        text = "Edit Person",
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

                }

            )

        }

    ) { padding ->

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 24.dp),

            horizontalAlignment = Alignment.CenterHorizontally

        ) {

            Spacer(Modifier.height(16.dp))

            Text(
                text = "Update the person's name",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(Modifier.height(24.dp))

            personName?.let { it1 ->
                OutlinedTextField(
                    value = it1,
                    shape = MaterialTheme.shapes.large,
                    onValueChange = {
                        personName = it

                        if (it.isNotBlank()) {
                            showNameError = false
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    label = {
                        Text("Person Name")
                    },
                    singleLine = true,
                    isError = showNameError,
                    supportingText = {
                        if (showNameError) {
                            Text("Person name is required.")
                        }
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        focusedLabelColor = MaterialTheme.colorScheme.primary,
                        cursorColor = MaterialTheme.colorScheme.primary
                    )
                )
            }

            Spacer(Modifier.weight(1f))

            HorizontalDivider(
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
            )

            Spacer(Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                OutlinedButton(

                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp),

                    border = ButtonDefaults.outlinedButtonBorder,

                    onClick = {
                        navController.popBackStack()
                    }

                ) {

                    Text(
                        text = "Cancel",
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

                        if (personName?.isBlank() ?: false) {

                            showNameError = true
                            return@Button

                        }

                        viewModel.updatePerson(
                            groupID,
                            personID,
                            personName?.trim()
                        )

                        navController.popBackStack()

                    }

                ) {

                    Text(
                        text = "Save Changes",
                        style = MaterialTheme.typography.labelLarge
                    )

                }

            }

            Spacer(Modifier.height(24.dp))

        }

    }

}