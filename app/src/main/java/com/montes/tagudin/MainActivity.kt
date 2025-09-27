@file:[OptIn(ExperimentalMaterial3WindowSizeClassApi::class) Suppress("OPT_IN_IS_NOT_ENABLED")]
package com.montes.tagudin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import com.montes.tagudin.ui.theme.TagudinTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setTheme(R.style.Theme_MyCityApp)
        setContent {
            TagudinTheme {
                val windowSizeClass = calculateWindowSizeClass(this)
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MyCityApp(windowSizeClass)
                }
            }
        }
    }
}

enum class MyCityScreen(val title: String) {
    Home("My City"),
    Categories("Categories"),
    Places("Places"),
    Eatery("Eatery")
}

data class NavigationItem(
    val route: String,
    val title: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyCityApp(windowSizeClass: WindowSizeClass) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val isPortrait = windowSizeClass.widthSizeClass == WindowWidthSizeClass.Compact
    val useNavigationRail = !isPortrait

    var isFullScreen by remember { mutableStateOf(false) }

    val items = listOf(
        NavigationItem(
            route = MyCityScreen.Home.name,
            title = "Home",
            selectedIcon = Icons.Filled.Home,
            unselectedIcon = Icons.Outlined.Home
        ),
        NavigationItem(
            route = MyCityScreen.Categories.name,
            title = "Categories",
            selectedIcon = Icons.Filled.LocationOn,
            unselectedIcon = Icons.Outlined.LocationOn
        )
    )

    val showNavBar = !isFullScreen
    val showBackArrow = isFullScreen || currentDestination?.route != MyCityScreen.Home.name
    val showTopBar = !isFullScreen

    val currentScreenTitle = when (currentDestination?.route) {
        MyCityScreen.Home.name -> MyCityScreen.Home.title
        MyCityScreen.Categories.name -> MyCityScreen.Categories.title
        MyCityScreen.Places.name -> MyCityScreen.Places.title
        MyCityScreen.Eatery.name -> MyCityScreen.Eatery.title
        else -> "My City"
    }

    Scaffold(
        topBar = {
            if (showTopBar) {
                CenterAlignedTopAppBar(
                    title = { Text(currentScreenTitle) },
                    navigationIcon = {
                        if (showBackArrow) {
                            IconButton(onClick = {
                                navController.navigate(MyCityScreen.Home.name) {
                                    popUpTo(navController.graph.findStartDestination().id)
                                    launchSingleTop = true
                                }
                                isFullScreen = false
                            }) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = "Back"
                                )
                            }
                        }
                    }
                )
            }
        },
        bottomBar = {
            if (!useNavigationRail && showNavBar) {
                BottomNavigationBar(items, currentDestination, navController)
            }
        }
    ) { innerPadding ->
        Row(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            if (useNavigationRail && showNavBar) {
                NavigationRailBar(items, currentDestination, navController)
            }

            NavHost(
                navController = navController,
                startDestination = MyCityScreen.Home.name,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            ) {
                composable(MyCityScreen.Home.name) {
                    isFullScreen = false
                    HomeScreen { category ->
                        when (category) {
                            "places" -> navController.navigate(MyCityScreen.Places.name)
                            "eatery" -> navController.navigate(MyCityScreen.Eatery.name)
                        }
                    }
                }

                composable(MyCityScreen.Categories.name) {
                    isFullScreen = false
                    CategoriesScreen { category ->
                        when (category) {
                            "places" -> navController.navigate(MyCityScreen.Places.name)
                            "eatery" -> navController.navigate(MyCityScreen.Eatery.name)
                        }
                    }
                }

                composable(MyCityScreen.Places.name) {
                    PlaceScreen { isDetail ->
                        isFullScreen = isDetail
                    }
                }

                composable(MyCityScreen.Eatery.name) {
                    EateryScreen { eatery ->
                        isFullScreen = true
                        val index = sampleEateries.indexOf(eatery)
                        navController.navigate("eatery_detail/$index")
                    }
                }

                composable(
                    route = "eatery_detail/{index}",
                    arguments = listOf(navArgument("index") { type = NavType.IntType })
                ) { backStackEntry ->
                    val index = backStackEntry.arguments?.getInt("index") ?: 0
                    val eatery = sampleEateries[index]

                    
                    EateryDetailScreen(eatery = eatery) {
                        navController.popBackStack()
                        isFullScreen = false
                    }
                }
            }
        }
    }
}

@Composable
fun BottomNavigationBar(
    items: List<NavigationItem>,
    currentDestination: NavDestination?,
    navController: NavHostController
) {
    NavigationBar {
        items.forEach { item ->
            val selected = currentDestination?.hierarchy?.any { it.route == item.route } == true
            NavigationBarItem(
                icon = {
                    Icon(
                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                        contentDescription = item.title
                    )
                },
                label = { Text(item.title) },
                selected = selected,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                        launchSingleTop = true
                        restoreState = false
                    }
                }
            )
        }
    }
}

@Composable
fun NavigationRailBar(
    items: List<NavigationItem>,
    currentDestination: NavDestination?,
    navController: NavHostController
) {
    NavigationRail {
        items.forEach { item ->
            val selected = currentDestination?.hierarchy?.any { it.route == item.route } == true
            NavigationRailItem(
                icon = {
                    Icon(
                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                        contentDescription = item.title
                    )
                },
                label = { Text(item.title) },
                selected = selected,
                onClick = {
                    navController.navigate(item.route) {
                        popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                        launchSingleTop = true
                        restoreState = false
                    }
                }
            )
        }
    }
}

@Composable
fun CategoriesScreen(onCategoryClick: (String) -> Unit) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            CategoryCard(
                title = "Places",
                subtitle = "Discover beautiful locations",
                imageRes = R.drawable.beach,
                cardColor = Color(0xFF3E3844),
                onClick = { onCategoryClick("places") }
            )
        }
        item {
            CategoryCard(
                title = "Foods",
                subtitle = "Taste local cuisine",
                imageRes = R.drawable.ic_food,
                cardColor = Color(0xFF3E3844),
                onClick = { onCategoryClick("eatery") }
            )
        }
    }
}
