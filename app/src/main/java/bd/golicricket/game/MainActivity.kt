package bd.golicricket.game

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Gold = Color(0xFFFFD34E)
private val Green = Color(0xFF39C900)
private val Orange = Color(0xFFFF7800)
private val Navy = Color(0xFF07518C)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = android.graphics.Color.TRANSPARENT
        window.navigationBarColor = android.graphics.Color.rgb(20, 37, 28)
        setContent { GoliHome() }
    }
}

@Composable
private fun GoliHome() {
    var page by remember { mutableStateOf("HOME") }
    MaterialTheme(colorScheme = darkColorScheme(primary = Gold, background = Color(0xFF143B2C))) {
        Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF55BCEB), Color(0xFFFFD18A), Color(0xFF6A3B1F))))) {
            // Colourful para-inspired illustrated backdrop
            Column(Modifier.fillMaxSize()) {
                Box(Modifier.fillMaxWidth().weight(1f).background(Brush.verticalGradient(listOf(Color(0xFF48B9EC), Color(0xFFFFD18A), Color(0xFF8A4C25))))) {
                    Row(Modifier.fillMaxWidth().padding(top = 18.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Top) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(start = 14.dp).clip(RoundedCornerShape(30.dp)).background(Color(0xDD172C28)).padding(horizontal = 12.dp, vertical = 7.dp)) {
                            Text("🪙", fontSize = 22.sp); Spacer(Modifier.width(5.dp)); Text("12,450", color = Color.White, fontWeight = FontWeight.Black, fontSize = 18.sp)
                            Spacer(Modifier.width(8.dp)); Box(Modifier.size(29.dp).clip(CircleShape).background(Green), contentAlignment = Alignment.Center) { Text("+", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Black) }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(end = 12.dp)) {
                            RoundIcon(Icons.Default.Settings) { page = "SETTINGS" }
                            RoundIcon(Icons.Default.Person) { page = "PROFILE" }
                        }
                    }
                    Column(Modifier.align(Alignment.Center).padding(horizontal = 14.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("🏘️  🪁  🏏", fontSize = 36.sp)
                        Text("GOLI", fontSize = 64.sp, fontWeight = FontWeight.Black, color = Color(0xFFB9F500), letterSpacing = 2.sp)
                        Text("CRICKET", fontSize = 43.sp, fontWeight = FontWeight.Black, color = Color.White, letterSpacing = 1.sp)
                        Text("বাংলার গলির ক্রিকেট", fontSize = 19.sp, color = Color.White, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(12.dp))
                        Text("🏏", fontSize = 86.sp)
                        Text("MADE IN BANGLADESH 🇧🇩", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Black, letterSpacing = 1.2.sp)
                    }
                    Column(Modifier.align(Alignment.BottomCenter).fillMaxWidth().padding(horizontal = 24.dp).padding(bottom = 16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        GameButton("▶  PLAY MATCH", Green, Color.White) { page = "PLAY MATCH" }
                        Spacer(Modifier.height(9.dp))
                        GameButton("🏏  QUICK 3 OVER", Orange, Color.White) { page = "QUICK 3 OVER" }
                        Spacer(Modifier.height(9.dp))
                        GameButton("🏆  PARA TOURNAMENT", Color(0xFF00A875), Color.White) { page = "PARA TOURNAMENT" }
                        Spacer(Modifier.height(9.dp))
                        GameButton("⚙  SETTINGS", Navy, Color.White) { page = "SETTINGS" }
                    }
                }
                Box(Modifier.fillMaxWidth().height(30.dp).background(Color(0xFF17251E)), contentAlignment = Alignment.Center) {
                    Text("v0.1.1  •  TAP TO PLAY  •  MADE IN BANGLADESH", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                }
            }
            if (page != "HOME") {
                AlertDialog(onDismissRequest = { page = "HOME" }, title = { Text(page) }, text = { Text("This screen is coming in the next development step.") }, confirmButton = { TextButton(onClick = { page = "HOME" }) { Text("OK") } })
            }
        }
    }
}

@Composable
private fun RoundIcon(icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    IconButton(onClick = onClick, modifier = Modifier.size(42.dp).clip(CircleShape).background(Color(0xDD173D50))) {
        Icon(icon, null, tint = Color.White)
    }
}

@Composable
private fun GameButton(label: String, color: Color, textColor: Color, onClick: () -> Unit) {
    Button(onClick = onClick, modifier = Modifier.fillMaxWidth().height(57.dp), shape = RoundedCornerShape(22.dp), colors = ButtonDefaults.buttonColors(containerColor = color, contentColor = textColor), elevation = ButtonDefaults.buttonElevation(defaultElevation = 5.dp, pressedElevation = 1.dp), contentPadding = PaddingValues(8.dp)) {
        Text(label, fontSize = 19.sp, fontWeight = FontWeight.Black, textAlign = TextAlign.Center, letterSpacing = 0.5.sp)
    }
}
