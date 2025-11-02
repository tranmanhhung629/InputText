package com.example.inputtext

import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.*

class MainActivity : AppCompatActivity() {

    private lateinit var etFirstName: EditText
    private lateinit var etLastName: EditText
    private lateinit var rgGender: RadioGroup
    private lateinit var etBirthday: EditText
    private lateinit var btnSelectDate: Button
    private lateinit var calendarView: CalendarView
    private lateinit var calendarContainer: LinearLayout
    private lateinit var etAddress: EditText
    private lateinit var etEmail: EditText
    private lateinit var cbAgree: CheckBox
    private lateinit var btnRegister: Button

    private var isCalendarVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        initViews()
        setupListeners()
    }

    /** Ánh xạ các view trong layout */
    private fun initViews() {
        etFirstName = findViewById(R.id.etFirstName)
        etLastName = findViewById(R.id.etLastName)
        rgGender = findViewById(R.id.rgGender)
        etBirthday = findViewById(R.id.etBirthday)
        btnSelectDate = findViewById(R.id.btnSelectDate)
        calendarView = findViewById(R.id.calendarView)
        calendarContainer = findViewById(R.id.calendarContainer)
        etAddress = findViewById(R.id.etAddress)
        etEmail = findViewById(R.id.etEmail)
        cbAgree = findViewById(R.id.cbAgree)
        btnRegister = findViewById(R.id.btnRegister)
    }

    /** Thiết lập các hành vi */
    private fun setupListeners() {
        // Hiện / ẩn lịch khi bấm nút
        btnSelectDate.setOnClickListener {
            isCalendarVisible = !isCalendarVisible
            calendarContainer.visibility = if (isCalendarVisible) View.VISIBLE else View.GONE
        }

        // Cập nhật ngày sinh khi chọn
        calendarView.setOnDateChangeListener { _, year, month, day ->
            etBirthday.setText("$day/${month + 1}/$year")
            calendarContainer.visibility = View.GONE
            isCalendarVisible = false
        }

        // Đăng ký
        btnRegister.setOnClickListener { validateForm() }
    }

    /** Kiểm tra dữ liệu nhập và hiển thị thông báo */
    private fun validateForm() {
        var isValid = true
        val fields = listOf(etFirstName, etLastName, etBirthday, etAddress, etEmail)

        // Reset màu
        fields.forEach { it.setBackgroundColor(Color.parseColor("#EEEEEE")) }

        // Kiểm tra rỗng
        fields.filter { it.text.isBlank() }.forEach {
            it.setBackgroundColor(Color.parseColor("#FFCDD2"))
            isValid = false
        }

        // Giới tính
        if (rgGender.checkedRadioButtonId == -1) {
            showToast("Vui lòng chọn giới tính")
            isValid = false
        }

        // Đồng ý điều khoản
        if (!cbAgree.isChecked) {
            showToast("Vui lòng đồng ý với điều khoản sử dụng")
            isValid = false
        }

        if (isValid) showToast("Đăng ký thành công!") else showToast("Vui lòng điền đầy đủ thông tin")
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
