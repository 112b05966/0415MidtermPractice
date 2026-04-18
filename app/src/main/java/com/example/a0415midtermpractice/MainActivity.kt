package com.example.a0415midtermpractice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectableGroup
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


val PrimaryBrown = Color(0xFF74512D)
val AccentGold = Color(0xFFAF8F6F)
val BgCream = Color(0xFFF8F4E1)
val SoftWhite = Color(0xFFFEFAF6)

data class Drink(val name: String, val imageResId: Int)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = BgCream) {
                    DrinkOrderApp()
                }
            }
        }
    }
}

@Composable
fun DrinkOrderApp() {
    val drinkList = listOf(
        Drink("珍珠奶茶", R.drawable.bubble_tea),
        Drink("四季春", R.drawable.green_tea),
        Drink("經典拿鐵", R.drawable.latte),
        Drink("翡翠檸檬", R.drawable.lemon_tea)
    )
    val sugarLevels = listOf("全糖", "半糖", "微糖", "無糖")
    val iceLevels = listOf("正常", "少冰", "薄冰", "去冰")

    var selectedDrink by remember { mutableStateOf(drinkList[0]) }
    var selectedSugar by remember { mutableStateOf("半糖") }
    var selectedIce by remember { mutableStateOf("少冰") }
    var orderResult by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(Brush.verticalGradient(listOf(PrimaryBrown, AccentGold)))
                .padding(24.dp)
        ) {
            Column(modifier = Modifier.align(Alignment.CenterStart)) {
                Text("Refresh Your Mind", color = SoftWhite.copy(0.7f), fontSize = 14.sp, letterSpacing = 2.sp)
                Text("飲料點餐 APP ", color = SoftWhite, fontSize = 36.sp, fontWeight = FontWeight.Black)
            }
            Icon(
                Icons.Default.ShoppingCart,
                contentDescription = null,
                tint = SoftWhite,
                modifier = Modifier.align(Alignment.TopEnd).size(30.dp)
            )
        }

        Column(
            modifier = Modifier
                .offset(y = (-40).dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp))
                .background(SoftWhite)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                modifier = Modifier
                    .size(200.dp)
                    .shadow(20.dp, CircleShape, ambientColor = PrimaryBrown, spotColor = PrimaryBrown),
                shape = CircleShape,
                color = BgCream,
                border = BorderStroke(4.dp, SoftWhite)
            ) {
                Image(
                    painter = painterResource(id = selectedDrink.imageResId),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize().clip(CircleShape),
                    contentScale = ContentScale.Crop
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                selectedDrink.name,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = PrimaryBrown
            )

            Spacer(modifier = Modifier.height(30.dp))

            SectionTitle("精選飲品")
            Column(modifier = Modifier.selectableGroup(), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    drinkList.take(2).forEach { drink ->
                        DrinkCard(drink.name, selectedDrink.name, Modifier.weight(1f)) { selectedDrink = drink }
                    }
                }
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    drinkList.takeLast(2).forEach { drink ->
                        DrinkCard(drink.name, selectedDrink.name, Modifier.weight(1f)) { selectedDrink = drink }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            SectionTitle("甜度調整")
            Row(modifier = Modifier.fillMaxWidth().selectableGroup(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                sugarLevels.forEach { OptionChip(it, selectedSugar, Modifier.weight(1f)) { selectedSugar = it } }
            }

            Spacer(modifier = Modifier.height(24.dp))

            SectionTitle("冰塊比例")
            Row(modifier = Modifier.fillMaxWidth().selectableGroup(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                iceLevels.forEach { OptionChip(it, selectedIce, Modifier.weight(1f)) { selectedIce = it } }
            }

            Spacer(modifier = Modifier.height(40.dp))

            Button(
                onClick = { orderResult = "✨ 確認訂單！\n您點的是:\n${selectedDrink.name}($selectedSugar / $selectedIce)" },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryBrown),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 10.dp)
            ) {
                Icon(Icons.Default.Star, contentDescription = null, tint = AccentGold)
                Spacer(Modifier.width(12.dp))
                Text("確認訂單", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
            }

            AnimatedVisibility(
                visible = orderResult.isNotEmpty(),
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Surface(
                    color = AccentGold.copy(0.1f),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier.padding(top = 24.dp).fillMaxWidth().border(1.dp, AccentGold.copy(0.3f), RoundedCornerShape(20.dp))
                ) {
                    Text(
                        text = orderResult,
                        modifier = Modifier.padding(20.dp),
                        color = PrimaryBrown,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        lineHeight = 28.sp
                    )
                }
            }
            Spacer(modifier = Modifier.height(60.dp))
        }
    }
}


@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
        fontSize = 15.sp,
        fontWeight = FontWeight.Bold,
        color = Color.Gray,
        letterSpacing = 1.sp
    )
}

@Composable
fun DrinkCard(text: String, selected: String, modifier: Modifier, onClick: () -> Unit) {
    val isSelected = text == selected
    Surface(
        onClick = onClick,
        modifier = modifier.height(54.dp),
        shape = RoundedCornerShape(16.dp),
        color = if (isSelected) AccentGold else Color(0xFFF2F2F2),
        tonalElevation = if (isSelected) 8.dp else 0.dp
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = text,
                color = if (isSelected) Color.White else PrimaryBrown,
                fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Medium
            )
        }
    }
}

@Composable
fun OptionChip(text: String, selected: String, modifier: Modifier, onClick: () -> Unit) {
    val isSelected = text == selected
    Surface(
        onClick = onClick,
        modifier = modifier.height(42.dp),
        shape = CircleShape,
        color = if (isSelected) PrimaryBrown else Color.Transparent,
        border = BorderStroke(1.dp, if (isSelected) PrimaryBrown else Color.LightGray.copy(0.6f))
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = text,
                fontSize = 12.sp,
                color = if (isSelected) Color.White else Color.Gray,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
            )
        }
    }
}