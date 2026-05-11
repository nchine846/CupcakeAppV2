package com.example.cupcakeapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SelectOptionScreen(
    subtotal: String,
    options: List<String>,
    onNextButtonClicked: () -> Unit,
    onCancelButtonClicked: () -> Unit,
    onSelectionChanged: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedValue by remember { mutableStateOf("") }

    Column(modifier = modifier.padding(16.dp)) {
        options.forEach { item ->
            Row(
                modifier = Modifier.selectable(
                    selected = (selectedValue == item),
                    onClick = {
                        selectedValue = item
                        onSelectionChanged(item)
                    }
                ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(selected = (selectedValue == item), onClick = {
                    selectedValue = item
                    onSelectionChanged(item)
                })
                Text(item)
            }
        }

        Text(text = "Subtotal: $subtotal", modifier = Modifier.padding(top = 16.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            OutlinedButton(onClick = onCancelButtonClicked, modifier = Modifier.weight(1f)) {
                Text("Cancel")
            }
            Button(
                enabled = selectedValue.isNotEmpty(),
                onClick = onNextButtonClicked,
                modifier = Modifier.weight(1f)
            ) {
                Text("Next")
            }
        }
    }
}