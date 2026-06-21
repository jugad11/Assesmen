package com.juan00005.letsgoldd.ui.inventory

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.juan00005.letsgoldd.R
import com.juan00005.letsgoldd.data.db.InventoryGold
import java.text.NumberFormat
import java.util.*

@Composable
fun InventoryScreen(
    viewModel: InventoryViewModel = viewModel()
) {
    val inventoryList by viewModel.inventoryList.collectAsState()
    var showAddDialog by remember { mutableStateOf(false) }
    var itemToEdit by remember { mutableStateOf<InventoryGold?>(null) }
    var itemToDelete by remember { mutableStateOf<InventoryGold?>(null) }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Rounded.Add, contentDescription = "Tambah Koleksi")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            Text(
                text = "Koleksi Emas Saya",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            if (inventoryList.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Belum ada koleksi emas.")
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(inventoryList) { item ->
                        InventoryCard(
                            item = item,
                            onEdit = { itemToEdit = item },
                            onDelete = { itemToDelete = item }
                        )
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        InventoryDialog(
            onDismiss = { showAddDialog = false },
            onConfirm = { name, weight, price, image ->
                viewModel.addItem(name, weight, price, image)
                showAddDialog = false
            }
        )
    }

    if (itemToEdit != null) {
        InventoryDialog(
            initialItem = itemToEdit,
            onDismiss = { itemToEdit = null },
            onConfirm = { name, weight, price, image ->
                viewModel.updateItem(itemToEdit!!.copy(name = name, weight = weight, buyPrice = price, imagePath = image))
                itemToEdit = null
            }
        )
    }

    if (itemToDelete != null) {
        AlertDialog(
            onDismissRequest = { itemToDelete = null },
            title = { Text("Hapus Koleksi") },
            text = { Text("Apakah Anda yakin ingin menghapus ${itemToDelete?.name}?") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.deleteItem(itemToDelete!!)
                    itemToDelete = null
                }) {
                    Text("Hapus", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { itemToDelete = null }) { Text("Batal") }
            }
        )
    }
}

@Composable
fun InventoryCard(
    item: InventoryGold,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    val currencyFormat = NumberFormat.getCurrencyInstance(Locale("id", "ID"))
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = item.imagePath ?: "https://www.freeiconspng.com/uploads/gold-bars-icon-10.png",
                contentDescription = null,
                modifier = Modifier
                    .size(60.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surface),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(item.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text("${item.weight} Gram", style = MaterialTheme.typography.bodySmall)
                Text(currencyFormat.format(item.buyPrice), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
            }
            IconButton(onClick = onEdit) { Icon(Icons.Rounded.Edit, contentDescription = "Edit") }
            IconButton(onClick = onDelete) { Icon(Icons.Rounded.Delete, contentDescription = "Delete", tint = MaterialTheme.colorScheme.error) }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InventoryDialog(
    initialItem: InventoryGold? = null,
    onDismiss: () -> Unit,
    onConfirm: (String, Double, Long, String?) -> Unit
) {
    var name by remember { mutableStateOf(initialItem?.name ?: "") }
    var weight by remember { mutableStateOf(initialItem?.weight?.toString() ?: "") }
    var price by remember { mutableStateOf(initialItem?.buyPrice?.toString() ?: "") }
    var imageUri by remember { mutableStateOf(initialItem?.imagePath) }

    val imagePicker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        imageUri = uri?.toString()
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initialItem == null) "Tambah Koleksi" else "Edit Koleksi") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .align(Alignment.CenterHorizontally)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .clickable { imagePicker.launch("image/*") },
                    contentAlignment = Alignment.Center
                ) {
                    if (imageUri != null) {
                        AsyncImage(model = imageUri, contentDescription = null, contentScale = ContentScale.Crop)
                    } else {
                        Icon(Icons.Rounded.CameraAlt, contentDescription = null)
                    }
                }
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nama Emas") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = weight, onValueChange = { weight = it }, label = { Text("Berat (Gram)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = price, onValueChange = { price = it }, label = { Text("Harga Beli") }, modifier = Modifier.fillMaxWidth())
            }
        },
        confirmButton = {
            Button(
                enabled = name.isNotBlank() && weight.toDoubleOrNull() != null && price.toLongOrNull() != null,
                onClick = { onConfirm(name, weight.toDouble(), price.toLong(), imageUri) }
            ) {
                Text("Simpan")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Batal") }
        }
    )
}
