package com.example.navigationuidemo2

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import com.example.navigationuidemo2.databinding.AddtenantActivityBinding

class AddTenant : AppCompatActivity() {

    private lateinit var binding: AddtenantActivityBinding
    private val viewModel: TenantViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = DataBindingUtil.setContentView(this, R.layout.addtenant_activity)
        binding.lifecycleOwner = this
        binding.viewModel = viewModel

        // Add tenant button
        binding.button.setOnClickListener {
            val name = binding.fullName.text.toString()
            val unit = binding.unitNumber.text.toString()
            val rent = binding.fullRent.text.toString()

            if (name.isNotBlank() && unit.isNotBlank() && rent.isNotBlank()) {
                viewModel.addTenant(name, unit, rent)
                binding.fullName.text.clear()
                binding.unitNumber.text.clear()
                binding.fullRent.text.clear()
            }
        }

        // Back button
        binding.btnBack.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}