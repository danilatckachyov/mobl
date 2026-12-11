package com.example.lab0402.navigation

import android.os.Bundle
import android.widget.Toast
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.lab0402.data.sampleUsers
import com.example.lab0402.screens.UserDetailScreen
import com.example.lab0402.screens.UserEditScreen
import com.example.lab0402.screens.UserListScreen

private const val LIST_ROUTE = "user_list"
private const val DETAIL_ROUTE = "user_detail"
private const val EDIT_ROUTE = "user_edit"
private const val USER_ID = "userId"

/** Настраивает маршруты каталога и хранит изменения профилей для списка и деталей. */
@Composable
fun NavGraph() {
    val controller = rememberNavController()
    val context = LocalContext.current
    var changes by rememberSaveable { mutableStateOf(Bundle()) }
    val users by remember {
        derivedStateOf {
            sampleUsers.map { user ->
                val edited = changes.getBundle(user.id.toString())
                user.copy(
                    name = edited?.getString("name") ?: user.name,
                    city = edited?.getString("city") ?: user.city,
                    email = edited?.getString("email") ?: user.email
                )
            }
        }
    }

    NavHost(
        navController = controller,
        startDestination = LIST_ROUTE,
        enterTransition = { fadeIn(tween(190)) },
        exitTransition = { fadeOut(tween(140)) },
        popEnterTransition = { fadeIn(tween(190)) },
        popExitTransition = { fadeOut(tween(140)) }
    ) {
        composable(LIST_ROUTE) {
            UserListScreen(users) { user ->
                controller.navigate("$DETAIL_ROUTE/${user.id}") { launchSingleTop = true }
                Toast.makeText(context, "Открыт профиль: ${user.name}", Toast.LENGTH_SHORT).show()
            }
        }
        composable(
            route = "$DETAIL_ROUTE/{$USER_ID}",
            arguments = listOf(navArgument(USER_ID) { type = NavType.IntType })
        ) { entry ->
            val userId = entry.arguments?.getInt(USER_ID)
            val user = users.firstOrNull { it.id == userId }
            UserDetailScreen(
                user = user,
                onBack = { controller.popBackStack() },
                onEdit = { controller.navigate("$EDIT_ROUTE/$userId") { launchSingleTop = true } }
            )
        }
        composable(
            route = "$EDIT_ROUTE/{$USER_ID}",
            arguments = listOf(navArgument(USER_ID) { type = NavType.IntType })
        ) { entry ->
            val userId = entry.arguments?.getInt(USER_ID)
            val user = users.firstOrNull { it.id == userId }
            UserEditScreen(
                user = user,
                onBack = { controller.popBackStack() },
                onSave = { updated ->
                    val profile = Bundle().apply {
                        putString("name", updated.name)
                        putString("city", updated.city)
                        putString("email", updated.email)
                    }
                    changes = Bundle(changes).apply { putBundle(updated.id.toString(), profile) }
                    controller.popBackStack()
                }
            )
        }
    }
}
