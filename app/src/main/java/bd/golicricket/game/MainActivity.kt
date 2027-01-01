package bd.golicricket.game

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Forest = Color(0xFF09291F)
private val Deep = Color(0xFF061B15)
private val Gold = Color(0xFFFFC857)
private val Cream = Color(0xFFFFF5D9)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { GoliCricketApp() }
    }
}

@Composable
fun GoliCricketApp() {
    var selected by remember { mutableStateOf("HOME") }
    MaterialTheme(colorScheme = darkColorScheme(primary = Gold, background = Deep, surface = Forest, onPrimary = Deep, onBackground = Cream, onSurface = Cream)) {
        Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF164B36), Deep, Color(0xFF03120E))))) {
            Column(Modifier.fillMaxSize().padding(horizontal = 22.dp, vertical = 18.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("🇧🇩  MADE IN BANGLADESH", color = Gold, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text("⚙", color = Cream, fontSize = 25.sp)
                }
                Spacer(Modifier.height(42.dp))
                Text("GOLI", color = Cream, fontSize = 54.sp, fontWeight = FontWeight.Black, letterSpacing = 5.sp)
                Text("CRICKET", color = Gold, fontSize = 29.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 8.sp)
                Text("PARAR MATH. BONDHuder MATCH.", color = Cream.copy(alpha = .75f), fontSize = 10.sp, letterSpacing = 2.sp)
                Spacer(Modifier.height(30.dp))
                Box(Modifier.fillMaxWidth().height(190.dp).background(Color(0xFF23583E), RoundedCornerShape(22.dp)).border(1.dp, Gold.copy(alpha = .55f), RoundedCornerShape(22.dp)), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("🏏", fontSize = 64.sp)
                        Text("STREET CRICKET", color = Cream, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                        Text("Rickshaw • Para • Tape Tennis Ball", color = Cream.copy(alpha = .8f), fontSize = 11.sp)
                    }
                }
                Spacer(Modifier.height(28.dp))
                Button(onClick = { selected = "PLAY" }, modifier = Modifier.fillMaxWidth().height(58.dp), shape = RoundedCornerShape(16.dp), colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Deep)) {
                    Text("PLAY NOW  ▶", fontSize = 18.sp, fontWeight = FontWeight.Black, letterSpacing = 1.sp)
                }
                Spacer(Modifier.height(12.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    MenuTile("TOURNAMENT", "🏆", Modifier.weight(1f)) { selected = "TOURNAMENT" }
                    MenuTile("CUSTOM MATCH", "⚡", Modifier.weight(1f)) { selected = "CUSTOM MATCH" }
                }
                Spacer(Modifier.height(12.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    MenuTile("PROFILE", "👤", Modifier.weight(1f)) { selected = "PROFILE" }
                    MenuTile("SETTINGS", "⚙️", Modifier.weight(1f)) { selected = "SETTINGS" }
                }
                Spacer(Modifier.weight(1f))
                Text(if (selected == "HOME") "WELCOME TO YOUR PARA!" else "$selected  •  COMING IN THE NEXT BUILD", color = Gold, fontSize = 11.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                Spacer(Modifier.height(12.dp))
                Text("GOLI CRICKET  •  VERSION 0.1.0", color = Cream.copy(alpha = .45f), fontSize = 9.sp, letterSpacing = 1.sp)
            }
        }
    }
}

@Composable
private fun MenuTile(title: String, emoji: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    OutlinedButton(onClick = onClick, modifier = modifier.height(66.dp), shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.outlinedButtonColors(contentColor = Cream)) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(emoji, fontSize = 18.sp)
            Text(title, fontSize = 9.sp, fontWeight = FontWeight.Bold, letterSpacing = .5.sp)
        }
    }
}
