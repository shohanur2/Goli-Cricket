package bd.golicricket.game
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity: ComponentActivity(){ override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);setContent { Screen() }} }
@Composable fun Screen(){
 val bg=Color(0xFF071F18); val gold=Color(0xFFFFC857); var page by remember{mutableStateOf("HOME")}
 MaterialTheme(colorScheme=darkColorScheme(primary=gold,background=bg,surface=Color(0xFF174D38))){
  Column(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0xFF15583D),bg))).padding(20.dp),horizontalAlignment=Alignment.CenterHorizontally){
   Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween,verticalAlignment=Alignment.CenterVertically){Column{Text("GOLI",fontSize=36.sp,fontWeight=FontWeight.Black,color=Color.White,letterSpacing=4.sp);Text("CRICKET",fontSize=20.sp,fontWeight=FontWeight.ExtraBold,color=gold,letterSpacing=5.sp)};IconButton({page="SETTINGS"}){Icon(Icons.Default.Settings,null,tint=Color.White)}}
   Spacer(Modifier.height(22.dp))
   Box(Modifier.fillMaxWidth().weight(1f).background(Brush.linearGradient(listOf(Color(0xFF28784E),Color(0xFF102D24))),RoundedCornerShape(28.dp)),contentAlignment=Alignment.Center){Column(horizontalAlignment=Alignment.CenterHorizontally){Text("🏏",fontSize=76.sp);Text("PARAR MATH",fontSize=27.sp,fontWeight=FontWeight.Black,color=gold);Text("STREET CRICKET • BANGLADESH",fontSize=11.sp,color=Color.White);Spacer(Modifier.height(16.dp));Text("বন্ধুদের সাথে জমবে খেলা!",color=Color.White,fontSize=16.sp);Text("MADE IN BANGLADESH 🇧🇩",color=gold,fontWeight=FontWeight.Bold)}} 
   Spacer(Modifier.height(18.dp))
   Button({page="PLAY"},Modifier.fillMaxWidth().height(58.dp),shape=RoundedCornerShape(16.dp),colors=ButtonDefaults.buttonColors(containerColor=gold,contentColor=bg)){Icon(Icons.Default.SportsCricket,null);Spacer(Modifier.width(8.dp));Text("PLAY NOW",fontSize=19.sp,fontWeight=FontWeight.Black)}
   Spacer(Modifier.height(12.dp));Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.spacedBy(10.dp)){listOf("TOURNAMENT","CUSTOM MATCH").forEach{label->Button({page=label},Modifier.weight(1f).height(54.dp),shape=RoundedCornerShape(14.dp),colors=ButtonDefaults.buttonColors(containerColor=Color(0xFF174D38))){Text(label,fontSize=10.sp)}}}
   Spacer(Modifier.height(12.dp));NavigationBar(containerColor=Color(0xFF09271E)){listOf("HOME","PROFILE","SETTINGS").forEach{item->NavigationBarItem(selected=page==item,onClick={page=item},icon={Icon(when(item){"PROFILE"->Icons.Default.Person;"SETTINGS"->Icons.Default.Settings;else->Icons.Default.Home},null)},label={Text(item)})}}
   if(page!="HOME") Text("$page • NEXT SCREEN",color=gold,fontWeight=FontWeight.Bold,modifier=Modifier.padding(top=8.dp))
  }
 }
}
// CI rebuild trigger
