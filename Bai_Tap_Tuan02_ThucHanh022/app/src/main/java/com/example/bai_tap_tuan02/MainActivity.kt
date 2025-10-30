package com.example.bai_tap_tuan02

import android.graphics.Color
import android.os.Bundle
import android.view.ViewGroup
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.setMargins
import com.example.bai_tap_tuan02.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Khởi tạo View Binding và đặt giao diện
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Thiết lập sự kiện click cho nút "Tạo"
        binding.buttonCreate.setOnClickListener {
            processInput()
        }
    }

    /**
     * Xử lý đầu vào từ EditText.
     */
    private fun processInput() {
        // Lấy dữ liệu và loại bỏ khoảng trắng thừa
        val input = binding.editTextQuantity.text.toString().trim()

        // Xóa danh sách cũ và ẩn thông báo lỗi
        binding.linearLayoutList.removeAllViews()
        binding.textViewError.visibility = ViewGroup.GONE

        // 1. Kiểm tra tính hợp lệ của dữ liệu
        // toIntOrNull() sẽ trả về null nếu chuỗi không phải là số hợp lệ
        val quantity = input.toIntOrNull()

        if (quantity == null || quantity <= 0) {
            // Dữ liệu không hợp lệ (không phải số hoặc số <= 0)
            showError()
        } else {
            // Dữ liệu hợp lệ
            generateList(quantity)
        }
    }

    /**
     * Hiển thị thông báo lỗi.
     */
    private fun showError() {
        binding.textViewError.visibility = ViewGroup.VISIBLE
    }

    /**
     * Tạo và hiển thị danh sách các nút.
     */
    private fun generateList(count: Int) {
        // Đảm bảo thông báo lỗi được ẩn
        binding.textViewError.visibility = ViewGroup.GONE

        // Lặp để tạo các nút từ 1 đến 'count'
        for (i in 1..count) {
            val button = Button(this).apply {
                text = i.toString()

                setBackgroundColor(Color.parseColor("#E74C3C")) // Màu đỏ
                setTextColor(Color.WHITE)

                // Thiết lập LayoutParams (Độ rộng, chiều cao và margin)
                layoutParams = ViewGroup.MarginLayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, // Chiều rộng tối đa
                    ViewGroup.LayoutParams.WRAP_CONTENT
                ).apply {
                    setMargins(0, 0, 0, 16) // Margin dưới 16dp cho mỗi nút
                }

                // (Tùy chọn) Thêm xử lý sự kiện khi nhấn nút
                setOnClickListener {
                    // Toast.makeText(context, "Đã nhấn nút $i", Toast.LENGTH_SHORT).show()
                }
            }
            // Thêm nút vào LinearLayout
            binding.linearLayoutList.addView(button)
        }
    }
}