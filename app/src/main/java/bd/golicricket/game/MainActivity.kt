package bd.golicricket.game

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Gold = Color(0xFFFFD34E)
private val Lime = Color(0xFFB8F000)
private val Deep = Color(0xFF12392D)
private val Green = Color(0xFF22B900)
private val Orange = Color(0xFFFF7900)
private val Blue = Color(0xFF07538E)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.TRANSPARENT
        window.navigationBarColor = android.graphics.Color.rgb(18, 42, 32)
        setContent { GoliHome() }
    }
}

@Composable
private fun GoliHome() {
    var page by remember { mutableStateOf("HOME") }
    MaterialTheme(colorScheme = darkColorScheme(primary = Gold, background = Deep)) {
        Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF47B7E8), Color(0xFFFFD28B), Color(0xFF8B4D29), Color(0xFF183A2C))))) {
            // Stylized colourful Bangladeshi para lane backdrop
            Row(Modifier.fillMaxWidth().fillMaxHeight(0.68f), horizontalArrangement = Arrangement.SpaceBetween) {
                Column(Modifier.fillMaxHeight().fillMaxWidth(0.22f), verticalArrangement = Arrangement.SpaceEvenly) {
                    AlleyBuilding(Color(0xFFB85B39)); AlleyBuilding(Color(0xFF2F786A)); AlleyBuilding(Color(0xFFC77A37))
                }
                Column(Modifier.fillMaxHeight().fillMaxWidth(), verticalArrangement = Arrangement.SpaceEvenly) {
                    AlleyBuilding(Color(0xFFCB714A)); AlleyBuilding(Color(0xFF3B8274)); AlleyBuilding(Color(0xFFB65C3E))
                }
            }
            Column(Modifier.fillMaxSize()) {
                // Top HUD: coins, level/profile, settings and inbox
                Row(Modifier.fillMaxWidth().padding(start = 12.dp, end = 12.dp, top = 8.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clip(RoundedCornerShape(30.dp)).background(Color(0xE8172928)).padding(start = 8.dp, end = 5.dp, top = 5.dp, bottom = 5.dp)) {
                        Text("🪙", fontSize = 22.sp)
                        Text("12,450", color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Black)
                        Spacer(Modifier.width(6.dp))
                        HudCircle("+", Green) { page = "COINS" }
                    }
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        HudIcon(Icons.Default.Settings) { page = "SETTINGS" }
                        HudIcon(Icons.Default.Mail) { page = "MESSAGES" }
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clip(RoundedCornerShape(22.dp)).background(Color(0xE8172928)).padding(horizontal = 8.dp, vertical = 5.dp)) {
                            Icon(Icons.Default.Person, null, tint = Color(0xFFB5E9F7), modifier = Modifier.size(24.dp))
                            Spacer(Modifier.width(4.dp))
                            Column {
                                Text("LVL 7", color = Color.White, fontWeight = FontWeight.Black, fontSize = 16.sp)
                                Box(Modifier.width(48.dp).height(5.dp).clip(CircleShape).background(Color.DarkGray)) {
                                    Box(Modifier.fillMaxWidth(0.62f).fillMaxHeight().clip(CircleShape).background(Lime))
                                }
                            }
                        }
                    }
                }
                // Game title and para atmosphere
                Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(horizontal = 12.dp)) {
                        Text("🔴 ঢাকার গলি", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Black)
                        Text("GOLI", color = Lime, fontSize = 64.sp, fontWeight = FontWeight.Black, letterSpacing = 1.sp)
                        Text("CRICKET", color = Color.White, fontSize = 43.sp, fontWeight = FontWeight.Black, letterSpacing = 1.sp)
                        Text("🏏", fontSize = 76.sp)
                        Text("বাংলার গলির ক্রিকেট", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
                        Text("MADE IN BANGLADESH 🇧🇩", color = Gold, fontSize = 12.sp, fontWeight = FontWeight.Black, letterSpacing = 1.sp)
                    }
                }
                // Bottom game menu buttons, matching the reference order and chunky style
                Column(Modifier.fillMaxWidth().padding(horizontal = 24.dp).padding(bottom = 10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    GameButton("▶  PLAY MATCH", Green, Color.White) { page = "PLAY MATCH" }
                    Spacer(Modifier.height(8.dp))
                    GameButton("🏏  QUICK 3 OVER", Orange, Color.White) { page = "QUICK 3 OVER" }
                    Spacer(Modifier.height(8.dp))
                    GameButton("🏆  PARA TOURNAMENT", Color(0xFF00A878), Color.White) { page = "PARA TOURNAMENT" }
                    Spacer(Modifier.height(8.dp))
                    GameButton("⚙  SETTINGS", Blue, Color.White) { page = "SETTINGS" }
                }
                Box(Modifier.fillMaxWidth().height(24.dp).background(Color(0xE8172928)), contentAlignment = Alignment.Center) {
                    Text("v1.0.0  •  TAP TO PLAY  •  MADE IN BANGLADESH", color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold, letterSpacing = 0.7.sp)
                }
            }
            if (page != "HOME") {
                AlertDialog(onDismissRequest = { page = "HOME" }, title = { Text(page) }, text = { Text("This menu will be developed in the next game milestone.") }, confirmButton = { TextButton(onClick = { page = "HOME" }) { Text("OK") } })
            }
        }
    }
}

@Composable
private fun AlleyBuilding(color: Color) {
    Column(Modifier.fillMaxWidth().padding(3.dp).clip(RoundedCornerShape(5.dp)).background(color).padding(5.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
        repeat(2) {
            Row(horizontalArrangement = Arrangement.SpaceEvenly, modifier = Modifier.fillMaxWidth()) {
                repeat(2) { Box(Modifier.weight(1f).padding(2.dp).height(19.dp).clip(RoundedCornerShape(2.dp)).background(Color(0xFF164B51))) }
            }
        }
    }
}

@Composable
private fun HudCircle(label: String, color: Color, onClick: () -> Unit) {
    IconButton(onClick = onClick, modifier = Modifier.size(30.dp).clip(CircleShape).background(color)) {
        Text(label, color = Color.White, fontWeight = FontWeight.Black, fontSize = 22.sp)
    }
}

@Composable
private fun HudIcon(icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    Box(Modifier.size(39.dp).clip(CircleShape).background(Color(0xE8172928)), contentAlignment = Alignment.Center) {
        IconButton(onClick = onClick, modifier = Modifier.fillMaxSize()) { Icon(icon, null, tint = Color.White) }
    }
}

@Composable
private fun GameButton(label: String, color: Color, textColor: Color, onClick: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxWidth().height(62.dp)
            .shadow(9.dp, RoundedCornerShape(50), clip = false)
            .clip(RoundedCornerShape(50))
            .background(Brush.verticalGradient(listOf(color.copy(alpha = 0.72f), color, color.copy(alpha = 0.82f))))
            .border(2.dp, Color.White.copy(alpha = 0.55f), RoundedCornerShape(50))
            .padding(4.dp)
            .clip(RoundedCornerShape(50))
            .background(Brush.verticalGradient(listOf(Color.White.copy(alpha = 0.22f), Color.Transparent, Color.Black.copy(alpha = 0.12f))))
    ) {
        Box(Modifier.align(Alignment.TopCenter).padding(top = 3.dp).fillMaxWidth(0.72f).height(9.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.22f)))
        Surface(
            onClick = onClick,
            modifier = Modifier.fillMaxSize(),
            shape = RoundedCornerShape(50),
            color = Color.Transparent
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text(label, fontSize = 18.sp, fontWeight = FontWeight.Black, color = textColor, textAlign = TextAlign.Center, letterSpacing = 0.4.sp)
            }
        }
    }
}
