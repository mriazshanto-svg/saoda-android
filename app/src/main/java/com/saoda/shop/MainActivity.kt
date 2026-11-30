package com.saoda.shop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Orange = Color(0xFFE88A45)
private val Ink = Color(0xFF242B35)
private val Canvas = Color(0xFFF5F5F2)

data class Product(val title:String,val subtitle:String,val price:Int,val emoji:String,val category:String)
val sampleProducts = listOf(
 Product("Premium Cotton Tee","Soft everyday essentials",650,"👕","Fashion"),
 Product("Minimal Tote Bag","Carry your daily picks",450,"👜","Accessories"),
 Product("Classic Sneakers","Comfort meets style",1850,"👟","Fashion"),
 Product("Ceramic Coffee Mug","Slow mornings, better coffee",380,"☕","Home"),
 Product("Wireless Earbuds","Music wherever you go",1450,"🎧","Electronics"),
 Product("Soft Cushion","Make home feel warmer",720,"🛋️","Home")
)

class MainActivity : ComponentActivity() {
 override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); setContent { SaodaApp() } }
}

@Composable fun SaodaApp() {
 var query by remember { mutableStateOf("") }
 var category by remember { mutableStateOf("All") }
 var cart by remember { mutableStateOf(0) }
 var selectedTab by remember { mutableStateOf("Home") }
 val categories = listOf("All","Fashion","Home","Accessories","Electronics")
 val shown = sampleProducts.filter { (category=="All" || it.category==category) && it.title.contains(query,true) }
 MaterialTheme(colorScheme=lightColorScheme(primary=Orange,background=Canvas,surface=Color.White,onSurface=Ink)) {
  Scaffold(containerColor=Canvas,bottomBar={
   NavigationBar(containerColor=Color.White) {
    listOf("Home","Wishlist","Cart","Profile").forEach { tab ->
     NavigationBarItem(selected=selectedTab==tab,onClick={selectedTab=tab},icon={Icon(when(tab){"Home"->Icons.Default.Home;"Cart"->Icons.Default.ShoppingBag;"Profile"->Icons.Default.Person;else->Icons.Default.FavoriteBorder},tab)},label={Text(tab)})
    }
   }
  }) { padding ->
   LazyColumn(modifier=Modifier.fillMaxSize().padding(padding),contentPadding=PaddingValues(18.dp),verticalArrangement=Arrangement.spacedBy(16.dp)) {
    item {
     Row(verticalAlignment=Alignment.CenterVertically,modifier=Modifier.fillMaxWidth()) {
      Column(Modifier.weight(1f)) { Text("SAODA",fontSize=26.sp,fontWeight=FontWeight.Bold,color=Ink); Text("সওদা  •  সব পছন্দের, এক ঠিকানা।",fontSize=12.sp,color=Orange) }
      Surface(shape=RoundedCornerShape(16.dp),color=Color.White) { Row(Modifier.padding(12.dp),verticalAlignment=Alignment.CenterVertically){Icon(Icons.Default.ShoppingBag,null,tint=Orange);Text(" $cart")} }
     }
    }
    item {
     Surface(color=Color(0xFFFFEBDD),shape=RoundedCornerShape(24.dp),modifier=Modifier.fillMaxWidth()) {
      Column(Modifier.padding(20.dp)) {
       Text("EVERYDAY, ELEVATED",color=Orange,fontSize=12.sp,fontWeight=FontWeight.Bold)
       Text("Discover your\nnew favourites.",fontSize=28.sp,fontWeight=FontWeight.Bold,color=Ink)
       Text("Thoughtful picks for everyday life.",color=Ink.copy(alpha=.7f))
      }
     }
    }
    item { OutlinedTextField(query,{query=it},modifier=Modifier.fillMaxWidth(),placeholder={Text("Search products")},leadingIcon={Icon(Icons.Default.Search,null)},singleLine=true,shape=RoundedCornerShape(18.dp)) }
    item { Text("Explore categories",fontWeight=FontWeight.Bold,fontSize=18.sp) }
    item { Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) { categories.forEach { c -> FilterChip(selected=category==c,onClick={category=c},label={Text(c)}) } } }
    item { Text("Picked for you",fontWeight=FontWeight.Bold,fontSize=20.sp) }
    items(shown) { p ->
     Surface(shape=RoundedCornerShape(22.dp),color=Color.White,modifier=Modifier.fillMaxWidth()) {
      Row(Modifier.padding(14.dp),verticalAlignment=Alignment.CenterVertically) {
       Surface(color=Canvas,shape=RoundedCornerShape(16.dp),modifier=Modifier.size(90.dp)) { Box(contentAlignment=Alignment.Center){Text(p.emoji,fontSize=40.sp)} }
       Column(Modifier.weight(1f).padding(start=14.dp)) { Text(p.title,fontWeight=FontWeight.SemiBold,fontSize=16.sp);Text(p.subtitle,color=Color.Gray,fontSize=12.sp);Text("৳ ${p.price}",color=Orange,fontWeight=FontWeight.Bold,modifier=Modifier.padding(top=6.dp)) }
       Button(onClick={cart++},shape=RoundedCornerShape(14.dp)) { Text("Add") }
      }
     }
    }
    item { Text("SAODA • Shopping made simple.",color=Color.Gray,fontSize=12.sp,modifier=Modifier.padding(vertical=10.dp)) }
   }
  }
 }
}