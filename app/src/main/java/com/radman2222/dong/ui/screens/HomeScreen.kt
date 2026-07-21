package com.radman2222.dong.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
import com.radman2222.dong.ui.components.SearchBar
import com.radman2222.dong.R
import com.radman2222.dong.ui.components.BottomBar
import com.radman2222.dong.ui.components.EmptyGroups
import com.radman2222.dong.ui.components.GroupCard
import com.radman2222.dong.ui.navigation.Routes
import com.radman2222.dong.viewmodel.DongViewModel

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: DongViewModel = viewModel()
) {
    val groups by viewModel.groups.collectAsState()

    val searchQuery by viewModel.searchQuery.collectAsState()
    val filteredGroups by viewModel.filteredGroups.collectAsState()

    val notificationsEnabled by viewModel.notifications.collectAsState()

    val context = LocalContext.current

    val notificationPermissionLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.RequestPermission()
        ) { granted ->
            if (granted) {
                viewModel.setNotifications(true)
                Toast.makeText(
                    context,
                    "Notifications enabled",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                Toast.makeText(
                    context,
                    "Notification permission denied",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

    val themeMode by viewModel.themeMode.collectAsState()
    val logo = when (themeMode) {
        DongViewModel.ThemeMode.SYSTEM ->
            if (isSystemInDarkTheme())
                R.drawable.dong_logo_dark
            else
                R.drawable.dong_logo_light

        DongViewModel.ThemeMode.DARK ->
            R.drawable.dong_logo_dark

        DongViewModel.ThemeMode.LIGHT ->
            R.drawable.dong_logo_light
    }

    Scaffold(

        bottomBar = {

            BottomBar(navController)

        },

        floatingActionButton = {

            FloatingActionButton(
                onClick = {
                    navController.navigate(Routes.AddGroup)
                },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ) {

                Icon(
                    painter = painterResource(R.drawable.ic_circle_plus),
                    contentDescription = "Add Group"
                )

            }

        }

    ) { padding ->

        LazyColumn(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp),

            verticalArrangement = Arrangement.spacedBy(20.dp)

        ) {

            item {

                Spacer(modifier = Modifier.height(16.dp))

            }

            item {

                Row(

                    modifier = Modifier.fillMaxWidth(),

                    horizontalArrangement = Arrangement.SpaceBetween,

                    verticalAlignment = Alignment.CenterVertically

                ) {

                    Row(
                        modifier = Modifier.offset(x = (-16).dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {

                        Image(
                            painter = painterResource(logo),
                            contentDescription = "Dong Logo",
                            modifier = Modifier.size(82.dp)
                        )

                        Column(
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "Welcome to",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Text(
                                text = "Dong",
                                style = MaterialTheme.typography.headlineLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }


                    IconButton(
                        onClick = {
                            if (!notificationsEnabled) {

                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {

                                    if (
                                        ContextCompat.checkSelfPermission(
                                            context,
                                            Manifest.permission.POST_NOTIFICATIONS
                                        ) == PackageManager.PERMISSION_GRANTED
                                    ) {
                                        viewModel.setNotifications(true)
                                        Toast.makeText(
                                            context,
                                            "Notifications enabled",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    } else {
                                        notificationPermissionLauncher.launch(
                                            Manifest.permission.POST_NOTIFICATIONS
                                        )
                                    }

                                } else {
                                    // Android 12 and below
                                    viewModel.setNotifications(true)
                                    Toast.makeText(
                                        context,
                                        "Notifications enabled",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }

                            } else {
                                viewModel.setNotifications(false)
                                Toast.makeText(
                                    context,
                                    "Notifications disabled",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                    ) {
                        Icon(
                            painter = painterResource(
                                if (notificationsEnabled)
                                    R.drawable.ic_bell_on
                                else
                                    R.drawable.ic_bell
                            ),
                            contentDescription = "Notifications",
                            tint = if (notificationsEnabled)
                                MaterialTheme.colorScheme.primary
                            else
                                MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                }

            }

            item {

                SearchBar(
                    query = searchQuery,
                    onQueryChange = viewModel::setSearchQuery
                )

            }

            item {

                Text(
                    text = "Your Groups",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )

            }

            if (groups.isEmpty()) {

                item {
                    EmptyGroups()
                }

            } else if (filteredGroups.isEmpty()) {

                item {
                    Text(
                        text = "No groups found",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

            } else {

                items(filteredGroups.reversed()) { group ->
                    GroupCard(
                        group = group,
                        onClick = {
                            navController.navigate(Routes.group(group.id))
                        }
                    )
                }

            }

            item {

                Spacer(modifier = Modifier.height(100.dp))

            }

        }

    }

}