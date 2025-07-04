package com.example.roomdb.ui.views

import android.os.Bundle
import androidx.activity.viewModels
import com.example.roomdb.databinding.ActivityMainBinding
import com.example.roomdb.ui.viewModels.UserViewModel
import com.example.roomdb.utils.BaseActivity
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : BaseActivity() {
    private lateinit var binding: ActivityMainBinding
    val userViewModel: UserViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.lifecycleOwner = this
        binding.userViewModel = userViewModel
    }
}