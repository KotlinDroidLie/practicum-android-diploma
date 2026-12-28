package ru.practicum.android.diploma.main.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.google.android.material.bottomnavigation.BottomNavigationView
import ru.practicum.android.diploma.R

class RootActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_root)
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
        val navHost = supportFragmentManager.findFragmentById(R.id.mainFragmentContainer) as NavHostFragment
        bottomNav.setupWithNavController(navHost.navController)
    }
}
