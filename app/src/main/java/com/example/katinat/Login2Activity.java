package com.example.katinat;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Login2Activity extends AppCompatActivity {
    CardView cardChinhSua,carddsyt,carduudai,cardquyenhang,cardlsh;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login2);

        addControls();
    }

    private void addControls() {
        CardView cardChinhSua = findViewById(R.id.cardChinhSua);
        cardChinhSua.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Login2Activity.this, EditProfileActivity.class);
                startActivity(intent);
            }
        });
        CardView carddsyt = findViewById(R.id.carddsyt);
        carddsyt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Login2Activity.this, FavoriteActivity.class);
                startActivity(intent);
            }
        });
        CardView carduudai = findViewById(R.id.carduudai);
        carduudai.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Login2Activity.this, UuDaiActivity.class);
                startActivity(intent);
            }
        });
        CardView cardlsdh = findViewById(R.id.cardlsdh);
        cardlsdh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Login2Activity.this, LSDHActivity.class);
                startActivity(intent);
            }
        });
        CardView cardquyenhang = findViewById(R.id.cardquyenhang);
        cardquyenhang.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Login2Activity.this, MbsActivity.class);
                startActivity(intent);
            }
        });
        CardView carddanhgia = findViewById(R.id.carddanhgia);
        carddanhgia.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Login2Activity.this, DanhGiaActivity.class);
                startActivity(intent);
            }
        });

        TextView txtDx = findViewById(R.id.txtDx);
        txtDx.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Login2Activity.this, MainActivity.class);
                startActivity(intent);
            }
        });

    }

}
