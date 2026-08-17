package com.example.katinat;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.Image;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.katinat.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {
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
            imgScan, imgShop, imgHuman, imgLeft;
    Button btnDndk;
    ImageButton ibGh, ibLtn;
    ScrollView Sv;
    RelativeLayout rlt;
    BottomNavigationView bottom_navigation, nav_home, nav_order, nav_store, nav_account;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate( savedInstanceState );
        EdgeToEdge.enable( this );
        setContentView( R.layout.activity_main );
        ViewCompat.setOnApplyWindowInsetsListener( findViewById( R.id.main ), (v, insets) -> {
            Insets systemBars = insets.getInsets( WindowInsetsCompat.Type.systemBars() );
            v.setPadding( systemBars.left, systemBars.top, systemBars.right, systemBars.bottom );
            return insets;
        } );
        addControls();
        handleEvents();
        ImageView imgNoti = findViewById(R.id.imgNoti);
        imgNoti.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, NotiActivity.class);
                startActivity(intent);
            }
        });

        Button btnDndk = findViewById(R.id.btnDndk);
        btnDndk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                startActivity(intent);
            }
        });

        TextView txtXemBsl = findViewById(R.id.txtXemBsl);
        txtXemBsl.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, BslActivity.class);
                startActivity(intent);
            }
        });

        TextView txtXemDcb = findViewById(R.id.txtXemDcb);
        txtXemDcb.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, DcbActivity.class);
                startActivity(intent);
            }
        });

        TextView txtXemMn = findViewById(R.id.txtXemMn);
        txtXemMn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, MnActivity.class);
                startActivity(intent);
            }
        });

        TextView txtXemTt = findViewById(R.id.txtXemTt);
        txtXemTt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, TtskActivity.class);
                startActivity(intent);
            }
        });
        // Sự kiện nhấn vào "Về chúng tôi"


        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);

        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_htro) {
                startActivity(new Intent(this, HotroActivity.class));
                return true;
            } else if (itemId == R.id.nav_account) {
                startActivity(new Intent(this, LoginActivity.class));
                return true;
            } else if (itemId == R.id.nav_shop) {
                startActivity(new Intent(this, ShopActivity.class));
                return true;
            }else if (itemId == R.id.nav_home) {
                startActivity(new Intent(this, HomeActivity.class));
                return true;
            }


            return false;
        });

    }
    private void handleEvents() {
    }

    private void addControls() {

    }


}