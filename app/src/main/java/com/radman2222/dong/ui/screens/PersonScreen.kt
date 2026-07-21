package com.radman2222.dong.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.radman2222.dong.R
import com.radman2222.dong.ui.navigation.Routes
import com.radman2222.dong.viewmodel.DongViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PersonScreen(
    navController: NavController,
    viewModel: DongViewModel,
    groupID: Int,
    personID: Int
) {
    LaunchedEffect(groupID, personID) {
        viewModel.loadPerson(groupID, personID)
    }

    val person by viewModel.selectedPerson.collectAsState()

    var showDeleteDialog by remember {
        mutableStateOf(false)
    }

    Scaffold(

        topBar = {

            TopAppBar(

                title = {
                    Text(
                        text = person?.name.orEmpty(),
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
                            navController.navigate(Routes.editPerson(groupID, personID))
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

        Column(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp),

            horizontalAlignment = Alignment.CenterHorizontally

        ) {

            Surface(
                modifier = Modifier.size(100.dp),
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primaryContainer
            ) {

                Box(
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = person?.name?.firstOrNull()?.uppercase() ?: "",
                        style = MaterialTheme.typography.displaySmall,
                        color = MaterialTheme.colorScheme.primary
                    )

                }

            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = person?.name.orEmpty(),
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Person ID: ${person?.id}",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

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
                    text = "Delete Person?",
                    style = MaterialTheme.typography.titleLarge
                )
            },

            text = {
                Text(
                    text = "This person will be removed from the group.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            },

            confirmButton = {

                TextButton(

                    onClick = {

                        showDeleteDialog = false

                        viewModel.deletePerson(groupID, personID)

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