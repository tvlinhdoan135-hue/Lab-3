package com.example.lab3_layoutbasiccontrols

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Ánh xạ View
        val edtA = findViewById<EditText>(R.id.edtA)
        val edtB = findViewById<EditText>(R.id.edtB)
        val btnPlus = findViewById<Button>(R.id.btnPlus)
        val btnMinus = findViewById<Button>(R.id.btnMinus)
        val btnMultiply = findViewById<Button>(R.id.btnMultiply)
        val btnDivide = findViewById<Button>(R.id.btnDivide)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        // Hàm xử lý chung
        fun calculate(operator: Char) {
            val sA = edtA.text.toString()
            val sB = edtB.text.toString()

            if (sA.isEmpty() || sB.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đủ 2 số", Toast.LENGTH_SHORT).show()
                return
            }

            val a = sA.toDouble()
            val b = sB.toDouble()
            var res = 0.0

            when (operator) {
                '+' -> res = a + b
                '-' -> res = a - b
                '*' -> res = a * b
                '/' -> {
                    if (b == 0.0) {
                        tvResult.text = "Lỗi: Không thể chia cho 0"
                        return
                    }
                    res = a / b
                }
            }
            tvResult.text = "Kết quả: $res"
        }

        // Gán sự kiện Click cho các nút
        btnPlus.setOnClickListener { calculate('+') }
        btnMinus.setOnClickListener { calculate('-') }
        btnMultiply.setOnClickListener { calculate('*') }
        btnDivide.setOnClickListener { calculate('/') }
    }
}
