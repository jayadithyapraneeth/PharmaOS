package com.pharmaos.app.ui.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.pharmaos.app.core.theme.NavyPrimary
import com.pharmaos.app.core.theme.StatusDeliveredFg
import com.pharmaos.app.core.theme.StatusRejectedFg
import com.pharmaos.app.core.theme.SurfaceBackground
import com.pharmaos.app.core.theme.TextMuted
import com.pharmaos.app.core.theme.TextSecondary
import com.pharmaos.app.data.local.AppPreferences
import com.pharmaos.app.data.model.AppEnvironment
import com.pharmaos.app.data.model.UserAccount
import com.pharmaos.app.data.remote.ConnectionDiagnosticsResult
import com.pharmaos.app.ui.common.ConfirmationDialog
import com.pharmaos.app.ui.common.KeyValueRow
import com.pharmaos.app.ui.common.NoticeBanner
import com.pharmaos.app.ui.common.PharmaCard
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun SettingsScreen(
    environment: AppEnvironment,
    baseUrl: String,
    devBaseUrl: String,
    nearExpiryThresholdDays: Int,
    currentUser: UserAccount?,
    isTestingConnection: Boolean,
    connectionDiagnostics: ConnectionDiagnosticsResult?,
    onBack: () -> Unit,
    onChangeEnvironment: (AppEnvironment) -> Unit,
    onSaveDevBaseUrl: (String) -> Unit,
    onTestConnection: (String) -> Unit,
    onSaveThresholdDays: (Int) -> Unit,
    onResetDemoData: () -> Unit,
    onSwitchDemoRole: () -> Unit,
    onLogout: () -> Unit
) {
    var devUrlInput by remember(devBaseUrl) { mutableStateOf(devBaseUrl) }
    var thresholdFloat by remember(nearExpiryThresholdDays) { mutableFloatStateOf(nearExpiryThresholdDays.toFloat()) }
    var showResetConfirm by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Environment & Server Config") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(SurfaceBackground)
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            PharmaCard {
                Text("Execution Environment", style = MaterialTheme.typography.titleMedium, color = NavyPrimary)
                Spacer(Modifier.height(6.dp))
                Text(
                    "Switching mode isolates backend databases and clears active sessions to prevent cross-contamination.",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
                Spacer(Modifier.height(10.dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    FilterChip(
                        selected = environment == AppEnvironment.DEMO,
                        onClick = { onChangeEnvironment(AppEnvironment.DEMO) },
                        label = { Text("Demo Mode") }
                    )
                    FilterChip(
                        selected = environment == AppEnvironment.DEV_LIVE,
                        onClick = { onChangeEnvironment(AppEnvironment.DEV_LIVE) },
                        label = { Text("Dev Live Server") }
                    )
                    @Suppress("DEPRECATION")
                    FilterChip(
                        selected = environment == AppEnvironment.PROD_LIVE || environment == AppEnvironment.LIVE,
                        onClick = { onChangeEnvironment(AppEnvironment.PROD_LIVE) },
                        label = { Text("Prod Live (Railway)") }
                    )
                }
            }

            if (currentUser != null) {
                PharmaCard {
                    Text(
                        text = when (environment) {
                            AppEnvironment.DEV_LIVE -> "Active DEV LIVE Session"
                            AppEnvironment.PROD_LIVE, AppEnvironment.LIVE -> "Active PROD LIVE Session (Cloud)"
                            else -> "Active DEMO Session"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        color = NavyPrimary
                    )
                    Spacer(Modifier.height(6.dp))
                    KeyValueRow("User / Org", currentUser.organizationName)
                    KeyValueRow("Role", currentUser.role.displayName)
                    if (environment.isLive) {
                        KeyValueRow("Backend User ID", currentUser.effectiveLiveId)
                        KeyValueRow("Account Status", currentUser.accountStatus)
                        KeyValueRow("Doc Verification", currentUser.verificationStatus.label)
                    } else {
                        KeyValueRow("Demo Email", currentUser.email)
                    }
                    Spacer(Modifier.height(10.dp))
                    OutlinedButton(
                        onClick = onLogout,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Sign Out (${currentUser.effectiveLiveId})")
                    }
                }
            }

            PharmaCard {
                when (environment) {
                    AppEnvironment.PROD_LIVE, AppEnvironment.LIVE -> {
                        Text("Production Live Backend (Railway)", style = MaterialTheme.typography.titleMedium, color = NavyPrimary)
                        Spacer(Modifier.height(6.dp))
                        Text(
                            "Production mode connects to the hosted cloud Spring Boot backend.",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                        Spacer(Modifier.height(8.dp))
                        OutlinedTextField(
                            value = AppPreferences.PRODUCTION_BASE_URL,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Production Cloud Base URL") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(Modifier.height(10.dp))
                        OutlinedButton(
                            onClick = { onTestConnection(AppPreferences.PRODUCTION_BASE_URL) },
                            enabled = !isTestingConnection,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            if (isTestingConnection) {
                                CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                                Spacer(Modifier.width(6.dp))
                                Text("Testing...")
                            } else {
                                Text("Test Production Connection")
                            }
                        }
                    }
                    AppEnvironment.DEV_LIVE -> {
                        Text("Development Live Backend (Local Machine)", style = MaterialTheme.typography.titleMedium, color = NavyPrimary)
                        Spacer(Modifier.height(6.dp))
                        Text(
                            "Enter your development computer's local Wi-Fi IP address or ADB reverse host (e.g., http://192.168.1.100:8080/ or http://127.0.0.1:8080/).",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                        Spacer(Modifier.height(8.dp))
                        OutlinedTextField(
                            value = devUrlInput,
                            onValueChange = { devUrlInput = it },
                            label = { Text("Development Base URL") },
                            placeholder = { Text("http://127.0.0.1:8080/") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(Modifier.height(8.dp))
                        Text("Quick Presets", style = MaterialTheme.typography.labelSmall, color = TextMuted)
                        Spacer(Modifier.height(4.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            AssistChip(
                                onClick = { devUrlInput = "http://127.0.0.1:8080/" },
                                label = { Text("ADB Reverse (127.0.0.1:8080)") }
                            )
                            AssistChip(
                                onClick = { devUrlInput = "http://10.0.2.2:8080/" },
                                label = { Text("Emulator (10.0.2.2:8080)") }
                            )
                        }
                        Spacer(Modifier.height(10.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Button(
                                onClick = { onSaveDevBaseUrl(devUrlInput) },
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Save Dev URL")
                            }
                            OutlinedButton(
                                onClick = {
                                    onSaveDevBaseUrl(devUrlInput)
                                    onTestConnection(devUrlInput)
                                },
                                enabled = !isTestingConnection,
                                modifier = Modifier.weight(1f)
                            ) {
                                if (isTestingConnection) {
                                    CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                                    Spacer(Modifier.width(6.dp))
                                    Text("Testing...")
                                } else {
                                    Text("Test Connection")
                                }
                            }
                        }
                    }
                    AppEnvironment.DEMO -> {
                        Text("Demo Mode (Local Seeded Database)", style = MaterialTheme.typography.titleMedium, color = NavyPrimary)
                        Spacer(Modifier.height(6.dp))
                        Text(
                            "Demo mode uses local in-memory mock data with seeded manufacturers, brands, stockists, products, and orders. No external server requests are sent.",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                    }
                }

                if (connectionDiagnostics != null && environment.isLive) {
                    Spacer(Modifier.height(10.dp))
                    val statusColor = if (connectionDiagnostics.reachable) StatusDeliveredFg else StatusRejectedFg
                    NoticeBanner(
                        text = buildString {
                            append(connectionDiagnostics.summary)
                            if (!connectionDiagnostics.guidance.isNullOrBlank()) {
                                append("\n")
                                append(connectionDiagnostics.guidance)
                            }
                        },
                        isWarning = !connectionDiagnostics.reachable
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = if (connectionDiagnostics.reachable) {
                            "Endpoint reachable (${connectionDiagnostics.latencyMs}ms)"
                        } else {
                            "Server unreachable"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = statusColor
                    )
                }
            }

            PharmaCard {
                Text("Near-Expiry Alert Threshold", style = MaterialTheme.typography.titleMedium, color = NavyPrimary)
                Spacer(Modifier.height(4.dp))
                Text(
                    "Batches expiring within ${thresholdFloat.roundToInt()} days are flagged in inventory near-expiry alerts.",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
                Slider(
                    value = thresholdFloat,
                    onValueChange = { thresholdFloat = it },
                    valueRange = 7f..120f
                )
                OutlinedButton(onClick = { onSaveThresholdDays(thresholdFloat.roundToInt()) }) {
                    Text("Apply ${thresholdFloat.roundToInt()}-Day Threshold")
                }
            }

            PharmaCard {
                Text("Demonstration Controls", style = MaterialTheme.typography.titleMedium, color = NavyPrimary)
                Spacer(Modifier.height(8.dp))
                NoticeBanner(
                    text = "Resetting demo data restores all initial seeded manufacturers, brands, batches, reservations, orders, documents, and complaints (does not affect LIVE server data).",
                    isWarning = false
                )
                Spacer(Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = onSwitchDemoRole,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Switch Demo Role")
                    }
                    Button(
                        onClick = { showResetConfirm = true },
                        colors = ButtonDefaults.buttonColors(containerColor = StatusRejectedFg),
                        modifier = Modifier.weight(1f)
                    ) {
                        Text("Reset Demo Data")
                    }
                }
            }
        }
    }

    if (showResetConfirm) {
        ConfirmationDialog(
            title = "Reset All Demo Data?",
            message = "This will discard any demo orders, batch additions, cart items, document approvals, and complaint updates made during this session.",
            confirmLabel = "Reset Data",
            isDestructive = true,
            onConfirm = {
                showResetConfirm = false
                onResetDemoData()
            },
            onDismiss = { showResetConfirm = false }
        )
    }
}
