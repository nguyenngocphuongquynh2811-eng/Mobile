package com.example.katinat;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Button;
import android.widget.ImageView;

public class HistoryPointsActivity extends AppCompatActivity {

    private ImageView btnBack, btnFilter;
    private Button btnBuyNow;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history_points);

        // Ánh xạ view
        btnBuyNow = findViewById(R.id.btnBuyNow);

        // Ánh xạ nút quay lại
        ImageView imgleft = findViewById(R.id.imgleft);
        // Sự kiện click để quay về màn hình đăng nhập
        imgleft.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HistoryPointsActivity.this, Login2Activity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP); // Xóa các Activity trước đó
                startActivity(intent);
                finish(); // Đóng trang hiện tại
            }
        });

        // Xử lý nút "MUA NGAY"
      //*  btnBuyNow.setOnClickListener(v -> {
        //*    Intent intent = new Intent(HistoryPointsActivity.this,(Danh sách mua hàng Activity).class);
           //* startActivity(intent);
       //* });
    }
}