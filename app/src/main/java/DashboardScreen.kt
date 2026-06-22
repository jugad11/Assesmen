import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import coil.compose.AsyncImage
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Inventory
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.platform.LocalContext
import coil.request.ImageRequest
import coil.compose.rememberAsyncImagePainter
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import com.juan00005.letsgoldd.ui.dashboard.DashboardViewModel
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ViewList
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.juan00005.letsgoldd.R
import com.juan00005.letsgoldd.data.model.GoldItem
import com.juan00005.letsgoldd.ui.calculator.CalculatorScreen
import com.juan00005.letsgoldd.ui.dashboard.DashboardUiState
import java.text.NumberFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    userName: String,
    onNavigateToFavorites: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToInventory: () -> Unit,
    onSignOut: () -> Unit,
    viewModel: DashboardViewModel = viewModel()
) {

    val uiState by viewModel.uiState.collectAsState()
    val isRefreshing by viewModel.isRefreshing.collectAsState()

    var isGridView by remember {
        mutableStateOf(false)
    }

    var selectedItem by remember {
        mutableStateOf<GoldItem?>(null)
    }

    BackHandler(enabled = selectedItem != null) {
        selectedItem = null
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(stringResource(R.string.app_name))
                },
                actions = {

                    IconButton(
                        onClick = {
                            isGridView = !isGridView
                        }
                    ) {
                        Icon(
                            imageVector =
                                if (isGridView)
                                    Icons.AutoMirrored.Rounded.ViewList
                                else
                                    Icons.Rounded.GridView,

                            contentDescription =
                                stringResource(R.string.toggle_view)
                        )
                    }

                    IconButton(
                        onClick = onNavigateToFavorites
                    ) {
                        Icon(
                            Icons.Rounded.Favorite,
                            contentDescription =
                                stringResource(R.string.your_favorites)
                        )
                    }

                    IconButton(
                        onClick = onNavigateToInventory
                    ) {
                        Icon(
                            Icons.Rounded.Inventory,
                            contentDescription = "Koleksi Saya"
                        )
                    }

                    IconButton(
                        onClick = onNavigateToProfile
                    ) {
                        Icon(
                            Icons.Rounded.AccountCircle,
                            contentDescription =
                                stringResource(R.string.your_profile)
                        )
                    }
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary,
                    actionIconContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }

    ) { innerPadding ->

        if (selectedItem == null) {
            GoldListPane(
                uiState = uiState,
                isRefreshing = isRefreshing,
                isGridView = isGridView,
                onRefresh = {
                    viewModel.fetchGoldPrices()
                },
                onItemClick = { item ->
                    selectedItem = item
                },
                modifier = Modifier.padding(innerPadding)
            )

        } else {

            CalculatorScreen(
                goldItem = selectedItem!!,
                viewModel = viewModel(),

                onBack = {
                    selectedItem = null
                }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GoldListPane(
    uiState: DashboardUiState,
    isRefreshing: Boolean,
    isGridView: Boolean,
    onRefresh: () -> Unit,
    onItemClick: (GoldItem) -> Unit,
    modifier: Modifier = Modifier
) {

    var goldexpanded by remember {
        mutableStateOf(false)
    }

    var sortExpanded by remember {
        mutableStateOf(false)
    }

    var selectedGoldType by remember {
        mutableStateOf("Semua")
    }
    var selectedSort by remember {
        mutableStateOf("Default")
    }

    val goldItems =
        if (uiState is DashboardUiState.Success) {
            uiState.items
        } else {
            emptyList()
        }

    val goldTypes =
        listOf("Semua") +
                goldItems.map {
                    it.title
                }.distinct()

    val sortOptions = listOf(
        "Default",
        "Harga Tertinggi",
        "Harga Terendah",
        "Berat Terbesar",
        "Berat Terkecil"
    )

    val filteredGold = goldItems.filter {
        item -> selectedGoldType == "Semua"
            || item.title.contains( selectedGoldType, ignoreCase = true )
    }.let { list ->
        when (selectedSort) {
            "Harga Tertinggi" ->
                list.sortedByDescending {
                    it.buy
                }
            "Harga Terendah" ->
                list.sortedBy {
                    it.buy
                }
            "Berat Terbesar" ->
                list.sortedByDescending {
                    it.weight
                }
            "Berat Terkecil" ->
                list.sortedBy {
                    it.weight
                }
            else -> list
        }
    }

    PullToRefreshBox(
        isRefreshing = isRefreshing,
        onRefresh = onRefresh,
        modifier = modifier.fillMaxSize()
    ) {

        when (uiState) {

            is DashboardUiState.Loading -> {

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            is DashboardUiState.Error -> {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {

                    Text(
                        text = uiState.message,
                        color = MaterialTheme.colorScheme.error
                    )

                    IconButton(
                        onClick = onRefresh
                    ) {

                        Icon(
                            Icons.Rounded.Refresh,
                            contentDescription =
                                stringResource(R.string.retry)
                        )
                    }
                }
            }

            is DashboardUiState.Success -> {
                Column(
                    modifier = Modifier.fillMaxSize()
                ) {
                    ExposedDropdownMenuBox(
                        expanded = goldexpanded,
                        onExpandedChange = {
                            goldexpanded = !goldexpanded
                        }
                    ) {
                        OutlinedTextField(
                            value = selectedGoldType,
                            onValueChange = {},
                            readOnly = true,
                            label = {
                                Text("Jenis Emas")
                            },
                            trailingIcon = {
                                ExposedDropdownMenuDefaults
                                    .TrailingIcon(goldexpanded)
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor()
                        )
                        ExposedDropdownMenu(
                            expanded = goldexpanded,
                            onDismissRequest = {
                                goldexpanded = false
                            }
                        ) {
                            goldTypes.forEach { type ->
                                DropdownMenuItem(
                                    text = {
                                        Text(type)
                                    },

                                    onClick = {
                                        selectedGoldType = type
                                        goldexpanded = false
                                    }
                                )
                            }
                        }
                    }

                    Spacer(
                        modifier = Modifier.height(12.dp)

                    )
                    ExposedDropdownMenuBox(
                        expanded = sortExpanded,
                        onExpandedChange = {
                            sortExpanded = !sortExpanded
                        }
                    ) {
                        OutlinedTextField(
                            value = selectedSort,
                            onValueChange = {},
                            readOnly = true,
                            label = {
                                Text("Urutkan")
                            },
                            trailingIcon = {
                                ExposedDropdownMenuDefaults
                                    .TrailingIcon(sortExpanded)
                            },
                            modifier = Modifier.fillMaxWidth().menuAnchor()
                        )
                        DropdownMenu(
                            expanded = sortExpanded,
                            onDismissRequest = {
                                sortExpanded = false
                            }
                        ) {
                            sortOptions.forEach { option ->
                                DropdownMenuItem(
                                    text = {
                                        Text(option)
                                    }, onClick = {
                                        selectedSort = option
                                        sortExpanded = false
                                    }
                                )
                            }
                        }
                    }
                    Spacer(
                        modifier = Modifier.height(12.dp)
                    )

                    if (isGridView) {
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(2),

                            contentPadding = PaddingValues(16.dp),

                            horizontalArrangement =
                                Arrangement.spacedBy(16.dp),

                            verticalArrangement =
                                Arrangement.spacedBy(16.dp)
                        ) {

                        items(filteredGold) { item ->

                                GoldItemCard(item = item, isGridView = true, onClick = {
                                        onItemClick(item)
                                    }
                                )
                            }
                        }
                    } else {
                        LazyColumn(
                            contentPadding = PaddingValues(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(filteredGold) { item ->
                                GoldItemCard(
                                    item = item,
                                    isGridView = false,
                                    onClick = { onItemClick(item) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GoldItemCard(
    item: GoldItem,
    isGridView: Boolean = false,
    onClick: () -> Unit,
    onDeleteClick: (() -> Unit)? = null
) {
    val currencyFormat =
        NumberFormat.getCurrencyInstance(
            Locale("id", "ID")
        )

    val imageUrl = when {
        item.title.equals("Antam 1 Gram", ignoreCase = true) -> "https://i.pinimg.com/1200x/34/e8/ad/34e8ad0c6a3a2bcd822182d70b9a96d5.jpg"
        item.title.contains("Antam 5 Gram", ignoreCase = true) -> "https://i.pinimg.com/1200x/34/e8/ad/34e8ad0c6a3a2bcd822182d70b9a96d5.jpg"
        item.title.contains("Antam 10 Gram", ignoreCase = true) -> "https://i.pinimg.com/1200x/5a/33/d9/5a33d9eccff5fe00a2ebff41ca21725a.jpg"
        item.title.contains("UBS", ignoreCase = true) -> "https://i.pinimg.com/1200x/d0/7a/31/d07a313af4e1cc3cc0324bbbf8e4f431.jpg"
        else -> "https://www.freeiconspng.com/uploads/gold-bars-icon-8.png"
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor =
            MaterialTheme.colorScheme.surface
        )
    ) {
        if (isGridView) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AsyncImage(
                    model = imageUrl,
                    contentDescription = null,
                    modifier = Modifier
                        .size(80.dp)
                        .clip(MaterialTheme.shapes.small)
                        .background(MaterialTheme.colorScheme.surfaceVariant),
                    contentScale = ContentScale.Fit,
                    error = rememberVectorPainter(Icons.Rounded.Inventory),
                    placeholder = rememberVectorPainter(Icons.Rounded.Refresh)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    maxLines = 2
                )

                Spacer(modifier = Modifier.height(8.dp))

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.Start
                ) {
                    Text("Buy: ${currencyFormat.format(item.buy)}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                    Text("Sell: ${currencyFormat.format(item.sell)}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.tertiary)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("Berat: ${item.weight} ${item.unit}", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
                }

                if (onDeleteClick != null) {
                    IconButton(onClick = onDeleteClick) {
                        Icon(Icons.Rounded.Delete, contentDescription = null, tint = MaterialTheme.colorScheme.error)
                    }
                }
            }
        } else {
            // Layout List (Horizontal)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AsyncImage(
                    model = imageUrl,
                    contentDescription = null,
                    modifier = Modifier
                        .size(60.dp)
                        .clip(MaterialTheme.shapes.small)
                        .background(MaterialTheme.colorScheme.surfaceVariant),
                    contentScale = ContentScale.Fit,
                    error = rememberVectorPainter(Icons.Rounded.Inventory),
                    placeholder = rememberVectorPainter(Icons.Rounded.Refresh)
                )

                Spacer(modifier = Modifier.padding(horizontal = 8.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(text = "Buy: ${currencyFormat.format(item.buy)}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                            Text(text = "Sell: ${currencyFormat.format(item.sell)}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.tertiary)
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text(text = "Berat", style = MaterialTheme.typography.labelSmall)
                            Text(text = "${item.weight} ${item.unit}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                if (onDeleteClick != null) {
                    IconButton(onClick = onDeleteClick) {
                        Icon(imageVector = Icons.Rounded.Delete, contentDescription = null, tint = MaterialTheme.colorScheme.error)
                    }
                }
            }
        }
    }
}

