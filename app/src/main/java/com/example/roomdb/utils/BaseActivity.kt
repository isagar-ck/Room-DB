package com.example.roomdb.utils

import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

abstract class BaseActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
    }

    override fun setContentView(view: View?, params: ViewGroup.LayoutParams?) {
        super.setContentView(view, params)
        view?.let { setUpWindowInsets(view) }
    }

    override fun setContentView(layoutResID: Int) {
        super.setContentView(layoutResID)
        val view = layoutInflater.inflate(layoutResID, null)
        view?.let { setUpWindowInsets(view) }
    }

    override fun setContentView(view: View?) {
        super.setContentView(view)
        view?.let { setUpWindowInsets(view) }
    }

    private fun setUpWindowInsets(view: View) {
        ViewCompat.setOnApplyWindowInsetsListener(view) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}