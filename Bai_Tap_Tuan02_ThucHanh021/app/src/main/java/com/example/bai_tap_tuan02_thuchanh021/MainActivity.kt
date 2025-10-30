package com.example.bai_tap_tuan02_thuchanh021 // Thay bằng package chính xác

import android.graphics.Color
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.bai_tap_tuan02_thuchanh021.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buttonCheckEmail.setOnClickListener {
            validateEmail()
        }
    }

    private fun validateEmail() {
        val email = binding.editTextEmail.text.toString().trim()

        // Luôn đặt trạng thái hiển thị trước khi bắt đầu kiểm tra
        binding.textViewStatus.visibility = View.VISIBLE

        // 1. Kiểm tra Null/Rỗng
        if (email.isEmpty()) {
            binding.textViewStatus.text = "Email không hợp lệ"
            binding.textViewStatus.setTextColor(Color.RED)
            return
        }

        // 2. Kiểm tra định dạng (@)
        if (!email.contains("@")) {
            binding.textViewStatus.text = "Email không đúng định dạng"
            binding.textViewStatus.setTextColor(Color.RED)
            return
        }

        // 3. Email hợp lệ
        binding.textViewStatus.text = "Bạn đã nhập email hợp lệ"

        // Đặt màu xanh lá cây cho thông báo thành công
        binding.textViewStatus.setTextColor(Color.parseColor("#28A745"))
    }
}