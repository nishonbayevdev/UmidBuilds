package com.example.umidbuilds

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MainShell(phone: String, onOpenListing: (Int) -> Unit, onLogout: () -> Unit) {
    var tab by rememberSaveable { mutableStateOf(0) }
    BackHandler(enabled = tab != 0) { tab = 0 }

    val tabs = listOf(
        "Bosh sahifa" to Icons.Filled.Home,
        "Qidiruv" to Icons.Filled.Search,
        "Xabarlar" to Icons.Filled.Email,
        "Profil" to Icons.Filled.Person
    )

    Scaffold(
        containerColor = Color.White,
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                tabs.forEachIndexed { i, (label, icon) ->
                    NavigationBarItem(
                        selected = tab == i,
                        onClick = { tab = i },
                        icon = { Icon(icon, contentDescription = label) },
                        label = { Text(label, fontSize = 11.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Blue,
                            selectedTextColor = Blue,
                            indicatorColor = SoftBlue
                        )
                    )
                }
            }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding).fillMaxSize()) {
            when (tab) {
                0 -> HomeTab(onOpenListing = onOpenListing, onProfile = { tab = 3 })
                1 -> SearchTab(onOpenListing = onOpenListing)
                2 -> MessagesTab()
                else -> SettingsScreen(phone = phone, onLogout = onLogout)
            }
        }
    }
}

fun filterListings(query: String, type: PropertyType?): List<Listing> =
    sampleListings.filter { l ->
        (type == null || l.type == type) &&
            (query.isBlank() ||
                l.title.contains(query, ignoreCase = true) ||
                l.location.contains(query, ignoreCase = true))
    }

@Composable
fun SearchField(value: String, onChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        shape = RoundedCornerShape(14.dp),
        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
        placeholder = { Text("Qidirish") }
    )
}

@Composable
fun HomeTab(onOpenListing: (Int) -> Unit, onProfile: () -> Unit) {
    var query by rememberSaveable { mutableStateOf("") }
    var typeName by rememberSaveable { mutableStateOf("") }
    val type = PropertyType.values().firstOrNull { it.name == typeName }
    val list = filterListings(query, type)

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 16.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    "Eng yaxshi uyni\ntoping",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 26.sp
                )
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(CircleShape)
                        .background(SoftBlue)
                        .clickable(onClick = onProfile),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.Person, contentDescription = "Profil", tint = Blue)
                }
            }
            Spacer(Modifier.height(14.dp))
            SearchField(query) { query = it }
            Spacer(Modifier.height(14.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                PropertyType.values().forEach { t ->
                    val selected = type == t
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .background(if (selected) Blue else Color.White)
                            .clickable { typeName = if (selected) "" else t.name }
                            .padding(horizontal = 14.dp, vertical = 7.dp)
                    ) {
                        Text(
                            t.label,
                            fontSize = 13.sp,
                            color = if (selected) Color.White else Color.Black
                        )
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Mashhur", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(
                    "Hammasi",
                    color = Blue,
                    fontSize = 12.sp,
                    modifier = Modifier.clickable {
                        query = ""
                        typeName = ""
                    }
                )
            }
            Spacer(Modifier.height(10.dp))
        }
        if (list.isEmpty()) {
            item { Text("Hech narsa topilmadi", color = TextGray) }
        }
        items(list, key = { it.id }) { l ->
            ListingCard(l) { onOpenListing(l.id) }
            Spacer(Modifier.height(18.dp))
        }
    }
}

@Composable
fun SearchTab(onOpenListing: (Int) -> Unit) {
    var query by rememberSaveable { mutableStateOf("") }
    val list = filterListings(query, null)
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 16.dp)
    ) {
        item {
            Text("Qidiruv", fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(12.dp))
            SearchField(query) { query = it }
            Spacer(Modifier.height(16.dp))
        }
        if (list.isEmpty()) {
            item { Text("Hech narsa topilmadi", color = TextGray) }
        }
        items(list, key = { it.id }) { l ->
            ListingCard(l) { onOpenListing(l.id) }
            Spacer(Modifier.height(18.dp))
        }
    }
}

@Composable
fun MessagesTab() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(Icons.Filled.Email, contentDescription = null, tint = TextGray, modifier = Modifier.size(40.dp))
        Spacer(Modifier.height(8.dp))
        Text("Xabarlar hozircha yo’q", color = TextGray)
    }
}

@Composable
fun ListingCard(listing: Listing, onClick: () -> Unit) {
    Column(modifier = Modifier.fillMaxWidth().clickable(onClick = onClick)) {
        HouseImage(
            style = listing.style,
            modifier = Modifier
                .fillMaxWidth()
                .height(170.dp)
                .clip(RoundedCornerShape(18.dp))
        )
        Spacer(Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(listing.price, color = Blue, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Stars(listing.rating)
        }
        Text(listing.title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Filled.LocationOn, contentDescription = null, tint = TextGray, modifier = Modifier.size(14.dp))
            Text(listing.location, color = TextGray, fontSize = 12.sp)
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Filled.Call, contentDescription = null, tint = Blue, modifier = Modifier.size(14.dp))
            Text(" " + listing.phone, color = Blue, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}
