package com.example.katinat;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class QMKActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_qmkactivity);

        // Ánh xạ
        EditText edtPhoneReset = findViewById(R.id.edtPhoneReset);
        Button btnSendReset = findViewById(R.id.btnSendReset);

        // Xử lý khi bấm nút "Gửi yêu cầu"
        btnSendReset.setOnClickListener(v -> {
            String phone = edtPhoneReset.getText().toString().trim();
            if (phone.isEmpty()) {
                Toast.makeText(QMKActivity.this, "Vui lòng nhập số điện thoại!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(QMKActivity.this, "Đã gửi yêu cầu đặt lại mật khẩu!", Toast.LENGTH_SHORT).show();
                finish(); // Quay lại màn hình đăng nhập sau khi gửi yêu cầu
            }
        });
    }
}