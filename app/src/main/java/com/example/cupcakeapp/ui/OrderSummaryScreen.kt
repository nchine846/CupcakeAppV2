package com.example.cupcakeapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Divider
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cupcakeapp.data.OrderUiState

@Composable
fun OrderSummaryScreen(
    orderUiState: OrderUiState,
    onCancelButtonClicked: () -> Unit,
    onSendButtonClicked: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(text = "Order Summary", fontSize = 24.sp, fontWeight = FontWeight.Bold)

        Text("Quantity: ${orderUiState.quantity}")
        Text("Flavor: ${orderUiState.flavor}")
        Text("Pickup Date: ${orderUiState.date}")

        Divider(modifier = Modifier.padding(vertical = 8.dp))

        Text(
            text = "Total: ${orderUiState.price}",
            modifier = Modifier.align(Alignment.End),
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = { onSendButtonClicked("Order Details", "I'd like to order...") }
        ) {
            Text("Send Order to Restaurant")
        }

        OutlinedButton(
            modifier = Modifier.fillMaxWidth(),
            onClick = onCancelButtonClicked
        ) {
            Text("Cancel")
        }
    }
}
