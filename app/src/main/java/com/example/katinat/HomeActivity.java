package com.example.katinat;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.annotation.Nullable;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.io.IOException;

public class HomeActivity extends AppCompatActivity {

    private static final int PICK_IMAGE_REQUEST = 1;

    private SharedPreferences sharedPreferences;
    TextView txtBanner, txtHello, txtName, txtGio, txtBsl, txtHbsr, txtG5,
            txtXemBsl, txtTrs3l, txtG, txtBgdn, txtG1, txtChomchom, txtG2, txtTslv, txtG3,
            txtDcb, txtXemDcb, txtBbnn, txtG4, txtPmd, txtG6, txtTdhd, txtG8, txtMn, txtXemMn,
            txtBbnn1, txtG9, txtBgdn1, txtG10, txtTrs3l1, txtG11, txtTrcc, txtG12, txtTt, txtXemTt,
            txtQc, txtQc1, txtQc2, txtQc2_2, txtQc3, txtQc3_3, txtQc4, txtQc4_4, txtTbc, txtNdtbc;
    CardView cardLogo, cardView, cardView1, cardView2, cardView3, cardView4, cardView5,
            cardView6, cardView7, cardView8, cardView9, cardView10, cardView11, cardView12,
            cardView13, cardView14, cardView15, cardView16, cardView17;
    ImageView imgLogo, imgNoti, imgBanner, imgStar, imgTr3l, imgAdd4, imgHbsr, imgAdd5,
            imgAdd, imgBgdn, imgAdd1, imgChomchom, imgAdd2, imgTslv, imgAdd3, imgBbnn, imgPmd,
            imgAdd6, imgTdhd, imgAdd8, imgBbnn1, imgAdd9, imgBgdn1, imgAdd10, imgTrs3l1, imgAdd11,
            imgTrcc, imgAdd12, imgQc1, imgQc2, imgQc3, imgQc4, imgTay, imgMuiTen, imgHome, imgCup,
            imgScan, imgShop, imgHuman, imgLeft, imgAvatar;
    Button btnDndk;
    ImageButton ibGh, ibLtn;
    ScrollView Sv;
    RelativeLayout rlt;
    BottomNavigationView bottom_navigation, nav_home, nav_order, nav_store, nav_account;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_home);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        addControls();
        handleEvents();

        ImageView imgNoti = findViewById(R.id.imgNoti);
        imgNoti.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, NotiActivity.class);
                startActivity(intent);
            }
        });



        TextView txtXemBsl = findViewById(R.id.txtXemBsl);
        txtXemBsl.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, BslActivity.class);
                startActivity(intent);
            }
        });

        TextView txtXemDcb = findViewById(R.id.txtXemDcb);
        txtXemDcb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, DcbActivity.class);
                startActivity(intent);
            }
        });

        TextView txtXemMn = findViewById(R.id.txtXemMn);
        txtXemMn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, MnActivity.class);
                startActivity(intent);
            }
        });

        TextView txtXemTt = findViewById(R.id.txtXemTt);
        txtXemTt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, TtskActivity.class);
                startActivity(intent);
            }
        });
        // Sự kiện nhấn vào "Về chúng tôi"




        ImageView imgLogo = findViewById(R.id.imgLogo);
        // Xử lý khi bấm vào ảnh
        imgLogo.setOnClickListener(v -> openGallery());
    }
    // Mở thư viện ảnh để chọn ảnh
    private void openGallery() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null) {
            Uri imageUri = data.getData();
            try {
                Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), imageUri);
                imgLogo.setImageBitmap(bitmap); // Cập nhật ảnh trong ImageView
            } catch (IOException e) {
                e.printStackTrace();
            }
            imgAvatar.setImageURI(imageUri);


        }
    }



    private void handleEvents() {
    }

    private void addControls() {

    }
}