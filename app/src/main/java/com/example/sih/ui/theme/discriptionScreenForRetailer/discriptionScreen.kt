package com.example.sih.ui.theme.discriptionScreenForRetailer


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sih.R
import com.example.sih.ui.theme.dashBoard.TabBarItem
import com.example.sih.ui.theme.dashBoard.TabItem
import androidx.navigation.NavHostController
import com.example.sih.navigation.UserRole

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CropDescriptionScreen(
    cropName: String = "Wheat",
    farmerName: String = "Ramesh",
    listedDaysAgo: Int = 13,
    onBackClick: () -> Unit = {},
    onWishlistClick: () -> Unit = {},
    onChatClick: () -> Unit = {}
) {
    var isWishlisted by remember { mutableStateOf(false) }
    val tabItems = listOf(
        TabItem(Icons.Default.DateRange, "Analytics", hasNotification = true),
        TabItem(Icons.Default.Home, "Orders"),
        TabItem(Icons.Default.Add, "Add"),
        TabItem(Icons.Default.Place, "Weather")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = farmerName,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.Black
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { /* More options */ }) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "More options",
                            tint = Color.Black
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                )
            )
        },
        bottomBar = {
            com.example.sih.ui.theme.dashBoard.BottomTabBar(
                tabItems = tabItems,
                onTabSelected = { _ -> }
            )
        },
        containerColor = Color.White
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .verticalScroll(rememberScrollState())
                .padding(paddingValues)
        ) {
            // Search Bar
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(android.R.drawable.ic_menu_search),
                        contentDescription = "Search",
                        tint = Color.Gray,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "Search",
                        color = Color.Gray,
                        fontSize = 16.sp
                    )
                }
            }

            // Crop Image Section (uses wheat drawable)
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp)
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFB0B0B0)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.wheat),
                    contentDescription = "$cropName image",
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )
            }

            // Crop Title and Listing Info
            Column(
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                Text(
                    text = cropName,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Text(
                    text = "Listed on: $listedDaysAgo days ago",
                    fontSize = 14.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
            }

            // Description Section (Pink background)
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 20.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFB3BA)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Text(
                        text = "Crop Details",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    // Description content
                    Text(
                        text = "Premium quality $cropName harvested from organic farms. Grown without pesticides using traditional farming methods.",
                        fontSize = 16.sp,
                        color = Color.Black,
                        lineHeight = 24.sp,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    // Important Parameters
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Color.White.copy(alpha = 0.3f),
                                RoundedCornerShape(8.dp)
                            )
                            .padding(16.dp)
                    ) {
                        Text(
                            text = "Key Parameters:",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.Black,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )

                        ParameterRow("Quality:", "Grade A+")
                        ParameterRow("Moisture:", "12%")
                        ParameterRow("Price:", "₹2,500/quintal")
                        ParameterRow("Quantity Available:", "50 quintals")
                        ParameterRow("Location:", "Punjab, India")
                    }
                }
            }

            // Action Buttons
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .padding(bottom = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Wishlist Button
                OutlinedButton(
                    onClick = {
                        isWishlisted = !isWishlisted
                        onWishlistClick()
                    },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    border = ButtonDefaults.outlinedButtonBorder.copy(
                        width = 2.dp
                    ),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = Color.Black
                    )
                ) {
                    Icon(
                        imageVector = if (isWishlisted) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Wishlist",
                        modifier = Modifier.size(20.dp),
                        tint = if (isWishlisted) Color.Red else Color.Black
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Wishlist",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium
                    )
                }

                // Chat Button
                Button(
                    onClick = onChatClick,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF2196F3)
                    )
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Chat",
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Chat",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun CropDescriptionScreen(
    navController: NavHostController,
    cropName: String = "Wheat",
    farmerName: String = "Ramesh",
    listedDaysAgo: Int = 13
) {
    val role = navController.currentBackStackEntry
        ?.arguments
        ?.getString("role")
        ?.let { runCatching { UserRole.valueOf(it) }.getOrNull() }
        ?: UserRole.RETAILER

    CropDescriptionScreen(
        cropName = cropName,
        farmerName = farmerName,
        listedDaysAgo = listedDaysAgo,
        onBackClick = {
            when (role) {
                UserRole.FARMER -> navController.navigate("farmerDash") { popUpTo(0) }
                UserRole.RETAILER -> navController.navigate("retailerDash") { popUpTo(0) }
            }
        },
        onWishlistClick = { },
        onChatClick = { navController.navigate("chat?role=${role.name}") }
    )
}


@Composable
fun BottomTabBar(
    tabItems: List<TabItem>,
    onTabSelected: (Int) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp),
        shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF5DADE2)
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 8.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 2.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            tabItems.forEachIndexed { index, tab ->
                TabBarItem(
                    tabItem = tab,
                    onClick = { onTabSelected(index) }
                )
            }
        }
    }
}
@Composable
private fun ParameterRow(
    label: String,
    value: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            fontSize = 14.sp,
            color = Color.Black.copy(alpha = 0.7f),
            fontWeight = FontWeight.Medium
        )
        Text(
            text = value,
            fontSize = 14.sp,
            color = Color.Black,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CropDescriptionScreenPreview() {
    CropDescriptionScreen()
}