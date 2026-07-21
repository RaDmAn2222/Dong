package com.radman2222.dong.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.radman2222.dong.R
import com.radman2222.dong.viewmodel.DongViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddPersonScreen(
    navController: NavController,
    viewModel: DongViewModel,
    groupID: Int
) {

    var personName by rememberSaveable {
        mutableStateOf("")
    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {
                    Text(
                        text = "Add Person",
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
        Text(
            text = "Add a new member to this group.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(Modifier.height(12.dp))

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp),

            verticalArrangement = Arrangement.spacedBy(20.dp)

        ) {

            OutlinedTextField(
                value = personName,
                shape = MaterialTheme.shapes.large,
                onValueChange = {
                    personName = it
                },
                label = {
                    Text("Person Name")
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    focusedLabelColor = MaterialTheme.colorScheme.primary,
                    cursorColor = MaterialTheme.colorScheme.primary
                )
            )

            Spacer(modifier = Modifier.weight(1f))
            HorizontalDivider(
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
            )

            Spacer(Modifier.height(24.dp))

            Button(

                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),

                enabled = personName.isNotBlank(),

                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary,
                    disabledContainerColor = MaterialTheme.colorScheme.outline,
                    disabledContentColor = MaterialTheme.colorScheme.onSurfaceVariant
                ),

                onClick = {

                    viewModel.addPerson(personName.trim(), groupID)
                    navController.popBackStack()

                }

            ) {
                Text(
                    text = "Add Person",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }

    }

}