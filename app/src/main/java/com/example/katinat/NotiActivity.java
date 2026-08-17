package com.example.katinat;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class NotiActivity extends AppCompatActivity {
    ImageView imgLeft, imgNoti2, imgRight, imgCoin, imgRight1;
    TextView txtTb, txtTbc1, txtNdtbc1, txtTd, txtNdtd;
    CardView cardView, cardView1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate( savedInstanceState );
        EdgeToEdge.enable( this );
        setContentView( R.layout.activity_noti );
        ViewCompat.setOnApplyWindowInsetsListener( findViewById( R.id.main ), (v, insets) -> {
            Insets systemBars = insets.getInsets( WindowInsetsCompat.Type.systemBars() );
            v.setPadding( systemBars.left, systemBars.top, systemBars.right, systemBars.bottom );
            return insets;
        } );
        addControls();
        handleEvents();
        ImageView imgLeft = findViewById(R.id.imgLeft);
        imgLeft.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(NotiActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });

        ImageView imgRight = findViewById(R.id.imgRight);
        imgRight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(NotiActivity.this, TbcActivity.class);
                startActivity(intent);
            }
        });
    }

    private void handleEvents() {
    }

    private void addControls() {

    }
}