package com.example.katinat;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.HashMap;
import java.util.Map;

public class ShopActivity extends AppCompatActivity {
    // Các biến giao diện hiện có
    private ImageView imgRight1, imgRight2, imgRight3, imgRight4, imgRight5, imgRight6,
            imgRight7, imgRight8, imgRight9, imgRight10, imgLeft;

    // Biến mới cho chức năng lọc
    private EditText edtTimkiemcuahang;
    private Button btnds, btntatca, btnloc;
    private Spinner tinhthanhphoSpinner, quanhuyenSpinner;

    // Dữ liệu cho spinner
    private String[] tinhThanhPhoArray;
    private Map<String, String[]> quanHuyenMap = new HashMap<>();

    // Mảng các store container
    private LinearLayout[] storeContainers = new LinearLayout[10];
    private LinearLayout[] storeInfosLayout = new LinearLayout[10];
    private LinearLayout[] orderButtons = new LinearLayout[10];

    // Thông tin cửa hàng
    private class StoreInfo {
        String location; // Định dạng "Tỉnh|Quận"
        String name;
        String address;

        StoreInfo(String location, String name, String address) {
            this.location = location;
            this.name = name;
            this.address = address;
        }
    }

    private StoreInfo[] storeInfos = new StoreInfo[10];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_shop);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Khởi tạo các thành phần UI lọc
        initializeFilterComponents();

        // Khởi tạo dữ liệu vùng
        initializeDistrictData();

        // Khởi tạo store containers
        initializeStoreContainers();

        // Khởi tạo thông tin cửa hàng
        initializeStoreInfos();

        // Khởi tạo các thành phần UI hiện có
        initializeExistingComponents();

        // Thiết lập sự kiện cho các thành phần lọc
        setupFilterEvents();
    }

    private void initializeFilterComponents() {
        // Ánh xạ các thành phần UI lọc
        edtTimkiemcuahang = findViewById(R.id.edtTimkiemcuahang);
        btnds = findViewById(R.id.btnds);
        btntatca = findViewById(R.id.btntatca);
        btnloc = findViewById(R.id.btnloc);
        tinhthanhphoSpinner = findViewById(R.id.tinhthanhpho);
        quanhuyenSpinner = findViewById(R.id.quanhuyen);

        // Thiết lập adapter ban đầu cho quận/huyện
        ArrayAdapter<String> quanAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, new String[]{"Tất cả"});
        quanAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        quanhuyenSpinner.setAdapter(quanAdapter);
    }

    private void initializeDistrictData() {
        // Khởi tạo dữ liệu tỉnh/thành phố
        tinhThanhPhoArray = new String[]{"Tất cả", "Hồ Chí Minh", "Bình Dương", "Đồng Nai"};

        // Khởi tạo dữ liệu quận/huyện cho mỗi tỉnh/thành phố
        quanHuyenMap.put("Tất cả", new String[]{"Tất cả"});
        quanHuyenMap.put("Hồ Chí Minh", new String[]{"Tất cả", "Quận 1", "Quận 7", "Quận 8", "Quận 9", "Thủ Đức", "Bình Thạnh", "Tân Phú"});
        quanHuyenMap.put("Bình Dương", new String[]{"Tất cả", "Bình Dương"});
        quanHuyenMap.put("Đồng Nai", new String[]{"Tất cả", "Biên Hòa Đồng Khởi"});

        // Khởi tạo adapter cho spinner tỉnh/thành phố
        ArrayAdapter<String> tinhAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, tinhThanhPhoArray);
        tinhAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        tinhthanhphoSpinner.setAdapter(tinhAdapter);
    }

    private void initializeStoreContainers() {
        // Lấy reference đến các container
        storeContainers[0] = findViewById(R.id.store_container_1);
        storeContainers[1] = findViewById(R.id.store_container_2);
        storeContainers[2] = findViewById(R.id.store_container_3);
        storeContainers[3] = findViewById(R.id.store_container_4);
        storeContainers[4] = findViewById(R.id.store_container_5);
        storeContainers[5] = findViewById(R.id.store_container_6);
        storeContainers[6] = findViewById(R.id.store_container_7);
        storeContainers[7] = findViewById(R.id.store_container_8);
        storeContainers[8] = findViewById(R.id.store_container_9);
        storeContainers[9] = findViewById(R.id.store_container_10);

        // Lấy reference đến các container info
        storeInfosLayout[0] = findViewById(R.id.store_info_1);
        storeInfosLayout[1] = findViewById(R.id.store_info_2);
        storeInfosLayout[2] = findViewById(R.id.store_info_3);
        storeInfosLayout[3] = findViewById(R.id.store_info_4);
        storeInfosLayout[4] = findViewById(R.id.store_info_5);
        storeInfosLayout[5] = findViewById(R.id.store_info_6);
        storeInfosLayout[6] = findViewById(R.id.store_info_7);
        storeInfosLayout[7] = findViewById(R.id.store_info_8);
        storeInfosLayout[8] = findViewById(R.id.store_info_9);
        storeInfosLayout[9] = findViewById(R.id.store_info_10);

        // Lấy reference đến các container đặt món
        orderButtons[0] = findViewById(R.id.order_button_1);
        orderButtons[1] = findViewById(R.id.order_button_2);
        orderButtons[2] = findViewById(R.id.order_button_3);
        orderButtons[3] = findViewById(R.id.order_button_4);
        orderButtons[4] = findViewById(R.id.order_button_5);
        orderButtons[5] = findViewById(R.id.order_button_6);
        orderButtons[6] = findViewById(R.id.order_button_7);
        orderButtons[7] = findViewById(R.id.order_button_8);
        orderButtons[8] = findViewById(R.id.order_button_9);
        orderButtons[9] = findViewById(R.id.order_button_10);
    }

    private void initializeStoreInfos() {
        // Khởi tạo thông tin của từng cửa hàng
        storeInfos[0] = new StoreInfo("Hồ Chí Minh|Quận 1",
                "KATINAT Đồng Khởi - Quận1",
                "91 Đường Đồng Khởi, Phường Bến Nghé, District 1, Ho Chi Minh City, Vietnam");

        storeInfos[1] = new StoreInfo("Hồ Chí Minh|Quận 7",
                "KATINAT Crescent Residence 2",
                "107 Đường Tôn Dật Tiên, Khu đô thị Phú Mỹ Hưng, Tân Phú, District 7, Ho Chi Minh City, Viet Nam");

        storeInfos[2] = new StoreInfo("Đồng Nai|Biên Hòa Đồng Khởi",
                "KATINAT Biên Hòa - Đồng Khởi",
                "277 Đường Đồng Khởi, Tân Mai, Thành phố Biên Hòa, Đồng Nai, Vietnam");

        storeInfos[3] = new StoreInfo("Bình Dương|Bình Dương",
                "KATINAT Bình Dương",
                "50 Bạch Đằng, Phú Cường, Thủ Dầu Một, Binh Duong, Vietnam");

        storeInfos[4] = new StoreInfo("Hồ Chí Minh|Quận 8",
                "KATINAT Tạ Quang Bửu",
                "815 Đường Tạ Quang Bửu, phường 5, District 8, Ho Chi Minh City, Vietnam");

        storeInfos[5] = new StoreInfo("Hồ Chí Minh|Bình Thạnh",
                "KATINAT Landmark81",
                "Vinhomes Central Park, Phường 22, Bình Thạnh, Ho Chi Minh City, Vietnam");

        storeInfos[6] = new StoreInfo("Hồ Chí Minh|Bình Thạnh",
                "KATINAT Nguyễn Gia Trí",
                "6 Nguyễn Gia Trí, Phường 25, Bình Thạnh, Ho Chi Minh City, Vietnam");

        storeInfos[7] = new StoreInfo("Hồ Chí Minh|Tân Phú",
                "KATNAT Nguyễn Sơn",
                "35 Nguyễn Sơn, Phu Thanh, Tân Phú, Ho Chi Minh City, Vietnam");

        storeInfos[8] = new StoreInfo("Hồ Chí Minh|Thủ Đức",
                "KATINAT Hoàng Diệu 2",
                "123 Đường Hoàng Diệu 2, Linh Trung, Thủ Đức, Ho Chi Minh City, Vietnam");

        storeInfos[9] = new StoreInfo("Hồ Chí Minh|Quận 9",
                "KATINAT Đỗ Xuân Hợp",
                "01-03 Đường số 5 Phước Bình Quận 9 Thành phố Hồ Chí Minh, Vietnam");
    }

    private void initializeExistingComponents() {
        // Ánh xạ các nút điều hướng
        imgRight1 = findViewById(R.id.imgRight1);
        imgRight1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ShopActivity.this, Dk_q1Activity.class);
                startActivity(intent);
            }
        });

        imgRight2 = findViewById(R.id.imgRight2);
        imgRight2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ShopActivity.this, Cr2Activity.class);
                startActivity(intent);
            }
        });

        imgRight3 = findViewById(R.id.imgRight3);
        imgRight3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ShopActivity.this, BhActivity.class);
                startActivity(intent);
            }
        });


        imgRight4 = findViewById(R.id.imgRight4);
        imgRight4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ShopActivity.this, BdActivity.class);
                startActivity(intent);
            }
        });

        imgRight5 = findViewById(R.id.imgRight5);
        imgRight5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ShopActivity.this, TqbActivity.class);
                startActivity(intent);
            }
        });

        imgRight6 = findViewById(R.id.imgRight6);
        imgRight6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ShopActivity.this, LmActivity.class);
                startActivity(intent);
            }
        });

        imgRight7 = findViewById(R.id.imgRight7);
        imgRight7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ShopActivity.this, NgtActivity.class);
                startActivity(intent);
            }
        });

        imgRight8 = findViewById(R.id.imgRight8);
        imgRight8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ShopActivity.this, NsActivity.class);
                startActivity(intent);
            }
        });

        imgRight9 = findViewById(R.id.imgRight9);
        imgRight9.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ShopActivity.this, HdActivity.class);
                startActivity(intent);
            }
        });

        imgRight10 = findViewById(R.id.imgRight10);
        imgRight10.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ShopActivity.this, DxhActivity.class);
                startActivity(intent);
            }
        });

        imgLeft = findViewById(R.id.imgLeft);
        imgLeft.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ShopActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });



    }

    private void setupFilterEvents() {
        // Thiết lập sự kiện cho spinner tỉnh/thành phố
        tinhthanhphoSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedTinh = tinhThanhPhoArray[position];

                // Cập nhật spinner quận/huyện dựa trên tỉnh/thành phố đã chọn
                String[] quanHuyenArray = quanHuyenMap.get(selectedTinh);

                if (quanHuyenArray != null) {
                    ArrayAdapter<String> quanAdapter = new ArrayAdapter<>(
                            ShopActivity.this, android.R.layout.simple_spinner_item, quanHuyenArray);
                    quanAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    quanhuyenSpinner.setAdapter(quanAdapter);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Không làm gì
            }
        });

        // Thiết lập sự kiện cho nút "Lọc"
        btnloc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                filterStores();
            }
        });

        // Thiết lập sự kiện cho nút "Tất cả"
        btntatca.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Reset lọc và hiển thị tất cả cửa hàng
                tinhthanhphoSpinner.setSelection(0); // Chọn "Tất cả"
                edtTimkiemcuahang.setText(""); // Xóa text tìm kiếm
                showAllStores();
            }
        });

        // Thiết lập sự kiện cho nút "Danh sách"
        btnds.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Hiển thị danh sách đầy đủ (giống như nút "Tất cả")
                showAllStores();
            }
        });

        // Thiết lập sự kiện cho thanh tìm kiếm
        edtTimkiemcuahang.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // Không làm gì
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // Không làm gì
            }

            @Override
            public void afterTextChanged(Editable s) {
                // Lọc theo văn bản nhập vào
                filterBySearchText(s.toString());
            }
        });
    }

    private void filterStores() {
        String selectedTinh = tinhthanhphoSpinner.getSelectedItem().toString();
        String selectedQuan = quanhuyenSpinner.getSelectedItem().toString();
        String searchText = edtTimkiemcuahang.getText().toString().toLowerCase().trim();

        for (int i = 0; i < storeInfos.length; i++) {
            StoreInfo info = storeInfos[i];
            if (info != null) {
                boolean visible = true;

                String[] locationParts = info.location.split("\\|"); // Tách tỉnh và quận
                String storeTinh = locationParts[0];
                String storeQuan = locationParts[1];

                // Lọc theo tỉnh/thành phố
                if (!selectedTinh.equals("Tất cả")) {
                    if (!storeTinh.equals(selectedTinh)) {
                        visible = false;
                    }
                }

                // Lọc theo quận/huyện
                if (visible && !selectedQuan.equals("Tất cả")) {
                    if (!storeQuan.equals(selectedQuan)) {
                        visible = false;
                    }
                }

                // Lọc theo từ khóa tìm kiếm
                if (visible && !searchText.isEmpty()) {
                    String name = info.name.toLowerCase();
                    String address = info.address.toLowerCase();
                    if (!name.contains(searchText) && !address.contains(searchText)) {
                        visible = false;
                    }
                }

                // Cập nhật trạng thái hiển thị
                updateStoreVisibility(i, visible);
            }
        }
    }

    private void filterBySearchText(String searchText) {
        if (searchText.isEmpty()) {
            // Nếu không có text tìm kiếm, áp dụng lọc chỉ theo tỉnh/quận
            filterStores();
            return;
        }

        searchText = searchText.toLowerCase().trim();

        for (int i = 0; i < storeInfos.length; i++) {
            StoreInfo info = storeInfos[i];
            if (info != null) {
                String name = info.name.toLowerCase();
                String address = info.address.toLowerCase();
                boolean visible = name.contains(searchText) || address.contains(searchText);

                // Cập nhật trạng thái hiển thị
                updateStoreVisibility(i, visible);
            }
        }
    }

    private void updateStoreVisibility(int storeIndex, boolean visible) {
        if (storeIndex >= 0 && storeIndex < storeContainers.length) {
            // Cập nhật visibility cho container chính của cửa hàng
            if (storeContainers[storeIndex] != null) {
                storeContainers[storeIndex].setVisibility(visible ? View.VISIBLE : View.GONE);
            }
        }
    }

    private void showAllStores() {
        // Hiển thị tất cả cửa hàng
        for (int i = 0; i < storeContainers.length; i++) {
            if (storeContainers[i] != null) {
                storeContainers[i].setVisibility(View.VISIBLE);
            }
        }
    }
}