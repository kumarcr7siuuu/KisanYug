package com.example.sih.ui.theme.produceScreen

import com.example.sih.ui.theme.dashBoard.BottomTabBar
import com.example.sih.ui.theme.dashBoard.TabItem
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import android.graphics.BitmapFactory
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.sih.R
import com.example.sih.ui.theme.dashBoard.ProduceItem
import java.util.*

data class TabItem(
    val icon: ImageVector,
    val label: String,
    val hasNotification: Boolean = false
)

data class Crop(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val imageRes: Int = android.R.drawable.ic_menu_gallery,
    val imageUri: String? = null,
    val listedDaysAgo: Int,
    val seedQuality: String = "",
    val seedDistributor: String = "",
    val farmLocation: String = "",
    val description: String = ""
)

sealed class Screen(val route: String) {
    object ProduceList : Screen("produce_list")
    object AddCrop : Screen("add_crop")
}

data class ProduceItem(
    val name: String,
    val daysAgo: Int,
    val imageRes: Int?=R.drawable.wheat
)
@Composable
fun ProduceApp() {
    val navController = rememberNavController()

    val produceItems = listOf(
        ProduceItem("Wheat", 13,R.drawable.wheat),
        ProduceItem("Cauliflower", 10,R.drawable.couliflower),
        ProduceItem("Tomato", 8,R.drawable.tomato),
        ProduceItem("Corn", 5),
        ProduceItem("Rice", 15),
        ProduceItem("Potato", 7)
    )

    var crops by remember {
        mutableStateOf(
            listOf(
                Crop(name = "Wheat", listedDaysAgo = 13),
                Crop(name = "Cauliflower", listedDaysAgo = 10),
                Crop(name = "Tomato", listedDaysAgo = 20),
                Crop(name = "Bhindi", listedDaysAgo = 18)
            )
        )
    }

    MaterialTheme {
        NavHost(
            navController = navController,
            startDestination = Screen.ProduceList.route
        ) {
            composable(Screen.ProduceList.route) {
                ProduceListScreen(navController, crops)
            }
            composable(Screen.AddCrop.route) {
                AddCropScreen(
                    navController = navController,
                    onCropAdded = { newCrop ->
                        crops = crops + newCrop
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProduceListScreen(navController: NavController, crops: List<Crop>) {
    var searchQuery by remember { mutableStateOf("") }

    val tabItems = listOf(
        TabItem(Icons.Default.DateRange, "Analytics", hasNotification = true),
        TabItem(Icons.Default.Home, "Orders"),
        TabItem(Icons.Default.Add, "Add"),
        TabItem(Icons.Default.Place, "Weather")
    )

    val filteredCrops = crops.filter {
        it.name.contains(searchQuery, ignoreCase = true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F9FA))
    ) {
        TopAppBar(
            title = {
                Text(
                    text = "Produce",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            },
            navigationIcon = {
                IconButton(onClick = {  }) {
                    Icon(
                        Icons.Default.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.Black,
                        modifier = Modifier.size(28.dp)
                    )
                }
            },
            actions = {
                IconButton(onClick = {  }) {
                    Icon(
                        Icons.Default.MoreVert,
                        contentDescription = "Menu",
                        tint = Color.Black,
                        modifier = Modifier.size(24.dp)
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color(0xFFF8F9FA)
            ),
            modifier = Modifier.padding(horizontal = 8.dp)
        )

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            placeholder = {
                Text(
                    "Search",
                    color = Color.Gray,
                    fontSize = 16.sp
                )
            },
            leadingIcon = {
                Icon(
                    Icons.Default.Search,
                    contentDescription = "Search",
                    tint = Color.Gray
                )
            },
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Color.Transparent,
                focusedBorderColor = Color.Transparent,
                unfocusedContainerColor = Color(0xFFE9ECEF),
                focusedContainerColor = Color(0xFFE9ECEF)
            ),
            singleLine = true
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            items(filteredCrops) { crop ->
                CropCard(crop = crop)
            }

            item {
                AddCropCard {
                    navController.navigate("register_crop")
                }
            }
        }

        BottomTabBar(
            tabItems = tabItems,
            onTabSelected = { index ->
            }
        )
    }
}

@Composable
fun CropCard(crop: Crop) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .clickable {  },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Image Section
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .let { base ->
                        // Keep existing background-based images if no uri; otherwise we will overlay Image below
                        if (crop.imageUri == null) {
                            base.paint(
                                painter = painterResource(
                                    id = when (crop.name) {
                                        "Wheat" -> R.drawable.wheat
                                        "Cauliflower" -> R.drawable.couliflower
                                        "Tomato" -> R.drawable.tomato
                                        "Bhindi" -> R.drawable.bhindi
                                        else -> R.drawable.bg_landing
                                    }
                                ),
                                contentScale = ContentScale.Crop
                            )
                        } else base
                    }
            ) {
                // If a custom image was picked, decode and show it
                if (crop.imageUri != null) {
                    val context = LocalContext.current
                    val bitmap = remember(crop.imageUri) {
                        runCatching {
                            val uri = Uri.parse(crop.imageUri)
                            context.contentResolver.openInputStream(uri)?.use { input ->
                                BitmapFactory.decodeStream(input)
                            }
                        }.getOrNull()
                    }
                    bitmap?.let {
                        androidx.compose.foundation.Image(
                            bitmap = it.asImageBitmap(),
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    }
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = crop.name,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = "Listed on : ${if (crop.listedDaysAgo == 0) "Just now" else "${crop.listedDaysAgo} days ago"}",
                    fontSize = 14.sp,
                    color = if (crop.listedDaysAgo == 0) Color(0xFF4CAF50) else Color.Gray,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    fontWeight = if (crop.listedDaysAgo == 0) FontWeight.Medium else FontWeight.Normal
                )
            }
        }
    }
}

@Composable
fun AddCropCard(onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5))
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .clip(CircleShape)
                        .background(Color.Gray.copy(alpha = 0.3f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Add,
                        contentDescription = "Add Crop",
                        tint = Color.Gray,
                        modifier = Modifier.size(32.dp)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Add New Crop",
                    fontSize = 14.sp,
                    color = Color.Gray,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddCropScreen(navController: NavController, onCropAdded: (Crop) -> Unit) {
    var cropName by remember { mutableStateOf("") }
    var seedQuality by remember { mutableStateOf("") }
    var seedDistributor by remember { mutableStateOf("") }
    var farmLocation by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var pickedImageUri by remember { mutableStateOf<String?>(null) }
    var showSuccessDialog by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val imagePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        pickedImageUri = uri?.toString()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F9FA))
    ) {
        TopAppBar(
            title = {
                Text(
                    text = "Register New Crop",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            },
            navigationIcon = {
                IconButton(onClick = { navController.navigateUp() }) {
                    Icon(
                        Icons.Default.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.Black
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color(0xFFF8F9FA)
            )
        )


        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
                .imePadding(),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    // Image picker row
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Crop Image",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                        TextButton(onClick = { imagePicker.launch("image/*") }) {
                            Text("Choose Image")
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    if (pickedImageUri != null) {
                        // Tiny preview
                        val bitmap = remember(pickedImageUri) {
                            runCatching {
                                val uri = Uri.parse(pickedImageUri)
                                context.contentResolver.openInputStream(uri)?.use { input ->
                                    BitmapFactory.decodeStream(input)
                                }
                            }.getOrNull()
                        }
                        bitmap?.let {
                            androidx.compose.foundation.Image(
                                bitmap = it.asImageBitmap(),
                                contentDescription = null,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(160.dp)
                                    .clip(RoundedCornerShape(8.dp)),
                                contentScale = ContentScale.Crop
                            )
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Crop Name",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Black
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "*",
                            color = Color.Red,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = cropName,
                        onValueChange = { cropName = it },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("Enter crop name (e.g., Wheat, Rice, Tomato)") },
                        shape = RoundedCornerShape(8.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedBorderColor = Color(0xFF2196F3).copy(alpha = 0.5f),
                            focusedBorderColor = Color(0xFF2196F3)
                        )
                    )
                }
            }

            FormField(
                label = "Seed Quality",
                value = seedQuality,
                onValueChange = { seedQuality = it },
                placeholder = "Enter seed quality (e.g., Hybrid, Organic, Premium)"
            )

            FormField(
                label = "Seed Distributor",
                value = seedDistributor,
                onValueChange = { seedDistributor = it },
                placeholder = "Enter distributor name or company"
            )

            FormField(
                label = "Farm Location",
                value = farmLocation,
                onValueChange = { farmLocation = it },
                placeholder = "Enter farm address or location",
                leadingIcon = Icons.Default.LocationOn
            )

            FormField(
                label = "About Crop",
                value = description,
                onValueChange = { description = it },
                placeholder = "Additional details about the crop, farming practices, etc.",
                minLines = 3,
                maxLines = 5
            )

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    if (cropName.isNotBlank()) {
                        val newCrop = Crop(
                            name = cropName,
                            imageUri = pickedImageUri,
                            listedDaysAgo = 0, // Just added
                            seedQuality = seedQuality,
                            seedDistributor = seedDistributor,
                            farmLocation = farmLocation,
                            description = description
                        )
                        onCropAdded(newCrop)
                        showSuccessDialog = true
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF4CAF50),
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(12.dp),
                enabled = cropName.isNotBlank()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(
                        Icons.Default.Add,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Add Crop to Produce List",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }

    if (showSuccessDialog) {
        AlertDialog(
            onDismissRequest = { showSuccessDialog = false },
            title = {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = Color(0xFF4CAF50),
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        "Crop Added Successfully!",
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF4CAF50)
                    )
                }
            },
            text = {
                Text("'$cropName' has been added to your produce list and is now visible to potential buyers.")
            },
            confirmButton = {
                Button(
                    onClick = {
                        showSuccessDialog = false
                        navController.navigateUp()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF4CAF50)
                    )
                ) {
                    Text("View Produce List")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showSuccessDialog = false
                        cropName = ""
                        seedQuality = ""
                        seedDistributor = ""
                        farmLocation = ""
                        description = ""
                    }
                ) {
                    Text("Add Another Crop")
                }
            },
            shape = RoundedCornerShape(12.dp)
        )
    }
}

@Composable
fun FormField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    leadingIcon: ImageVector? = null,
    minLines: Int = 1,
    maxLines: Int = 1,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = label,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text(placeholder, fontSize = 14.sp) },
                leadingIcon = leadingIcon?.let {
                    {
                        Icon(
                            it,
                            contentDescription = null,
                            tint = Color(0xFF2196F3)
                        )
                    }
                },
                shape = RoundedCornerShape(8.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedBorderColor = Color(0xFF2196F3).copy(alpha = 0.3f),
                    focusedBorderColor = Color(0xFF2196F3)
                ),
                minLines = minLines,
                maxLines = maxLines,
                keyboardOptions = KeyboardOptions(keyboardType = keyboardType)
            )
        }
    }
}