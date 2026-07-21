package com.radman2222.dong.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.radman2222.dong.R
import com.radman2222.dong.domain.Currency
import com.radman2222.dong.storage.ImageStorage
import com.radman2222.dong.viewmodel.DongViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditGroupScreen(
    navController: NavController,
    viewModel: DongViewModel = viewModel(),
    groupID: Int
) {

    LaunchedEffect(groupID) {
        viewModel.loadGroup(groupID)
    }

    val group by viewModel.selectedGroup.collectAsState()

    var groupName by remember {
        mutableStateOf(group?.name)
    }

    var showNameError by remember {
        mutableStateOf(false)
    }

    var selectedCurrency by remember {
        mutableStateOf(group?.currency)
    }

    var expanded by remember {
        mutableStateOf(false)
    }

    var imageUri by remember {
        mutableStateOf<Uri?>(null)
    }

    val hasChanges =
        groupName != group?.name ||
                selectedCurrency != group?.currency ||
                imageUri != null

    val context = LocalContext.current

    val imageStorage = remember {
        ImageStorage(context)
    }

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        imageUri = uri
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,

        topBar = {
            TopAppBar(

                title = {
                    Text(
                        text = "Edit Group",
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

            Column(
                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    text = "Update your group's name, photo and default currency.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

            }

            Spacer(Modifier.height(40.dp))

            FilledIconButton(
                modifier = Modifier.size(96.dp),
                shape = CircleShape,
                colors = IconButtonDefaults.filledIconButtonColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.primary
                ),
                onClick = {
                    launcher.launch("image/*")
                }
            ) {

                when {

                    imageUri != null -> {

                        AsyncImage(
                            model = imageUri,
                            contentDescription = null,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )

                    }

                    group?.imagePath != null -> {

                        AsyncImage(
                            model = imageStorage.getGroupImage(group!!.imagePath),
                            contentDescription = null,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )

                    }

                    else -> {

                        Icon(
                            painter = painterResource(R.drawable.ic_circle_plus),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer
                        )

                    }

                }

            }

            Spacer(Modifier.height(12.dp))

            Text(
                text = "Change Photo",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(Modifier.height(40.dp))

            OutlinedTextField(
                value = groupName?: "",
                onValueChange = {

                    groupName = it

                    if (it.isNotBlank()) {
                        showNameError = false
                    }

                },
                isError = showNameError,
                label = {
                    Text("Group Name")
                },
                supportingText = {

                    if (showNameError) {

                        Text("Group name is required.")

                    }

                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    focusedLabelColor = MaterialTheme.colorScheme.primary,
                    cursorColor = MaterialTheme.colorScheme.primary
                ),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Done
                ),
                shape = MaterialTheme.shapes.large
            )

            Spacer(Modifier.height(20.dp))

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = {
                    expanded = !expanded
                }
            ) {

                OutlinedTextField(
                    value = selectedCurrency?.name ?: "",
                    onValueChange = {},
                    readOnly = true,
                    label = {
                        Text("Currency")
                    },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded)
                    },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        focusedLabelColor = MaterialTheme.colorScheme.primary,
                        cursorColor = MaterialTheme.colorScheme.primary
                    ),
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
                                    style = MaterialTheme.typography.bodyLarge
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

                        if (groupName?.isBlank() ?: false ) {

                            showNameError = true
                            return@Button

                        }

                        val imagePath = if (imageUri != null) {
                            imageStorage.saveGroupImage(imageUri!!)
                        } else {
                            group?.imagePath ?: ""
                        }

                        viewModel.updateGroup(
                            groupID = group?.id ?: 0,
                            name = groupName?: "",
                            currency = selectedCurrency?: viewModel.preferredCurrency.value,
                            imagePath = imagePath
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