package com.juan00005.fittrack.screen

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.juan00005.fittrack.model.Mahasiswa
import com.juan00005.fittrack.navigation.Screen
import com.juan00005.fittrack.util.ViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(navController: NavHostController) {
    val context = LocalContext.current
    val factory = ViewModelFactory(context)
    val viewModel: MainViewModel = viewModel(factory = factory)
    val data by viewModel.data.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Mobpro 1") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.primary
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                navController.navigate(Screen.FormBaru.route)
            }) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Tambah Mahasiswa"
                )
            }
        }
    ) { padding ->
        ScreenContent(
            data = data,
            navController = navController,
            modifier = Modifier.padding(padding)
        )
    }
}

@Composable
fun ScreenContent(
    data: List<Mahasiswa>,
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    if (data.isEmpty()) {
        Column(
            modifier = modifier.fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Belum ada data mahasiswa.")
        }
    } else {
        LazyColumn(
            modifier = modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 84.dp) // Pencegahan item tertutup FAB
        ) {
            items(data) { mhs ->
                ListItem(mahasiswa = mhs) {
                    Toast.makeText(context, "${mhs.nama} diklik!", Toast.LENGTH_SHORT).show()
                    navController.navigate(Screen.FormUbah.withId(mhs.id))
                }
                HorizontalDivider()
            }
        }
    }
}

@Composable
fun ListItem(mahasiswa: Mahasiswa, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(text = mahasiswa.nama, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
        Text(text = mahasiswa.nim, style = MaterialTheme.typography.bodyMedium)
        Text(text = mahasiswa.kelas, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
    }
}