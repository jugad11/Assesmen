package com.juan00005.fittrack.screen

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.juan00005.fittrack.R
import com.juan00005.fittrack.util.ViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(navController: NavHostController, id: Long? = null) {
    val context = LocalContext.current
    val factory = ViewModelFactory(context)
    val viewModel: DetailViewModel = viewModel(factory = factory)

    var nama by remember { mutableStateOf("") }
    var berat by remember { mutableStateOf("") }
    var usia by remember { mutableStateOf("") }
    val genderOptions = listOf(stringResource(R.string.pria), stringResource(R.string.wanita))
    var genderTerpilih by remember { mutableStateOf(genderOptions[0]) }
    
    var showDialog by remember { mutableStateOf(false) }

    LaunchedEffect(id) {
        if (id != null) {
            val data = viewModel.getKesehatan(id)
            if (data != null) {
                nama = data.nama
                berat = data.berat.toString()
                usia = data.usia.toString()
                genderTerpilih = data.gender
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = if (id == null) stringResource(R.string.app_name) else "Ubah Data") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        val b = berat.toFloatOrNull()
                        val u = usia.toIntOrNull()
                        
                        if (nama.isBlank() || b == null || u == null || b <= 0 || u <= 0) {
                            Toast.makeText(context, context.getString(R.string.input_invalid), Toast.LENGTH_LONG).show()
                            return@IconButton
                        }
                        
                        if (id == null) {
                            viewModel.insert(nama, b, u, genderTerpilih)
                        } else {
                            viewModel.update(id, nama, b, u, genderTerpilih)
                        }
                        navController.popBackStack()
                    }) {
                        Icon(imageVector = Icons.Outlined.Check, contentDescription = "Simpan")
                    }
                    if (id != null) {
                        var expanded by remember { mutableStateOf(false) }
                        Box {
                            IconButton(onClick = { expanded = true }) {
                                Icon(imageVector = Icons.Default.MoreVert, contentDescription = "Opsi Lainnya")
                            }
                            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                                DropdownMenuItem(
                                    text = { Text("Hapus Data") },
                                    onClick = {
                                        expanded = false
                                        showDialog = true
                                    }
                                )
                            }
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = nama,
                onValueChange = { nama = it },
                label = { Text("Nama") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    capitalization = KeyboardCapitalization.Words,
                    imeAction = ImeAction.Next
                ),
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = berat,
                onValueChange = { berat = it },
                label = { Text(stringResource(R.string.label_berat)) },
                suffix = { Text("kg") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Next
                ),
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = usia,
                onValueChange = { usia = it },
                label = { Text(stringResource(R.string.label_usia)) },
                suffix = { Text(stringResource(R.string.tahun)) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Done
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Text(text = "Gender:", style = MaterialTheme.typography.titleMedium)
            Row(Modifier.selectableGroup(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                genderOptions.forEach { gender ->
                    Row(
                        Modifier
                            .selectable(
                                selected = (gender == genderTerpilih),
                                onClick = { genderTerpilih = gender },
                                role = Role.RadioButton
                            )
                            .padding(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = (gender == genderTerpilih),
                            onClick = null
                        )
                        Text(
                            text = gender,
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                }
            }
            
            // Real-time calculation feedback (lanjutan dari assessment 1)
            val b = berat.toFloatOrNull() ?: 0f
            if (b > 0) {
                val air = b * 0.033f
                val bmr = if (genderTerpilih == stringResource(R.string.pria)) b * 24.2f else b * 22.0f
                
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = stringResource(R.string.hasil_air, air),
                            style = MaterialTheme.typography.bodyLarge
                        )
                        Text(
                            text = stringResource(R.string.hasil_bmr, bmr),
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }
        }

        if (id != null && showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                text = { Text("Hapus data ini?") },
                confirmButton = {
                    TextButton(onClick = {
                        showDialog = false
                        viewModel.delete(id)
                        navController.popBackStack()
                    }) { Text("Hapus") }
                },
                dismissButton = {
                    TextButton(onClick = { showDialog = false }) { Text("Batal") }
                }
            )
        }
    }
}
