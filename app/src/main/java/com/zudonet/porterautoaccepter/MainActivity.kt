package com.zudonet.porterautoaccepter

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Yellow = Color(0xFFFFC21A)
private val Cream = Color(0xFFF8EFE2)
private val Border = Color(0xFFD4D1C5)
private val Ink = Color(0xFF171717)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("porter_filters", MODE_PRIVATE)
        setContent {
            var tab by remember { mutableIntStateOf(0) }
            var enabled by remember { mutableStateOf(prefs.getBoolean("enabled", true)) }
            var running by remember { mutableStateOf(false) }
            var minFare by remember { mutableIntStateOf(prefs.getInt("minFare", 20)) }
            var maxFare by remember { mutableStateOf(prefs.getInt("maxFare", 0).let { if (it == 0) "എതും" else "₹$it" }) }
            var pickup by remember { mutableStateOf(prefs.getString("pickup", "എതും") ?: "എതും") }
            var maxRide by remember { mutableStateOf(prefs.getString("maxRide", "എതും") ?: "എതും") }
            var editTarget by remember { mutableStateOf("") }
            var editValue by remember { mutableStateOf("") }

            fun save() {
                prefs.edit().putBoolean("enabled", enabled).putInt("minFare", minFare)
                    .putInt("maxFare", maxFare.filter { it.isDigit() }.toIntOrNull() ?: 0)
                    .putString("pickup", pickup).putString("maxRide", maxRide).apply()
            }

            MaterialTheme(colorScheme = lightColorScheme(primary = Yellow, onPrimary = Ink, background = Color.White, surface = Color.White)) {
                Scaffold(
                    bottomBar = {
                        NavigationBar(containerColor = Cream) {
                            val labels = listOf("ഹോം", "നിയമങ്ങൾ", "റൈഡ്", "പ്ലാൻ")
                            val icons = listOf("⏻", "☷", "▤", "₹")
                            labels.forEachIndexed { index, label ->
                                NavigationBarItem(
                                    selected = tab == index,
                                    onClick = { tab = index },
                                    icon = { Text(icons[index], fontSize = 24.sp, fontWeight = FontWeight.Bold) },
                                    label = { Text(label, fontSize = 12.sp) },
                                    colors = NavigationBarItemDefaults.colors(selectedIconColor = Ink, selectedTextColor = Ink, indicatorColor = Yellow, unselectedIconColor = Color.DarkGray)
                                )
                            }
                        }
                    }
                ) { padding ->
                    Column(Modifier.padding(padding).fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 18.dp, vertical = 16.dp)) {
                        when (tab) {
                            0 -> {
                                Text("Porter Auto Accepter", fontSize = 27.sp, fontWeight = FontWeight.Bold)
                                Spacer(Modifier.height(18.dp))
                                CardBox {
                                    Text("Porter", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                                    Text(if (running) "മോണിറ്ററിംഗ് ഓൺ" else "മോണിറ്ററിംഗ് ഓഫ്", color = if (running) Color(0xFF168B50) else Color.Gray)
                                }
                                Spacer(Modifier.height(18.dp))
                                Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                        Box(Modifier.size(190.dp).background(Cream, CircleShape).clickable { running = !running }, contentAlignment = Alignment.Center) {
                                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                                Text("⏻", fontSize = 54.sp)
                                                Text(if (running) "ഓൺ" else "ഓഫ്", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                                            }
                                        }
                                        Spacer(Modifier.height(12.dp))
                                        Text("തുടങ്ങാൻ വലിയ ബട്ടൺ അമർത്തുക", color = Color.DarkGray)
                                    }
                                }
                                Spacer(Modifier.height(20.dp))
                                OutlinedButton(onClick = { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }, modifier = Modifier.fillMaxWidth()) {
                                    Text("Accessibility ക്രമീകരണങ്ങൾ തുറക്കുക")
                                }
                                Text("ഇന്ന് പരിശോധിച്ചത്: 0                 ഇന്ന് ഒഴിവാക്കിയത്: 0", modifier = Modifier.fillMaxWidth().padding(top = 18.dp), fontSize = 15.sp)
                                Text("കുറിപ്പ്: ഈ പതിപ്പ് ഓർഡർ വിവരങ്ങൾ പരിശോധിക്കുന്നതിനുള്ള അടിത്തറയാണ്. ഓർഡർ സ്വീകരിക്കുന്നത് ഇപ്പോൾ മാനുവലായിരിക്കും.", color = Color.Gray, fontSize = 12.sp, modifier = Modifier.padding(top = 12.dp))
                            }
                            1 -> {
                                Text("നിയമങ്ങൾ", fontSize = 30.sp, fontWeight = FontWeight.Bold)
                                Spacer(Modifier.height(16.dp))
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    FilterChip(selected = false, onClick = {}, label = { Text("എല്ലാ ആപ്പുകളും") })
                                    FilterChip(selected = true, onClick = {}, label = { Text("Porter") })
                                }
                                Spacer(Modifier.height(12.dp))
                                CardBox {
                                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                                        Text("ഈ ആപ്പിന് വേറെ നിയമങ്ങൾ", fontSize = 18.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                                        Switch(checked = enabled, onCheckedChange = { enabled = it; save() })
                                    }
                                }
                                Spacer(Modifier.height(12.dp))
                                CardBox {
                                    Text("കുറഞ്ഞ നിരക്ക്", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                                    Stepper("₹$minFare", onMinus = { minFare = (minFare - 10).coerceAtLeast(0); save() }, onPlus = { minFare += 10; save() }, onEdit = { editTarget = "min"; editValue = minFare.toString() })
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        listOf(50, 80, 100).forEach { v -> OutlinedButton(onClick = { minFare = v; save() }) { Text("₹$v") } }
                                    }
                                }
                                Spacer(Modifier.height(12.dp))
                                CardBox {
                                    Text("കൂടിയ നിരക്ക്", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                                    Stepper(maxFare, onMinus = { val n = maxFare.filter { it.isDigit() }.toIntOrNull() ?: 0; maxFare = if (n <= 10) "എതും" else "₹${n-10}"; save() }, onPlus = { val n = maxFare.filter { it.isDigit() }.toIntOrNull() ?: 0; maxFare = "₹${n+10}"; save() }, onEdit = { editTarget = "max"; editValue = maxFare.filter { it.isDigit() } })
                                }
                                Spacer(Modifier.height(12.dp))
                                CardBox {
                                    Text("പിക്കപ്പ് ദൂരം പരമാവധി", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                                    ChoiceRow(listOf("1 km", "2 km", "3 km", "5 km"), pickup) { pickup = it; save() }
                                    ChoiceRow(listOf("എതും"), pickup) { pickup = it; save() }
                                }
                                Spacer(Modifier.height(12.dp))
                                CardBox {
                                    Text("ഏറ്റവും നീണ്ട റൈഡ്", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                                    Stepper(maxRide, onMinus = { maxRide = "എതും"; save() }, onPlus = { maxRide = if (maxRide == "എതും") "10 km" else "${(maxRide.filter { it.isDigit() }.toIntOrNull() ?: 0) + 5} km"; save() }, onEdit = { editTarget = "ride"; editValue = maxRide.filter { it.isDigit() } })
                                }
                            }
                            2 -> {
                                Text("റൈഡ്", fontSize = 30.sp, fontWeight = FontWeight.Bold)
                                Spacer(Modifier.height(18.dp))
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    listOf("ഇന്ന്", "ഇന്നലെ", "18/12", "17/12", "16/12").forEachIndexed { i, s ->
                                        FilterChip(selected = i == 0, onClick = {}, label = { Text(s) })
                                    }
                                }
                                Box(Modifier.fillMaxSize().padding(top = 220.dp), contentAlignment = Alignment.TopCenter) {
                                    Text("ഇതുവരെ റൈഡ് ഇല്ല", fontSize = 20.sp, color = Color.Gray)
                                }
                            }
                            else -> {
                                Text("പ്ലാൻ", fontSize = 30.sp, fontWeight = FontWeight.Bold)
                                Spacer(Modifier.height(20.dp))
                                CardBox {
                                    Text("Porter Auto Accepter", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                                    Text("സൗജന്യ പതിപ്പ്", color = Color(0xFF168B50))
                                    Text("ഈ ആപ്പിൽ മൂന്നാം കക്ഷി സബ്സ്ക്രിപ്ഷൻ ആവശ്യമില്ല.")
                                }
                            }
                        }
                    }
                }
            }

            if (editTarget.isNotEmpty()) {
                AlertDialog(
                    onDismissRequest = { editTarget = "" },
                    title = { Text("മൂല്യം മാറ്റുക") },
                    text = { OutlinedTextField(value = editValue, onValueChange = { editValue = it }, label = { Text("സംഖ്യ നൽകുക") }) },
                    confirmButton = {
                        TextButton(onClick = {
                            when (editTarget) {
                                "min" -> minFare = editValue.toIntOrNull()?.coerceAtLeast(0) ?: minFare
                                "max" -> maxFare = editValue.toIntOrNull()?.let { "₹$it" } ?: "എതും"
                                "ride" -> maxRide = editValue.toIntOrNull()?.let { "$it km" } ?: "എതും"
                            }
                            save(); editTarget = ""
                        }) { Text("സേവ്") }
                    },
                    dismissButton = { TextButton(onClick = { editTarget = "" }) { Text("റദ്ദാക്കുക") } }
                )
            }
        }
    }
}

@Composable
private fun CardBox(content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = androidx.compose.foundation.BorderStroke(2.dp, Border),
    ) {
        Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp), content = content)
    }
}

@Composable
private fun Stepper(value: String, onMinus: () -> Unit, onPlus: () -> Unit, onEdit: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
        RoundAction("−", onMinus)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(value, fontSize = 29.sp, fontWeight = FontWeight.Bold)
            Text("  ✎", color = Color.Gray, modifier = Modifier.clickable { onEdit() })
        }
        RoundAction("+", onPlus)
    }
}

@Composable
private fun RoundAction(label: String, onClick: () -> Unit) {
    Box(Modifier.size(58.dp).background(Ink, CircleShape).clickable { onClick() }, contentAlignment = Alignment.Center) {
        Text(label, color = Color.White, fontSize = 30.sp)
    }
}

@Composable
private fun ChoiceRow(options: List<String>, selected: String, onSelect: (String) -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
        options.forEach { option ->
            val active = option == selected
            Surface(
                modifier = Modifier.weight(1f).clickable { onSelect(option) },
                shape = RoundedCornerShape(10.dp),
                color = if (active) Yellow else Color.White,
                border = androidx.compose.foundation.BorderStroke(1.dp, Border)
            ) {
                Box(Modifier.padding(vertical = 12.dp, horizontal = 4.dp), contentAlignment = Alignment.Center) {
                    Text(option, fontWeight = if (active) FontWeight.Bold else FontWeight.Normal, fontSize = 13.sp)
                }
            }
        }
    }
}
