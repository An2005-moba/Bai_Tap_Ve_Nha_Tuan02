package com.example.bai_tap_tuan02_thuchanh01

import android.os.Bundle
import android.view.View // Cần import View để dùng View.VISIBLE
import androidx.appcompat.app.AppCompatActivity
import com.example.bai_tap_tuan02_thuchanh01.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buttonCheck.setOnClickListener {
            checkAgeAndDisplay()
        }
    }

    private fun checkAgeAndDisplay() {
        val name = binding.editTextName.text.toString().trim()
        val ageInput = binding.editTextAge.text.toString().trim()

        // *** DÒNG QUAN TRỌNG: Đảm bảo TextView luôn hiển thị trước khi đặt text mới ***
        binding.textViewResult.visibility = View.VISIBLE
        // *************************************************************************

        // Kiểm tra Tên có rỗng không
        if (name.isEmpty()) {
            binding.textViewResult.text = "Vui lòng nhập Họ và tên."
            return
        }

        // Kiểm tra Tuổi có phải là số hợp lệ không
        val age = ageInput.toIntOrNull()
        if (age == null || age < 0) {
            binding.textViewResult.text = "Tuổi không hợp lệ. Vui lòng nhập số dương."
            return
        }

        // Phân loại tuổi
        val category = when (age) {
            in 7..65 -> "Người lớn (6-65)"
            in 2..6 -> "Trẻ em (2-6)"
            in 0..1 -> "Em bé (<=2)"
            else -> "Người già (>65)"
        }

        // Hiển thị kết quả thành công
        binding.textViewResult.text = "Xin chào, $name!\nPhân loại: $category"
    }
}