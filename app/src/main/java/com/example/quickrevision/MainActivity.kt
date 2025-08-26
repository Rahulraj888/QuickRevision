package com.example.quickrevision

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.CompositionLocalProvider
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.quickrevision.nav.NavRoutes
import com.example.quickrevision.ui.screens.CategoryListScreen
import com.example.quickrevision.ui.screens.SubcategoryListScreen
import com.example.quickrevision.ui.screens.LinksListScreen
import com.example.quickrevision.ui.theme.QuickRevisionTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val app = application as QuickRevisionApp
        setContent {
            QuickRevisionTheme {
                val nav = rememberNavController()
                CompositionLocalProvider(LocalRepos provides Triple(app.categories, app.subs, app.links)) {
                    NavHost(navController = nav, startDestination = NavRoutes.Categories) {
                        composable(NavRoutes.Categories) {
                            CategoryListScreen(onOpenSubcategory = { id, name ->
                                nav.navigate("subcategories/$id/${name}")
                            })
                        }
                        composable(NavRoutes.Subcategories) { backStackEntry ->
                            val catId = backStackEntry.arguments?.getString("categoryId")!!.toLong()
                            val catName = backStackEntry.arguments?.getString("categoryName")!!
                            SubcategoryListScreen(catId, catName, onOpenLinks = { id, name ->
                                nav.navigate("links/$id/${name}")
                            })
                        }
                        composable(NavRoutes.Links) { backStackEntry ->
                            val subId = backStackEntry.arguments?.getString("subcategoryId")!!.toLong()
                            val subName = backStackEntry.arguments?.getString("subcategoryName")!!
                            LinksListScreen(subId, subName)
                        }
                    }
                }
            }
        }
    }
}