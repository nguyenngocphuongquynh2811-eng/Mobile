package com.example.katinat;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Dk_q1Activity extends AppCompatActivity {
    private static final String SHOP_ID = "katinat_quan1";
    private static final String SHOP_NAME = "KATINAT Đồng Khởi - Quận1";
    ImageView imgLeft;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dk_q1);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ImageView imgLeft = findViewById(R.id.imgLeft);
        imgLeft.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Dk_q1Activity.this, ShopActivity.class);
                startActivity(intent);
            }
        });

        View rootView = findViewById(R.id.main);
        TextView tvdsquanyeuthich = findViewById(R.id.tvdsquanyeuthich);
        ImageView imgheart = findViewById(R.id.imgheart);

        ClickHelper.setupFavoriteView(
                this,
                rootView,
                tvdsquanyeuthich,
                imgheart,
                SHOP_ID,
                SHOP_NAME
        );
    }
}