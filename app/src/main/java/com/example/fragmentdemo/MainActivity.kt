package com.example.fragmentdemo

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.FragmentManager

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        var btnGoToMarkDetailsFragment = findViewById<Button>(R.id.btnGoToMarkDetailsFragment)
        var btnGoToBasicDetailsFragment = findViewById<Button>(R.id.btnGoToBasicDetailsFragment)

        val basicDetailsFragmentManager: FragmentManager = supportFragmentManager
        val markDetailsFragmentManager: FragmentManager = supportFragmentManager

        val basicDetailsFragment = BasicDetailsFragment()
        val markDetailsFragment = MarkDetailsFragment()

        btnGoToBasicDetailsFragment.setOnClickListener {
            basicDetailsFragmentManager.beginTransaction().apply {
                replace(R.id.main, basicDetailsFragment)
                commit()
            }
        }

        btnGoToMarkDetailsFragment.setOnClickListener {
            markDetailsFragmentManager.beginTransaction().apply {
                replace(R.id.main, markDetailsFragment)
                commit()
            }
        }
    }
}