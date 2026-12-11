package com.example.lab0402

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.lifecycle.LifecycleEventObserver
import com.example.lab0402.navigation.NavGraph

/** Открывает каталог пользователей и пишет события жизненного цикла в Logcat. */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        lifecycle.addObserver(LifecycleEventObserver { _, event ->
            Log.d("Lab0402Lifecycle", event.name)
        })
        setContent { MaterialTheme { NavGraph() } }
    }
}
