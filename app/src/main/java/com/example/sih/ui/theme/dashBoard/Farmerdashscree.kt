package com.example.sih.ui.theme.dashBoard

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.navigation.NavHostController


import com.example.sih.R
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.sih.ui.theme.produceScreen.Crop
import com.example.sih.navigation.UserRole

data class ProduceItem(
    val name: String,
    val daysAgo: Int,
    val imageRes: Int?=R.drawable.wheat
)

data class BuyerRequest(
    val name: String,
    val crop: String,
    val location: String,
    val price: String,
    val unit: String,
    val hasNotification: Boolean = false
)

data class TabItem(
    val icon: ImageVector,
    val label: String,
    val hasNotification: Boolean = false
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FarmingAppScreen(navController: NavHostController, userName: String, crops: List<Crop>) {
    val produceItems = remember(crops) {
        crops.map { c ->
            ProduceItem(
                name = c.name,
                daysAgo = c.listedDaysAgo,
                imageRes = when (c.name) {
                    "Wheat" -> R.drawable.wheat
                    "Cauliflower" -> R.drawable.couliflower
                    "Tomato" -> R.drawable.tomato
                    else -> R.drawable.wheat
                }
            )
        }
    }

    val buyerRequests = listOf(
        BuyerRequest("Nikhil", "Wheat", "Gujarat", "2800", "quintal", false),
        BuyerRequest("Yogesh", "Tomato", "Delhi", "25", "Kg", false),
        BuyerRequest("Vivek", "Bhindi", "UP", "30", "Kg", false),
        BuyerRequest("Rahul", "Wheat", "Punjab", "2900", "quintal", true),
        BuyerRequest("Amit", "Rice", "Bihar", "1800", "quintal", false),
        BuyerRequest("Suresh", "Corn", "MP", "1500", "quintal", false),
        BuyerRequest("Ravi", "Potato", "UP", "20", "Kg", false),
        BuyerRequest("Mohan", "Cauliflower", "Haryana", "35", "Kg", false)
    )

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
                        text = if (userName.isNotBlank()) userName else "Ramesh",
                        style = TextStyle(
                            fontSize = 41.sp,
                            fontFamily = FontFamily(Font(R.font.sf_bold)),
                            fontWeight = FontWeight(700),
                            color = Color(0xFF000000),

                            )
                    )
                },
                actions = {
                    IconButton(onClick = { }) {
                        Icon(
                            Icons.Default.MoreVert,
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
            BottomTabBar(
                tabItems = tabItems,
                onTabSelected = { index ->
                }
            )
        },
        containerColor = Color.Transparent
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(10.dp),
            verticalArrangement = Arrangement.spacedBy(30.dp)
        ) {
            item {
                SearchBar()
            }

            item {
                ProduceSection(navController,produceItems = produceItems)
            }

            item {
                OrderRequestSection(
                    buyerRequests = buyerRequests,
                    onBuyerClick = { buyer ->
                        navController.navigate("chat?role=${UserRole.FARMER.name}")
                        println("Clicked on ${buyer.name}")
                    }
                )
            }

            item {
                Spacer(modifier = Modifier.height(80.dp))
            }
        }
    }
}

@Composable
fun SearchBar() {
    OutlinedTextField(
        value = "",
        onValueChange = { },
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .border(width = 1.dp, color = Color(0xFFE1E1E1), shape = RoundedCornerShape(size = 15.dp)),
        placeholder = {
            Text(
                text = "Search",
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
        shape = RoundedCornerShape(28.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Color.Transparent,
            unfocusedBorderColor = Color.Transparent,
            focusedContainerColor = Color(0xFFF5F5F5),
            unfocusedContainerColor = Color(0xFFF5F5F5)
        ),
    )
}

@Composable
fun ProduceSection(navController: NavController,produceItems: List<ProduceItem>) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Produce",
                style = TextStyle(
                    fontSize = 28.sp,
                    fontFamily = FontFamily(Font(R.font.sf_semibold)),
                    fontWeight = FontWeight(590),
                    color = Color(0xFF000000),

                    )
            )
            IconButton(onClick = {navController.navigate("produce") }) {
                Icon(
                    Icons.Default.KeyboardArrowRight,
                    contentDescription = "View all",
                    tint = Color.Blue
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            contentPadding = PaddingValues(horizontal = 4.dp)
        ) {
            items(produceItems) { produce ->
                ProduceCard(
                    produce = produce,
                    onClick = {
                        // Navigate to description with role
                        navController.navigate("discription")
                    }
                )
            }
        }
    }
}

@Composable
fun ProduceCard(
    produce: ProduceItem,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(160.dp)
            .height(200.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Image placeholder
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .background(
                        color = if (produce.name == "Wheat") Color(0xFF8BC34A) else Color(0xFF4CAF50),
                        shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = produce.imageRes?:R.drawable.wheat),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxSize(),
                    contentScale = ContentScale.FillBounds
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Column(
                modifier = Modifier.padding(horizontal = 12.dp)
            ) {
                Text(
                    text = produce.name,
                    style = TextStyle(
                        fontSize = 22.sp,
                        fontFamily = FontFamily(Font(R.font.sf_semibold)),
                        fontWeight = FontWeight(590),
                        color = Color(0xFF000000),

                        )
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Listed on : ${produce.daysAgo} days ago",
                    style = TextStyle(
                        fontSize = 13.sp,
                        fontFamily = FontFamily(Font(R.font.sf_semibold)),
                        fontWeight = FontWeight(590),
                        color = Color(0xFF434343),

                        )
                )
            }
        }
    }
}

@Composable
fun OrderRequestSection(
    buyerRequests: List<BuyerRequest>,
    onBuyerClick: (BuyerRequest) -> Unit
) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Order Request",
                style = TextStyle(
                    fontSize = 28.sp,
                    fontFamily = FontFamily(Font(R.font.sf_semibold)),
                    fontWeight = FontWeight(590),
                    color = Color(0xFF000000),

                    )
            )
            IconButton(onClick = {  }) {
                Icon(
                    Icons.Default.KeyboardArrowRight,
                    contentDescription = "View all",
                    tint = Color.Blue
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            modifier = Modifier.height(160.dp),
            verticalArrangement = Arrangement.spacedBy(30.dp),
            horizontalArrangement = Arrangement.spacedBy(9.dp)
        ) {
            items(buyerRequests.take(8)) { buyer ->
                BuyerRequestCard(
                    buyer = buyer,
                    onClick = { onBuyerClick(buyer) }
                )
            }
        }
    }
}

@Composable
fun BuyerRequestCard(
    buyer: BuyerRequest,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(60.dp)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        // Profile circle with person icon
        Box(
            modifier = Modifier
                .size(60.dp)
                .background(
                    color = Color(0xFFE0E0E0),
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Default.Person,
                contentDescription = "Buyer",
                tint = Color.Gray,
                modifier = Modifier.size(30.dp)
            )
        }

        // Notification indicator
        if (buyer.hasNotification) {
            Box(
                modifier = Modifier
                    .size(12.dp)
                    .background(
                        color = Color.Red,
                        shape = CircleShape
                    )
                    .align(Alignment.TopEnd)
            )
        }
    }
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
fun TabBarItem(
    tabItem: TabItem,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier.clickable { onClick() }
    ) {
        Icon(
            imageVector = tabItem.icon,
            contentDescription = tabItem.label,
            tint = Color.White,
            modifier = Modifier.size(28.dp)
        )

        if (tabItem.hasNotification) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .background(
                        color = Color.Red,
                        shape = CircleShape
                    )
                    .align(Alignment.TopEnd)
            )
        }
    }
}