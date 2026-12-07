package com.example.bottonnavigationdemo.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.bottonnavigationdemo.model.NavItem
import com.example.bottonnavigationdemo.ui.screens.HomePage
import com.example.bottonnavigationdemo.ui.screens.NotificationPage
import com.example.bottonnavigationdemo.ui.screens.SettingsPage

@Composable
fun MainScreen() {
    val navItemList = listOf(
        NavItem(label = "Home", icon = Icons.Default.Home, badgeCount = 0),
        NavItem(label = "Notification", icon = Icons.Default.Notifications, badgeCount = 5),
        NavItem(label = "Settings", icon = Icons.Default.Settings, badgeCount = 0)
    )

    var selectedIndex by remember { mutableIntStateOf(0) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {
                navItemList.forEachIndexed { index, navItem ->
                    NavigationBarItem(
                        selected = selectedIndex == index,
                        onClick = { selectedIndex = index },
                        icon = {
                            BadgedBox(
                                badge = {
                                    if (navItem.badgeCount > 0) {
                                        Badge {
                                            Text(text = navItem.badgeCount.toString())
                                        }
                                    }
                                }
                            ) {
                                Icon(
                                    imageVector = navItem.icon,
                                    contentDescription = navItem.label
                                )
                            }
                        },
                        label = {
                            Text(text = navItem.label)
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        ContentScreen(
            modifier = Modifier.padding(innerPadding),
            selectedIndex = selectedIndex
        )
    }
}

@Composable
fun ContentScreen(
    modifier: Modifier = Modifier,
    selectedIndex: Int
) {
    when (selectedIndex) {
        0 -> HomePage(modifier = modifier)
        1 -> NotificationPage(modifier = modifier)
        2 -> SettingsPage(modifier = modifier)
    }
}