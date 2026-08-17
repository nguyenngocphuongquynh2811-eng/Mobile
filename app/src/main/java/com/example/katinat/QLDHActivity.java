package com.example.katinat;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.katinat.adapters.OrderAdapter;
import com.example.katinat.models.Order;

import java.util.ArrayList;
import java.util.List;

public class QLDHActivity extends AppCompatActivity {
    private RecyclerView recyclerOrders;
    private OrderAdapter orderAdapter;
    private List<Order> orderList, filteredList;
    private Spinner spinnerStatus;
    private Button btnFilter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_qldhactivity);

        // Ánh xạ view
        recyclerOrders = findViewById(R.id.recyclerOrders);
        spinnerStatus = findViewById(R.id.spinnerStatus);
        btnFilter = findViewById(R.id.btnFilter);

        // Dữ liệu mẫu
        orderList = new ArrayList<>();
        orderList.add(new Order("12345", "Nguyễn Văn A", "25/03/2025", "Đang xử lý"));
        orderList.add(new Order("12346", "Trần Thị B", "24/03/2025", "Đã hoàn thành"));

        // Cấu hình RecyclerView
        recyclerOrders.setLayoutManager(new LinearLayoutManager(this));
        orderAdapter = new OrderAdapter(orderList);
        recyclerOrders.setAdapter(orderAdapter);

        // Ánh xạ Spinner
        spinnerStatus = findViewById(R.id.spinnerStatus);

// Khởi tạo Adapter cho Spinner
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                R.array.order_status,
                android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStatus.setAdapter(adapter);

        // Xử lý khi nhấn nút lọc
        btnFilter.setOnClickListener(view -> filterOrders());
    }

    // Lọc đơn hàng theo trạng thái
    private void filterOrders() {
        String selectedStatus = spinnerStatus.getSelectedItem().toString();
        filteredList = new ArrayList<>();

        for (Order order : orderList) {
            if (order.getStatus().equals(selectedStatus) || selectedStatus.equals("Tất cả")) {
                filteredList.add(order);
            }
        }

        // Cập nhật RecyclerView
        orderAdapter.updateList(filteredList);
    }


}