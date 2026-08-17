package com.example.katinat;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class GiaoDienDKyActivity extends AppCompatActivity {
    private static final String DATABASE_NAME = "UserDB.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_NAME = "users";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_giao_dien_dky);

        // Ánh xạ View
        ImageView imgleft = findViewById(R.id.imgleft);
        EditText edtFullName = findViewById(R.id.edtFullName);

        EditText edtPassword = findViewById(R.id.edtPassword);
        EditText edtConfirmPassword = findViewById(R.id.edtConfirmPassword);
        CheckBox chkAgree = findViewById(R.id.chkAgree);
        Button btnRegister = findViewById(R.id.btnRegister);
        // Ánh xạ View
        DatabaseHelper databaseHelper = new DatabaseHelper(this);


        // Xử lý nút đăng ký
        btnRegister.setOnClickListener(v -> {
            String fullName = ((EditText) findViewById(R.id.edtFullName)).getText().toString().trim();
            String password = ((EditText) findViewById(R.id.edtPassword)).getText().toString().trim();
            String confirmPassword = ((EditText) findViewById(R.id.edtConfirmPassword)).getText().toString().trim();

            // Kiểm tra dữ liệu
            if (fullName.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(GiaoDienDKyActivity.this, "Vui lòng nhập đầy đủ thông tin!", Toast.LENGTH_SHORT).show();
            } else if (!password.equals(confirmPassword)) {
                Toast.makeText(GiaoDienDKyActivity.this, "Mật khẩu không trùng khớp!", Toast.LENGTH_SHORT).show();
            } else if (!chkAgree.isChecked()) {
                Toast.makeText(GiaoDienDKyActivity.this, "Bạn cần đồng ý với điều khoản!", Toast.LENGTH_SHORT).show();
            } else {
                // Lưu thông tin vào database
                boolean isInserted = databaseHelper.insertUser(fullName,password);
                if (isInserted) {
                    Toast.makeText(GiaoDienDKyActivity.this, "Đăng ký thành công!", Toast.LENGTH_SHORT).show();
                    finish(); // Quay về màn hình đăng nhập
                } else {
                    Toast.makeText(GiaoDienDKyActivity.this, "Lỗi khi đăng ký!", Toast.LENGTH_SHORT).show();
                }
            }
        });
        // Nút quay lại
        imgleft.setOnClickListener(v -> finish());

        // Xử lý nút đăng ký
        btnRegister.setOnClickListener(v -> {
            String fullName = edtFullName.getText().toString().trim();

            String password = edtPassword.getText().toString().trim();
            String confirmPassword = edtConfirmPassword.getText().toString().trim();

            // Kiểm tra dữ liệu
            if (fullName.isEmpty()  || password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(GiaoDienDKyActivity.this, "Vui lòng nhập đầy đủ thông tin!", Toast.LENGTH_SHORT).show();
            } else if (!password.equals(confirmPassword)) {
                Toast.makeText(GiaoDienDKyActivity.this, "Mật khẩu không trùng khớp!", Toast.LENGTH_SHORT).show();
            } else if (!chkAgree.isChecked()) {
                Toast.makeText(GiaoDienDKyActivity.this, "Bạn cần đồng ý với điều khoản!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(GiaoDienDKyActivity.this, "Đăng ký thành công!", Toast.LENGTH_SHORT).show();
                finish(); // Quay lại màn hình đăng nhập sau khi đăng ký thành công
            }
        });
    }
}