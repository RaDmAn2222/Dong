package com.radman2222.dong.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImage
import com.radman2222.dong.R
import com.radman2222.dong.domain.Currency
import com.radman2222.dong.storage.ImageStorage
import com.radman2222.dong.ui.navigation.Routes
import com.radman2222.dong.viewmodel.DongViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddGroupScreen(
    navController: NavController,
    viewModel: DongViewModel = viewModel()
) {

    var groupName by remember {
        mutableStateOf("")
    }

    var showNameError by remember {
        mutableStateOf(false)
    }

    var selectedCurrency by remember {
        mutableStateOf(viewModel.preferredCurrency.value)
    }

    var expanded by remember {
        mutableStateOf(false)
    }

    var imageUri by remember {
        mutableStateOf<Uri?>(null)
    }

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->

        imageUri = uri

    }

    val context = LocalContext.current

    val imageStorage = remember {

        ImageStorage(context)

    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                ),
                title = {
                    Text(
                        text = "Create Group",
                        style = MaterialTheme.typography.headlineSmall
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
                            contentDescription = "Back",
                            tint = MaterialTheme.colorScheme.onBackground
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

            Column(
                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    text = "Create a group for trips, apartments, dinners or any shared expenses.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(Modifier.height(40.dp))

            FilledIconButton(
                colors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ),
                modifier = Modifier.size(96.dp),
                shape = CircleShape,
                onClick = {
                    launcher.launch("image/*")
                }
            ) {

                if (imageUri == null) {

                    Icon(
                        painter = painterResource(R.drawable.ic_circle_plus),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer
                    )

                } else {

                    AsyncImage(
                        model = imageUri,
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )

                }

            }

            Spacer(Modifier.height(12.dp))

            Text(
                text = "Add Group Photo",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(Modifier.height(40.dp))

            OutlinedTextField(
                value = groupName,
                onValueChange = {
                    groupName = it
                    if (it.isNotBlank()) {
                        showNameError = false
                    }
                },
                isError = showNameError,
                label = { Text("Group Name") },
                supportingText = {
                    if (showNameError) {
                        Text("Group name is required.")
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Done
                ),
                shape = MaterialTheme.shapes.large
            )

            Spacer(modifier = Modifier.height(20.dp))

            @OptIn(ExperimentalMaterial3Api::class)
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = {
                    expanded = !expanded
                }
            ) {

                OutlinedTextField(
                    value = selectedCurrency.name,
                    onValueChange = {},
                    readOnly = true,
                    label = {
                        Text("Currency")
                    },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                    },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth(),
                    shape = MaterialTheme.shapes.large
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = {
                        expanded = false
                    },
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ) {

                    Currency.entries.forEach { currency ->

                        DropdownMenuItem(
                            text = {
                                Text(
                                    text = currency.name,
                                    
                                )
                            },
                            onClick = {
                                selectedCurrency = currency
                                expanded = false
                            }
                        )

                    }

                }
            }

            Spacer(Modifier.weight(1f))

            HorizontalDivider()

            Spacer(Modifier.height(24.dp))

            Button(

                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),

                shape = MaterialTheme.shapes.large,

                onClick = {
                    if (groupName.isBlank()) {
                        showNameError = true
                        return@Button
                    }

                    val imagePath = imageUri?.let {
                        imageStorage.saveGroupImage(it)
                    }

                    viewModel.addGroup(
                        groupName,
                        selectedCurrency,
                        imagePath
                    ) { groupId ->
                        navController.navigate(Routes.group(groupId)) {
                            popUpTo(Routes.AddGroup) {
                                inclusive = true
                            }
                        }
                    }

                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)

            ) {

                Text(
                    text = "Create Group",
                    style = MaterialTheme.typography.titleMedium
                )

            }

            Spacer(Modifier.height(24.dp))

        }

    }

}