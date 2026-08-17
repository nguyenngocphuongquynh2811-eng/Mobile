package com.example.katinat;

import android.content.ContentValues;
import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.model.clsUser;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

public class LoginActivity extends AppCompatActivity {
    static final String DATABASE_NAME="Database.db";
    static final String DB_PATH="/databases/";
    private static final String TABLE_USERS = "users";
    SQLiteDatabase database=null;
    EditText edtPhone, edtPassword;
    DatabaseHelper databaseHelper;
    ImageView imgEye, imgRight, imgLeft, imgShop;

    Button btnDangNhap;
    TextView tvQMK, tvDangKy, txtVct, txtHelp;
    ListView listView;
    ArrayAdapter<clsUser> adapterUser;
    private boolean isPasswordVisible = false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        handleEnvents();
    }
    public void copyDatabaseFromAsset()
    {
        try{
            InputStream inputStream=getAssets().
                    open("cosodulieu/"+DATABASE_NAME);
            String outputFile=getDatabasePath();
            File fileDB=new File(getApplicationInfo().dataDir+DB_PATH);
            if(!fileDB.exists())
                fileDB.mkdir();
            OutputStream outputStream=new FileOutputStream(outputFile);
            byte[] buffer=new byte[1024];
            int length;
            while ((length=inputStream.read(buffer))>0);
            outputStream.flush();
            outputStream.close();
            inputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    private String getDatabasePath() {
        return getApplicationInfo().dataDir+DB_PATH+DATABASE_NAME ;
    }
    private void processCopy()
    {
        try{
            File file =getDatabasePath(DATABASE_NAME);
            if(!file.exists())
                copyDatabaseFromAsset();
            else
                Toast.makeText(LoginActivity.this,"Connect Database Fail",Toast.LENGTH_LONG).show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    private void selectData()
    {
        try{
            //mo csdl
            database=openOrCreateDatabase(DATABASE_NAME,MODE_PRIVATE,null);
            // khai bao bien con tro de con tro vao bang
            Cursor cursor=database.rawQuery("select * from UserDB",null);
            while (cursor.moveToNext())
            {
                String ma =cursor.getString(0);
                String ten =cursor.getString(1);
                String pass =cursor.getString(2);
                String phone =cursor.getString(3);
                clsUser user=new clsUser(ma,ten,pass,phone);
                adapterUser.add(user);
            }
            cursor.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    private void insertData()
    {
        try{
            // khoi tao contentValue
            ContentValues newValue=new ContentValues();
            String phone =edtPhone.getText().toString();
            String pass =edtPassword.getText().toString();
            newValue.put("phone",phone);
            newValue.put("password",pass);
            long kq=database.insert("UserDB",null,newValue);
            if(kq>0)
                Toast.makeText(LoginActivity.this,"Successful",Toast.LENGTH_LONG).show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // Kiểm tra thông tin đăng nhập
    public boolean checkUser(String phone, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_USERS + " WHERE phone=? AND password=?", new String[]{phone, password});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        db.close();
        return exists;
    }
    private SQLiteDatabase getReadableDatabase() {
        return null;
    }
    private void handleEnvents() {
        edtPassword = findViewById(R.id.edtPassword);
        imgEye = findViewById(R.id.imgEye);
        edtPhone = findViewById(R.id.edtPhone);
        edtPassword = findViewById(R.id.edtPassword);
        btnDangNhap = findViewById(R.id.btnDangNhap);
        databaseHelper = new DatabaseHelper(this);
        tvQMK = findViewById(R.id.tvQMK);
        tvDangKy = findViewById(R.id.tvDangKy);
        adapterUser = new ArrayAdapter<>(LoginActivity.this, android.R.layout.simple_list_item_1);
        imgEye.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isPasswordVisible) {
                    // Ẩn mật khẩu
                    edtPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                    imgEye.setImageResource(R.drawable.eyeoff);
                } else {
                    // Hiện mật khẩu
                    edtPassword.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                    imgEye.setImageResource(R.drawable.eye);
                }
                edtPassword.setSelection(edtPassword.getText().length()); // Giữ con trỏ ở cuối
                isPasswordVisible = !isPasswordVisible;
            }
        });
        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String phone = edtPhone.getText().toString().trim();
                String password = edtPassword.getText().toString().trim();
                btnDangNhap.setEnabled(!phone.isEmpty() && !password.isEmpty());
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        };
        edtPhone.addTextChangedListener(textWatcher);
        edtPassword.addTextChangedListener(textWatcher);
        // Xử lý sự kiện đăng nhập
        databaseHelper = new DatabaseHelper(this);
        btnDangNhap.setOnClickListener(v -> {
            String phone = edtPhone.getText().toString().trim();
            String pass = edtPassword.getText().toString().trim();

            if (phone.isEmpty()) {
                Toast.makeText(LoginActivity.this, "Vui lòng nhập số điện thoại", Toast.LENGTH_SHORT).show();
                return;
            }
            // Kiểm tra xem số điện thoại có tồn tại trong database không
            if (databaseHelper.checkUserExists(phone)) {
                Toast.makeText(LoginActivity.this, "Đăng nhập thành công!", Toast.LENGTH_SHORT).show();

                // Lưu số điện thoại vào SharedPreferences để giữ trạng thái đăng nhập
                SharedPreferences sharedPreferences = getSharedPreferences("UserPrefs", MODE_PRIVATE);
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString("user_phone", phone);
                editor.putString("user_pass", pass);
                editor.putBoolean("isLoggedIn", true);
                editor.apply();

                // Chuyển sang màn hình chính
                Intent intent = new Intent(LoginActivity.this, Login2Activity.class);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(LoginActivity.this, "Số điện thoại không tồn tại!", Toast.LENGTH_SHORT).show();
            }
        });
        btnDangNhap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Chuyển sang màn hình
                Intent intent = new Intent(LoginActivity.this, Login2Activity.class);
                startActivity(intent);
            }
        });
        btnDangNhap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Chuyển sang màn hình quên mật khẩu
                Intent intent = new Intent(LoginActivity.this, Login2Activity.class);
                startActivity(intent);
            }
        });
        TextView tvRegister = findViewById(R.id.tvDangKy);
        // Xử lý sự kiện khi bấm "Đăng ký"
        tvRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Chuyển sang màn hình Đăng ký
                Intent intent = new Intent(LoginActivity.this, DangkyActivity.class);
                startActivity(intent);
            }
        });
        // Chuyển sang màn hình đăng ký
        tvDangKy.setOnClickListener(view -> {
            Intent intent = new Intent(LoginActivity.this, DangkyActivity.class);
            startActivity(intent);
        });
        // Ánh xạ TextView "Quên mật khẩu?"
        TextView tvQMK = findViewById(R.id.tvQMK);
        // Xử lý sự kiện khi bấm "Quên mật khẩu?"
        tvQMK.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Chuyển sang màn hình quên mật khẩu
                Intent intent = new Intent(LoginActivity.this, QMKActivity.class);
                startActivity(intent);
            }
        });
        ImageView imgRight = findViewById(R.id.imgRight);
        imgRight.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginActivity.this, MbsActivity.class);
                startActivity(intent);
            }
        });
        ImageView imgLeft = findViewById(R.id.imgLeft);
        imgLeft.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });
        TextView txtVct = findViewById(R.id.txtVct);
        txtVct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginActivity.this, AboutUSActivity.class);
                startActivity(intent);

            }
        });
        TextView txtHelp = findViewById(R.id.txtHelp);
        txtHelp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginActivity.this, HotroActivity.class);
                startActivity(intent);
            }
        });
    }
}