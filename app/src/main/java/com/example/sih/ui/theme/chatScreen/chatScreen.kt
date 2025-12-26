package com.example.sih.ui.theme.chatScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

// Data classes for messages
data class ChatMessage(
    val id: String = UUID.randomUUID().toString(),
    val text: String,
    val isFromUser: Boolean,
    val timestamp: String = getCurrentTime(),
    val messageType: MessageType = MessageType.TEXT
)

enum class MessageType {
    TEXT, BID, DELIVERY_UPDATE
}

data class AddOption(
    val title: String,
    val icon: ImageVector,
    val action: () -> Unit
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChatScreen(navController: NavHostController) {
    var messages by remember {
        mutableStateOf(
            listOf(
                ChatMessage(
                    text = "This is your delivery driver from Speedy Chow. I'm just around the corner from your place. 😊",
                    isFromUser = false,
                    timestamp = "10:10"
                ),
                ChatMessage(
                    text = "Hi!",
                    isFromUser = true,
                    timestamp = "10:10"
                ),
                ChatMessage(
                    text = "Awesome, thanks for letting me know! Can't wait for my delivery. 🎉",
                    isFromUser = true,
                    timestamp = "10:11"
                ),
                ChatMessage(
                    text = "No problem at all!\nI'll be there in about 15 minutes.",
                    isFromUser = false,
                    timestamp = "10:11"
                ),
                ChatMessage(
                    text = "I'll text you when I arrive.",
                    isFromUser = false,
                    timestamp = "10:11"
                ),
                ChatMessage(
                    text = "Great! 😊",
                    isFromUser = true,
                    timestamp = "10:12"
                )
            )
        )
    }

    var messageText by remember { mutableStateOf("") }
    var showAddOptions by remember { mutableStateOf(false) }
    var showBidDialog by remember { mutableStateOf(false) }

    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
    ) {
        // Header
        TopAppBar(
            title = {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF4FC3C4)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "Y",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "Yogesh Sharma",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Black
                    )
                }
            },
            navigationIcon = {
                IconButton(onClick = { /* Handle back */ }) {
                    Icon(
                        Icons.Default.ArrowBack,
                        contentDescription = "Back",
                        tint = Color.Black
                    )
                }
            },
            actions = {
                IconButton(onClick = { /* Handle menu */ }) {
                    Icon(
                        Icons.Default.MoreVert,
                        contentDescription = "Menu",
                        tint = Color.Black
                    )
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.White
            )
        )

        // Messages
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            items(messages) { message ->
                MessageBubble(message = message)
            }
        }

        // Add options overlay
        if (showAddOptions) {
            AddOptionsOverlay(
                onDismiss = { showAddOptions = false },
                onAddBid = {
                    showAddOptions = false
                    showBidDialog = true
                },
                onCamera = {
                    showAddOptions = false
                    // Handle camera
                },
                onRecord = {
                    showAddOptions = false
                    // Handle record
                },
                onContact = {
                    showAddOptions = false
                    // Handle contact
                },
                onGallery = {
                    showAddOptions = false
                    // Handle gallery
                },
                onDocument = {
                    showAddOptions = false
                    // Handle document
                }
            )
        }

        // Message input
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = Color.White,
            shadowElevation = 8.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.Bottom
            ) {
                IconButton(
                    onClick = { showAddOptions = !showAddOptions },
                    modifier = Modifier.size(40.dp)
                ) {
                    Icon(
                        Icons.Default.Add,
                        contentDescription = "Add",
                        tint = Color(0xFF2196F3),
                        modifier = Modifier.size(24.dp)
                    )
                }

                OutlinedTextField(
                    value = messageText,
                    onValueChange = { messageText = it },
                    modifier = Modifier.weight(1f),
                    placeholder = {
                        Text(
                            "Type a message ...",
                            color = Color.Gray,
                            fontSize = 16.sp
                        )
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = Color.Transparent,
                        focusedBorderColor = Color.Transparent,
                        unfocusedContainerColor = Color.Transparent,
                        focusedContainerColor = Color.Transparent
                    ),
                    singleLine = false,
                    maxLines = 4
                )

                FloatingActionButton(
                    onClick = {
                        if (messageText.isNotBlank()) {
                            val newMessage = ChatMessage(
                                text = messageText.trim(),
                                isFromUser = true
                            )
                            messages = messages + newMessage
                            messageText = ""

                            coroutineScope.launch {
                                listState.animateScrollToItem(messages.size - 1)
                            }
                        }
                    },
                    modifier = Modifier.size(48.dp),
                    containerColor = Color(0xFF2196F3)
                ) {
                    Icon(
                        Icons.Default.Send,
                        contentDescription = "Send",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }

    // Bid Dialog
    if (showBidDialog) {
        BidDialog(
            onDismiss = { showBidDialog = false },
            onBidSubmit = { bidAmount, bidMessage ->
                val bidText = "💰 Bid: ₹$bidAmount${if (bidMessage.isNotBlank()) "\n$bidMessage" else ""}"
                val newMessage = ChatMessage(
                    text = bidText,
                    isFromUser = true,
                    messageType = MessageType.BID
                )
                messages = messages + newMessage
                showBidDialog = false

                coroutineScope.launch {
                    listState.animateScrollToItem(messages.size - 1)
                }
            }
        )
    }
}

@Composable
fun MessageBubble(message: ChatMessage) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (message.isFromUser) Arrangement.End else Arrangement.Start
    ) {
        Column(
            horizontalAlignment = if (message.isFromUser) Alignment.End else Alignment.Start
        ) {
            Box(
                modifier = Modifier
                    .clip(
                        RoundedCornerShape(
                            topStart = 20.dp,
                            topEnd = 20.dp,
                            bottomStart = if (message.isFromUser) 20.dp else 4.dp,
                            bottomEnd = if (message.isFromUser) 4.dp else 20.dp
                        )
                    )
                    .background(
                        when {
                            message.messageType == MessageType.BID -> Color(0xFF4CAF50)
                            message.isFromUser -> Color(0xFF2196F3)
                            else -> Color.White
                        }
                    )
                    .padding(horizontal = 16.dp, vertical = 12.dp)
                    .widthIn(max = 280.dp)
            ) {
                Text(
                    text = message.text,
                    color = if (message.isFromUser || message.messageType == MessageType.BID) Color.White else Color.Black,
                    fontSize = 16.sp,
                    lineHeight = 20.sp
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(horizontal = 4.dp, vertical = 4.dp)
            ) {
                Text(
                    text = message.timestamp,
                    color = Color.Gray,
                    fontSize = 12.sp
                )
                if (message.isFromUser) {
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        Icons.Default.Done,
                        contentDescription = "Delivered",
                        tint = Color(0xFF2196F3),
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun AddOptionsOverlay(
    onDismiss: () -> Unit,
    onAddBid: () -> Unit,
    onCamera: () -> Unit,
    onRecord: () -> Unit,
    onContact: () -> Unit,
    onGallery: () -> Unit,
    onDocument: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.5f)),
        contentAlignment = Alignment.BottomCenter
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(16.dp),
            color = Color.White
        ) {
            Column(
                modifier = Modifier.padding(24.dp)
            ) {
                Text(
                    text = "Choose an option",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 20.dp)
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    AddOptionItem(
                        icon = Icons.Default.Face,
                        title = "Camera",
                        onClick = onCamera
                    )
                    AddOptionItem(
                        icon = Icons.Default.Call,
                        title = "Record",
                        onClick = onRecord
                    )
                    AddOptionItem(
                        icon = Icons.Default.Person,
                        title = "Contact",
                        onClick = onContact
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    AddOptionItem(
                        icon = Icons.Default.Person,
                        title = "Gallery",
                        onClick = onGallery
                    )
                    AddOptionItem(
                        icon = Icons.Default.Add,
                        title = "Add Bid",
                        onClick = onAddBid,
                        backgroundColor = Color(0xFF4CAF50)
                    )
                    AddOptionItem(
                        icon = Icons.Default.AccountBox,
                        title = "Document",
                        onClick = onDocument
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Gray.copy(alpha = 0.2f),
                        contentColor = Color.Black
                    )
                ) {
                    Text("Cancel")
                }
            }
        }
    }
}

@Composable
fun AddOptionItem(
    icon: ImageVector,
    title: String,
    onClick: () -> Unit,
    backgroundColor: Color = Color(0xFF2196F3)
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        FloatingActionButton(
            onClick = onClick,
            modifier = Modifier.size(56.dp),
            containerColor = backgroundColor
        ) {
            Icon(
                icon,
                contentDescription = title,
                tint = Color.White,
                modifier = Modifier.size(24.dp)
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = title,
            fontSize = 12.sp,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun BidDialog(
    onDismiss: () -> Unit,
    onBidSubmit: (String, String) -> Unit
) {
    var bidAmount by remember { mutableStateOf("") }
    var bidMessage by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                "Place Your Bid",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
        },
        text = {
            Column {
                OutlinedTextField(
                    value = bidAmount,
                    onValueChange = { bidAmount = it },
                    label = { Text("Bid Amount (₹)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    prefix = { Text("₹") }
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = bidMessage,
                    onValueChange = { bidMessage = it },
                    label = { Text("Message (Optional)") },
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 3,
                    placeholder = { Text("Add a message with your bid...") }
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (bidAmount.isNotBlank()) {
                        onBidSubmit(bidAmount, bidMessage)
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF4CAF50)
                )
            ) {
                Text("Place Bid")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

fun getCurrentTime(): String {
    val formatter = SimpleDateFormat("HH:mm", Locale.getDefault())
    return formatter.format(Date())
}
