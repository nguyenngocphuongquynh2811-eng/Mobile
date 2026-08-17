package com.example.katinat;

import static com.example.katinat.R.id.txtLogin;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import com.example.katinat.LoginActivity;
import com.example.katinat.R;

public class DangkyActivity extends AppCompatActivity {
    TextView txt1,txt2,txtLogin,txt4,txt5,txt6,txt7,txtDangNhap;
    ImageView imgLeft, imgRight;
    EditText edtPhone;
    Button btnDangKy;
    DatabaseHelper databaseHelper;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dangky);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // Ánh xạ TextView "Đăng nhập tại đây"
        TextView tvLogin = findViewById(R.id.txtLogin);

        // Xử lý sự kiện khi bấm "Đăng nhập tại đây"
        tvLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Quay lại màn hình đăng nhập
                Intent intent = new Intent(DangkyActivity.this, LoginActivity.class);
                startActivity(intent);
                finish(); // Đóng màn hình đăng ký để tránh lặp lại khi bấm back
            }
        });

        addControls();
        handleEvents();
        ImageView imgLeft = findViewById(R.id.imgLeft);
        imgLeft.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DangkyActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });

        ImageView imgRight = findViewById(R.id.imgRight);
        imgRight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(DangkyActivity.this, MbsActivity.class);
                startActivity(intent);
            }
        });
        edtPhone = findViewById(R.id.edtPhone);

        btnDangKy = findViewById(R.id.btnDangKy);
        databaseHelper = new DatabaseHelper(this);
        // Xử lý khi nhấn nút Đăng ký
        btnDangKy.setOnClickListener(v -> {
            String phone = edtPhone.getText().toString().trim();
            String role="user";
            if (phone.isEmpty()) {
                Toast.makeText(DangkyActivity.this, "Vui lòng nhập số điện thoại", Toast.LENGTH_SHORT).show();
                return;
            }

            // Kiểm tra xem số điện thoại đã tồn tại hay chưa
            if (databaseHelper.checkUser(phone)) {
                Toast.makeText(DangkyActivity.this, "Số điện thoại đã tồn tại!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Thêm số điện thoại vào database
            boolean isInserted = databaseHelper.insertUser(phone);
            Log.d("DB_INSERT", "Thêm tài khoản: " + phone + ",role: " + role +", Kết quả: " + isInserted); // Debug log

            if (isInserted) {
                Toast.makeText(DangkyActivity.this, "Đăng ký thành công!", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(DangkyActivity.this, GiaoDienDKyActivity.class);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(DangkyActivity.this, "Lỗi khi đăng ký!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void handleEvents() {
    }

    private void addControls() {

    }
}

