package com.example.chapter06

import android.app.AlertDialog
import android.app.DatePickerDialog
import android.app.ProgressDialog
import android.app.TimePickerDialog
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import java.util.Calendar

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 綁定按鈕
        val btnToast = findViewById<Button>(R.id.btn_toast)
        val btnAlert = findViewById<Button>(R.id.btn_alert)
        val btnList = findViewById<Button>(R.id.btn_list)
        val btnProgress = findViewById<Button>(R.id.btn_progress)
        val btnDate = findViewById<Button>(R.id.btn_date)
        val btnTime = findViewById<Button>(R.id.btn_time)

        // 1. Toast
        btnToast.setOnClickListener {
            Toast.makeText(this, "這是一個 Toast 訊息", Toast.LENGTH_SHORT).show()
        }

        // 2. Alert Dialog (標準)
        btnAlert.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("提示")
                .setMessage("這是一個標準的 Alert Dialog")
                .setPositiveButton("確定") { dialog, which ->
                    Toast.makeText(this, "按下了確定", Toast.LENGTH_SHORT).show()
                }
                .setNegativeButton("取消") { dialog, which ->
                    Toast.makeText(this, "按下了取消", Toast.LENGTH_SHORT).show()
                }
                .show()
        }

        // 3. List Dialog (列表)
        btnList.setOnClickListener {
            val items = arrayOf("選項 1", "選項 2", "選項 3")
            AlertDialog.Builder(this)
                .setTitle("請選擇一個項目")
                .setItems(items) { dialog, which ->
                    Toast.makeText(this, "您選擇了 ${items[which]}", Toast.LENGTH_SHORT).show()
                }
                .show()
        }

        // 4. Progress Dialog (進度條)
        // 注意：ProgressDialog 在 API 26 已被棄用，但 GitHub 範例中仍有使用
        btnProgress.setOnClickListener {
            val progressDialog = ProgressDialog(this)
            progressDialog.setTitle("請稍候")
            progressDialog.setMessage("正在載入中...")
            progressDialog.setCancelable(true) // 允許使用者點擊旁邊取消
            progressDialog.show()
        }

        // 5. Date Picker Dialog (日期選擇器)
        btnDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            DatePickerDialog(this, { _, y, m, d ->
                val actualMonth = m + 1 // 月份是從 0 開始的，所以 +1
                Toast.makeText(this, "您選擇了 $y/$actualMonth/$d", Toast.LENGTH_SHORT).show()
            }, year, month, day).show()
        }

        // 6. Time Picker Dialog (時間選擇器)
        btnTime.setOnClickListener {
            val calendar = Calendar.getInstance()
            val hour = calendar.get(Calendar.HOUR_OF_DAY)
            val minute = calendar.get(Calendar.MINUTE)

            TimePickerDialog(this, { _, h, m ->
                val minuteStr = if (m < 10) "0$m" else "$m" // 補零
                Toast.makeText(this, "您選擇了 $h:$minuteStr", Toast.LENGTH_SHORT).show()
            }, hour, minute, true).show() // true 表示 24 小時制
        }
    }
}