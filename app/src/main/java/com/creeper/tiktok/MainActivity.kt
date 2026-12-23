package com.creeper.tiktok

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private data class VideoPost(
    val username: String,
    val caption: String,
    val likes: Int,
    val publishedAt: Long,
    val emoji: String
)

private val demoPosts = listOf(
    VideoPost("creeper_one", "Первое видео в TikTokCreeper!", 128, System.currentTimeMillis() - 1_000, "🌿"),
    VideoPost("pixel_world", "Добро пожаловать в новую ленту!", 842, System.currentTimeMillis() - 42_000, "🌌"),
    VideoPost("game_creator", "Что снимем сегодня?", 56, System.currentTimeMillis() - 3_600_000, "🎮"),
    VideoPost("creeper_lab", "TikTokCreeper уже здесь", 1204, System.currentTimeMillis() - 86_400_000, "✨")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { TikTokCreeperApp() }
    }
}

@Composable
private fun TikTokCreeperApp() {
    var current by remember { mutableIntStateOf(0) }
    var liked by remember { mutableStateOf(setOf<Int>()) }
    var followed by remember { mutableStateOf(setOf<String>()) }
    var commentsOpen by remember { mutableStateOf(false) }
    var selectedTab by remember { mutableStateOf("Главная") }
    var dragAmount by remember { mutableFloatStateOf(0f) }
    var clock by remember { mutableLongStateOf(System.currentTimeMillis()) }
    LaunchedEffect(Unit) {
        while (true) {
            kotlinx.coroutines.delay(1000)
            clock = System.currentTimeMillis()
        }
    }
    val post = demoPosts[current]

    MaterialTheme(colorScheme = darkColorScheme(
        background = Color.Black,
        surface = Color(0xFF17171D),
        primary = Color(0xFFB8FF4A)
    )) {
        Box(
            Modifier.fillMaxSize()
                .background(Brush.linearGradient(listOf(Color(0xFF20352D), Color(0xFF10131B), Color(0xFF30213C))))
                .pointerInput(current) {
                    detectVerticalDragGestures(
                        onVerticalDrag = { _, amount -> dragAmount += amount },
                        onDragEnd = {
                            if (dragAmount < -55f) current = (current + 1).coerceAtMost(demoPosts.lastIndex)
                            if (dragAmount > 55f) current = (current - 1).coerceAtLeast(0)
                            dragAmount = 0f
                        }
                    )
                }
        ) {
            Column(Modifier.fillMaxSize()) {
                Row(
                    Modifier.fillMaxWidth().padding(start = 18.dp, end = 18.dp, top = 20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("TikTokCreeper", color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Black)
                    Text("Для вас", color = Color.White, fontWeight = FontWeight.Bold)
                }
                Spacer(Modifier.weight(1f))
                Row(
                    Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 18.dp),
                    verticalAlignment = Alignment.Bottom
                ) {
                    Column(Modifier.weight(1f)) {
                        Text("@${post.username}", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                        Spacer(Modifier.height(7.dp))
                        Text(post.caption, color = Color.White, fontSize = 15.sp)
                        Spacer(Modifier.height(6.dp))
                        Text(timeAgo(post.publishedAt, clock), color = Color.LightGray, fontSize = 12.sp)
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(Modifier.size(48.dp).background(Color(0xFFB8FF4A), CircleShape), contentAlignment = Alignment.Center) {
                            Text(post.emoji, fontSize = 25.sp)
                        }
                        IconButton(onClick = {
                            liked = if (current in liked) liked - current else liked + current
                        }) {
                            Icon(
                                if (current in liked) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                contentDescription = "Лайк",
                                tint = if (current in liked) Color(0xFFFF477E) else Color.White,
                                modifier = Modifier.size(30.dp)
                            )
                        }
                        Text("${post.likes + if (current in liked) 1 else 0}", color = Color.White, fontSize = 12.sp)
                        IconButton(onClick = { commentsOpen = true }) {
                            Icon(Icons.Default.ChatBubbleOutline, contentDescription = "Комментарии", tint = Color.White)
                        }
                        Text("Комменты", color = Color.White, fontSize = 10.sp)
                        IconButton(onClick = {
                            followed = if (post.username in followed) followed - post.username else followed + post.username
                        }) {
                            Icon(
                                if (post.username in followed) Icons.Default.PersonRemove else Icons.Default.PersonAdd,
                                contentDescription = "Подписаться",
                                tint = Color.White
                            )
                        }
                        Text(if (post.username in followed) "Вы подписаны" else "Подписаться", color = Color.White, fontSize = 9.sp)
                    }
                }
                NavigationBar(containerColor = Color(0xFF090A0D)) {
                    val tabs = listOf(
                        Triple("Главная", Icons.Default.Home, "Главная"),
                        Triple("Поиск", Icons.Default.Search, "Поиск"),
                        Triple("Добавить", Icons.Default.AddCircle, "Добавить"),
                        Triple("Входящие", Icons.Default.Inbox, "Входящие"),
                        Triple("Профиль", Icons.Default.Person, "Профиль")
                    )
                    tabs.forEach { (label, icon, key) ->
                        NavigationBarItem(
                            selected = selectedTab == key,
                            onClick = { selectedTab = key },
                            icon = { Icon(icon, contentDescription = label) },
                            label = { Text(label) }
                        )
                    }
                }
            }
            if (commentsOpen) {
                AlertDialog(
                    onDismissRequest = { commentsOpen = false },
                    title = { Text("Комментарии") },
                    text = { Text("В демоверсии комментарии пока не синхронизируются с другими пользователями.") },
                    confirmButton = {
                        TextButton(onClick = { commentsOpen = false }) { Text("Закрыть") }
                    }
                )
            }
            Text(
                "Проведи вверх или вниз для смены видео",
                color = Color.White.copy(alpha = 0.65f),
                fontSize = 11.sp,
                modifier = Modifier.align(Alignment.Center).padding(top = 150.dp)
            )
        }
    }
}

private fun timeAgo(publishedAt: Long, now: Long): String {
    val seconds = ((now - publishedAt).coerceAtLeast(0L)) / 1000L
    return when {
        seconds < 60 -> "${seconds} сек. назад"
        seconds < 3600 -> "${seconds / 60} мин. назад"
        seconds < 86400 -> "${seconds / 3600} ч. назад"
        else -> "${seconds / 86400} дн. назад"
    }
}
