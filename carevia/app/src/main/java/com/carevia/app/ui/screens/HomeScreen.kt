package com.carevia.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.carevia.app.data.model.CareSummary
import com.carevia.app.ui.components.CareviaCard
import com.carevia.app.ui.components.PrimaryActionButton
import com.carevia.app.ui.components.SummaryStatCard
import com.carevia.app.ui.theme.CareviaTheme

@Composable
fun HomeScreen(
    summary: CareSummary,
    onViewAppointments: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = "Welcome back,",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Text(
                text = summary.patientName,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            SummaryStatCard(
                label = "Upcoming\nVisits",
                value = summary.upcomingCount.toString(),
                modifier = Modifier.weight(1f),
            )
            SummaryStatCard(
                label = "Active\nReminders",
                value = summary.activeReminders.toString(),
                modifier = Modifier.weight(1f),
            )
        }

        CareviaCard {
            Text(
                text = "Daily Care Tip",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
            )
            Text(
                text = "Keep a glass of water nearby and take your morning medications at the same time each day.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(top = 8.dp),
            )
        }

        PrimaryActionButton(
            text = "View My Appointments",
            onClick = onViewAppointments,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun HomeScreenPreview() {
    CareviaTheme {
        HomeScreen(
            summary = CareSummary(patientName = "Alex", upcomingCount = 2, activeReminders = 3),
            onViewAppointments = {},
        )
    }
}
