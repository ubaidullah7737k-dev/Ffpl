package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ui.theme.MyApplicationTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                val navController = rememberNavController()
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    NavHost(navController = navController, startDestination = "dashboard") {
                        composable("dashboard") { DashboardScreen(navController) }
                        composable("aim_drill") { AimDrillScreen(navController) }
                        composable("sensitivity") { SensitivityCalculatorScreen(navController) }
                        composable("hud_guide") { HudGuideScreen(navController) }
                        composable("reflex_test") { ReflexTestScreen(navController) }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.SportsEsports,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            "FF Aim & Sensitivity Pro",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    "TRAINING PANEL: ACTIVE",
                                    color = Color(0xFF00E676),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    "Auto-Aim Lock (3-4 Tap Burst)",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            Icon(
                                imageVector = Icons.Default.Verified,
                                contentDescription = null,
                                tint = Color(0xFF00E676),
                                modifier = Modifier.size(36.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                        LinearProgressIndicator(
                            progress = { 1f },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(8.dp)
                                .clip(RoundedCornerShape(4.dp)),
                            color = Color(0xFF00E676),
                            trackColor = MaterialTheme.colorScheme.surface
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            "Optimized for 3-4 bullet headshot calibration and recoil control.",
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            item {
                Text(
                    "TRAINING MODULES",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(vertical = 4.dp)
                )
            }

            item {
                MenuCard(
                    title = "Aim Lock Practice Drill",
                    subtitle = "Practice 3-4 burst fire & automatic target lock simulation",
                    icon = Icons.Default.TrackChanges,
                    onClick = { navController.navigate("aim_drill") }
                )
            }

            item {
                MenuCard(
                    title = "Sensitivity & DPI Calculator",
                    subtitle = "Best General, Red Dot & Scope settings for headshots",
                    icon = Icons.Default.Tune,
                    onClick = { navController.navigate("sensitivity") }
                )
            }

            item {
                MenuCard(
                    title = "Custom HUD Layout Guide",
                    subtitle = "3-finger and 4-finger claw setup for faster drag headshots",
                    icon = Icons.Default.Gamepad,
                    onClick = { navController.navigate("hud_guide") }
                )
            }

            item {
                MenuCard(
                    title = "Reflex & Reaction Speed Test",
                    subtitle = "Test your tap response time for lightning-fast sniper flicks",
                    icon = Icons.Default.FlashOn,
                    onClick = { navController.navigate("reflex_test") }
                )
            }
        }
    }
}

@Composable
fun MenuCard(title: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitle,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AimDrillScreen(navController: NavController) {
    var shotCount by remember { mutableStateOf(0) }
    var targetLocked by remember { mutableStateOf(false) }
    var score by remember { mutableStateOf(0) }
    var message by remember { mutableStateOf("Tap 3 to 4 times to trigger 3rd/4th Shot Auto-Aim Lock!") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Aim Lock Drill (3-4 Tap Burst)", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                StatBadge("Burst Shots", "$shotCount / 4")
                StatBadge("Score", "$score")
                StatBadge("Lock State", if (targetLocked) "LOCKED 🔒" else "READY 🎯", if (targetLocked) Color(0xFF00E676) else MaterialTheme.colorScheme.primary)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Text(
                    text = message,
                    modifier = Modifier.padding(16.dp),
                    textAlign = TextAlign.Center,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color(0xFF0D0D0D))
                    .clickable {
                        shotCount++
                        if (shotCount >= 4) {
                            targetLocked = true
                            score += 100
                            message = "🔥 3-4 FIRE BURST! AUTO-AIM LOCKED ON HEAD! +100 PTS"
                        } else {
                            message = "Shot $shotCount: Recoil stabilizing. Keep firing until 4th shot lock!"
                        }
                    },
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val cx = size.width / 2
                    val cy = size.height / 2
                    val crossColor = if (targetLocked) Color(0xFF00E676) else Color.Red

                    // Dynamic recoil ring expanding on shots 1-3, locking on 4
                    val radius = 50f + (shotCount * 8f)
                    drawCircle(color = crossColor.copy(alpha = 0.5f), radius = radius, center = Offset(cx, cy), style = androidx.compose.ui.graphics.drawscope.Stroke(width = 3f))
                    drawCircle(color = crossColor, radius = 8f, center = Offset(cx, cy))
                    
                    drawLine(color = crossColor, start = Offset(cx - 35f, cy), end = Offset(cx - 10f, cy), strokeWidth = 3f)
                    drawLine(color = crossColor, start = Offset(cx + 10f, cy), end = Offset(cx + 35f, cy), strokeWidth = 3f)
                    drawLine(color = crossColor, start = Offset(cx, cy - 35f), end = Offset(cx, cy - 10f), strokeWidth = 3f)
                    drawLine(color = crossColor, start = Offset(cx, cy + 10f), end = Offset(cx, cy + 35f), strokeWidth = 3f)
                }

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.offset(y = (-40).dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(if (targetLocked) 75.dp else 50.dp)
                            .clip(CircleShape)
                            .background(if (targetLocked) Color(0xFF00E676) else MaterialTheme.colorScheme.primary),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (targetLocked) Icons.Default.Lock else Icons.Default.Person,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = if (targetLocked) "HEADSHOT AIM LOCKED" else "TARGET DUMMY",
                        color = if (targetLocked) Color(0xFF00E676) else Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }

                Text(
                    text = "TAP TO FIRE (3-4 SHOTS BURST)",
                    color = Color.Gray,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 16.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    shotCount = 0
                    targetLocked = false
                    message = "Drill reset. Tap 3-4 times to test auto-aim lock."
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Icon(Icons.Default.Refresh, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Reset Drill", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun StatBadge(label: String, value: String, valueColor: Color = MaterialTheme.colorScheme.onSurface) {
    Card(
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = label, fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(modifier = Modifier.height(2.dp))
            Text(text = value, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = valueColor)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SensitivityCalculatorScreen(navController: NavController) {
    var selectedDevice by remember { mutableStateOf("6GB / 8GB RAM (Standard)") }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Sensitivity & DPI Calculator", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text(
                    "Select Your Device RAM / Performance:",
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.primary
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    DeviceChip("4GB RAM", selectedDevice == "4GB RAM") { selectedDevice = "4GB RAM" }
                    DeviceChip("6GB / 8GB", selectedDevice == "6GB / 8GB RAM (Standard)") { selectedDevice = "6GB / 8GB RAM (Standard)" }
                    DeviceChip("12GB+ / Pro", selectedDevice == "12GB+ / Pro") { selectedDevice = "12GB+ / Pro" }
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Tune, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                "Optimized Pro Settings (${selectedDevice})",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )
                        }
                        Spacer(modifier = Modifier.height(16.dp))

                        SensitivityRow("General (Free Look & Drag)", if (selectedDevice == "4GB RAM") "98" else "96")
                        SensitivityRow("Red Dot Sight", if (selectedDevice == "4GB RAM") "95" else "94")
                        SensitivityRow("2x Scope", if (selectedDevice == "4GB RAM") "92" else "91")
                        SensitivityRow("4x Scope", if (selectedDevice == "4GB RAM") "90" else "89")
                        SensitivityRow("AWM Scope", if (selectedDevice == "4GB RAM") "55" else "52")
                        SensitivityRow("Free Look", if (selectedDevice == "4GB RAM") "80" else "75")
                        SensitivityRow("DPI Recommendation", if (selectedDevice == "4GB RAM") "540 DPI" else if (selectedDevice == "6GB / 8GB RAM (Standard)") "580 DPI" else "600 DPI")
                    }
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Pro Tip for 3-4 Burst Headshots:", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            "With these sensitivity values, pull your fire button upwards smoothly after the 2nd bullet. The crosshair will naturally lock onto the enemy's head on the 3rd/4th shot.",
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun RowScope.DeviceChip(text: String, selected: Boolean, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .weight(1f)
            .height(48.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(10.dp),
        color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = text,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                color = if (selected) Color.White else MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun SensitivityRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = label, fontSize = 14.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Surface(
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.2f),
            shape = RoundedCornerShape(6.dp)
        ) {
            Text(
                text = value,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                fontSize = 14.sp
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HudGuideScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Custom HUD Layout Guide", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                HudTipCard(
                    title = "3-Finger Claw Setup",
                    description = "Left thumb moves character, Left index finger handles Gloo Wall / Crouch, Right thumb handles Aim & Fire button. Ideal for fast drag headshots."
                )
            }
            item {
                HudTipCard(
                    title = "4-Finger Claw Setup",
                    description = "Top left index handles Jump & Gloo wall. Top right index handles Fire button. Thumbs handle movement and camera rotation. Zero delay reaction."
                )
            }
            item {
                HudTipCard(
                    title = "Fire Button Size & Position",
                    description = "Set Fire Button size to 45% - 52% and place it lower right on the screen. This gives your thumb maximum vertical distance to drag up for 3-4 bullet headshot lock."
                )
            }
        }
    }
}

@Composable
fun HudTipCard(title: String, description: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF00E676))
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = MaterialTheme.colorScheme.onSurface)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = description, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReflexTestScreen(navController: NavController) {
    var gameState by remember { mutableStateOf("waiting") }
    var startTime by remember { mutableStateOf(0L) }
    var reactionTime by remember { mutableStateOf(0L) }
    var message by remember { mutableStateOf("Tap 'Start Test' and tap as fast as you can when the screen turns GREEN!") }
    val scope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Reflex Speed Test", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            val boxColor = when (gameState) {
                "waiting" -> MaterialTheme.colorScheme.surfaceVariant
                "ready" -> Color.Red
                "clicked" -> Color(0xFF00E676)
                else -> MaterialTheme.colorScheme.surfaceVariant
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(300.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(boxColor)
                    .clickable {
                        when (gameState) {
                            "ready" -> {
                                val elapsed = System.currentTimeMillis() - startTime
                                reactionTime = elapsed
                                gameState = "clicked"
                                message = "Your Reflex Time: ${elapsed}ms! Excellent for quick sniper flicks."
                            }
                            "waiting", "clicked" -> {
                                gameState = "ready"
                                message = "Wait for GREEN..."
                                scope.launch {
                                    delay(Random.nextLong(1500, 3500))
                                    if (gameState == "ready") {
                                        startTime = System.currentTimeMillis()
                                    }
                                }
                            }
                        }
                    },
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = when (gameState) {
                            "ready" -> Icons.Default.Timer
                            "clicked" -> Icons.Default.CheckCircle
                            else -> Icons.Default.PlayArrow
                        },
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = when (gameState) {
                            "waiting" -> "Tap to Start Test"
                            "ready" -> "WAIT FOR GREEN..."
                            "clicked" -> "${reactionTime} ms"
                            else -> "Tap to Start"
                        },
                        color = Color.White,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Text(
                    text = message,
                    modifier = Modifier.padding(16.dp),
                    textAlign = TextAlign.Center,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    gameState = "ready"
                    message = "Wait for GREEN..."
                    scope.launch {
                        delay(Random.nextLong(1000, 3000))
                        startTime = System.currentTimeMillis()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Start Reaction Test", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}
