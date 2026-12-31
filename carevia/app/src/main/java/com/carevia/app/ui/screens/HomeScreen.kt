package com.carevia.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.carevia.app.data.model.CareSummary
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
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = "Welcome back, ${summary.patientName}",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
        )
        Card {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Upcoming appointments: ${summary.upcomingCount}",
                    style = MaterialTheme.typography.bodyLarge,
                )
                Text(
                    text = "Active reminders: ${summary.activeReminders}",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(top = 4.dp),
                )
            }
        }
        Button(onClick = onViewAppointments) {
            Text("View Appointments")
        }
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
