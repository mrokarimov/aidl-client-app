@file:OptIn(ExperimentalMaterial3Api::class)

package com.ozodbek.aidlclientapp

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ozodbek.aidlclientapp.ipc.AppServiceConnection
import com.ozodbek.aidlclientapp.ui.theme.Bg
import com.ozodbek.aidlclientapp.ui.theme.CardBg
import com.ozodbek.aidlclientapp.ui.theme.Primary
import com.ozodbek.aidlclientapp.ui.theme.Secondary
import com.ozodbek.aidlclientapp.ui.theme.TextPrimary
import com.ozodbek.aidlclientapp.ui.theme.TextSecondary
import com.ozodbek.aidlserverapp.AppInfo
import com.ozodbek.aidlserverapp.IInstallCallback
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items

@Composable
fun ClientScreen(ipc: AppServiceConnection) {

    var apps by remember { mutableStateOf<List<AppInfo?>>(emptyList()) }
    var log by remember { mutableStateOf("Idle") }

    Scaffold(
        containerColor = Bg,
        topBar = {
            TopAppBar(
                title = { Text("AIDL Client", color = TextPrimary) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Bg)
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            Button(
                onClick = {
                    apps = ipc.service?.recommendedApps ?: emptyList()
                },
                enabled = ipc.service != null,
                colors = ButtonDefaults.buttonColors(containerColor = Primary)
            ) {
                Text("Load recommended apps")
            }

            // 🔥 GRID
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(
                    items = apps.filterNotNull(),
                    key = { it.packageName ?: it.hashCode() }
                ) { app ->
                    AppCard(
                        name = app.name ?: "Unknown",
                        pkg = app.packageName ?: "—",
                        rating = app.rating,
                        enabled = app.packageName != null,
                        onInstall = {
                            ipc.service?.installApp(
                                app.packageName,
                                object : IInstallCallback.Stub() {
                                    override fun onProgress(percent: Int) {
                                        log = "Installing ${app.name}: $percent%"
                                    }

                                    override fun onSuccess(packageName: String?) {
                                        log = "Installed: $packageName"
                                    }

                                    override fun onError(code: Int, message: String?) {
                                        log = "Error $code: $message"
                                    }
                                }
                            )
                        }
                    )
                }
            }

            Divider(color = TextSecondary.copy(alpha = 0.2f))

            Text("Log", color = TextSecondary)
            Text(log, color = Secondary)
        }
    }
}

@Composable
private fun AppCard(
    name: String,
    pkg: String,
    rating: Float,
    enabled: Boolean,
    onInstall: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = CardBg),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(name, color = TextPrimary, style = MaterialTheme.typography.titleMedium)
            Text(pkg, color = TextSecondary)
            Text("⭐ $rating", color = Secondary)

            Spacer(Modifier.height(6.dp))

            Button(
                enabled = enabled,
                onClick = onInstall,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Primary
                )
            ) {
                Text("Install")
            }
        }
    }
}
