package com.example.studentportal

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@Composable
fun LostItemsListScreen(viewModel: LostItemViewModel, onItemClick: (LostItem) -> Unit) {
    val items by viewModel.items.collectAsState()

    LazyColumn {
        items(items) { item ->
            LostItemCard(item = item, onClick = { onItemClick(item) })
        }
    }
}

@Composable
fun LostItemCard(item: LostItem, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable(onClick = onClick)
    ) {
        Column(Modifier.padding(16.dp)) {
            AsyncImage(model = item.imageUrl, contentDescription = null)
            Text(item.title, fontWeight = FontWeight.Bold)
            Text("Location: ${item.location}")
            Text(if (item.claimed) "Claimed" else "Available", color = if (item.claimed) Color.Red else Color.Green)
        }
    }
}


@Composable
fun ClaimItemScreen(item: LostItem, viewModel: LostItemViewModel, onBack: () -> Unit) {
    var name by remember { mutableStateOf("") }

    Column(Modifier.padding(16.dp)) {
        Text("Claim ${item.title}", fontWeight = FontWeight.Bold)
        TextField(value = name, onValueChange = { name = it }, label = { Text("Your Name") })

        Button(onClick = {
            viewModel.claimItem(item.id, name)
            onBack()
        }) {
            Text("Submit Claim")
        }
    }
}
