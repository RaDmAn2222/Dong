package com.radman2222.dong.ui.screens

import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.radman2222.dong.R
import com.radman2222.dong.viewmodel.DongViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(
    navController: NavController,
    viewModel: DongViewModel = viewModel()
) {

    val context = LocalContext.current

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

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        text = "About",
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
                .verticalScroll(rememberScrollState())
                .padding(24.dp)

        ) {

            Column(

                modifier = Modifier.fillMaxWidth(),

                horizontalAlignment = Alignment.CenterHorizontally

            ) {

                Image(
                    painter = painterResource(logo),
                    contentDescription = "Dong Logo",
                    modifier = Modifier.size(96.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Dong",
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.primary
                )

                Text(
                    text = "Version 1.0",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

            }

            Spacer(modifier = Modifier.height(32.dp))

            ElevatedCard(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        text = "Dong is a simple and intuitive expense-sharing application designed to help friends, families, roommates, and teams track shared expenses and settle balances effortlessly.",
                        style = MaterialTheme.typography.bodyLarge
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Create groups, record expenses, split costs fairly, and view the simplest payment suggestions to settle debts. Dong is built with a clean, modern interface to make managing shared finances quick, transparent, and stress-free.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                }

            }

            Spacer(modifier = Modifier.height(28.dp))

            HorizontalDivider()

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Developer",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "RaDmAn2222",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Contact",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "For feedback, bug reports, feature requests, or general inquiries:"
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedCard(
                modifier = Modifier.fillMaxWidth()
            ) {

                SelectionContainer {

                    Text(

                        text = "radmanhabibi2222@gmail.com",

                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {

                                val intent = Intent(Intent.ACTION_SENDTO).apply {

                                    data = "mailto:radmanhabibi2222@gmail.com".toUri()

                                    putExtra(
                                        Intent.EXTRA_SUBJECT,
                                        "Dong Feedback"
                                    )

                                }

                                context.startActivity(intent)

                            }
                            .padding(18.dp),

                        style = MaterialTheme.typography.bodyLarge,

                        color = MaterialTheme.colorScheme.primary

                    )

                }

            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Thank you for using Dong. Your feedback and suggestions help make every new version better.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(32.dp))

            HorizontalDivider()

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "© 2026 Dong • All rights reserved.",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

        }

    }

}