package com.example.quanlymonan.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.quanlymonan.R;
import com.example.quanlymonan.adapter.MonAn_Adapter;
import com.example.quanlymonan.model.monan;
import com.example.quanlymonan.splite.MonAnDAO;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class MainActivity_tat_ca_mon_an extends AppCompatActivity {

    BottomNavigationView bottomNavigationView;
    ListView lvwMonAn;


    List<monan> listMonAn;
    MonAn_Adapter adapterMonAn;
    MonAnDAO monAnDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_tat_ca_mon_an);

        // Ánh xạ view
        lvwMonAn = findViewById(R.id.ListViewDanhSach);
        bottomNavigationView = findViewById(R.id.bottomNavigation);

        // Khởi tạo DAO + danh sách
        monAnDAO = new MonAnDAO(this);
        listMonAn = new ArrayList<>();

        // Load dữ liệu từ DB
        loadData();

        // Gắn adapter
        adapterMonAn = new MonAn_Adapter(this, R.layout.item_danh_sach, listMonAn, null);
        lvwMonAn.setAdapter(adapterMonAn);

        // Chọn menu hiện tại
        bottomNavigationView.setSelectedItemId(R.id.nav_all_mon);

        // Điều hướng menu
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_trang_chu) {
                startActivity(new Intent(this, trang_chu.class));
                overridePendingTransition(0, 0);
                return true;
            } else if (id == R.id.nav_all_mon) {
                return true;
            } else if (id == R.id.nav_dat_mon) {
                startActivity(new Intent(this, MainActivity_dat_mon_an.class));
                overridePendingTransition(0, 0);
                return true;
            } else if (id == R.id.nav_quan_ly) {
                startActivity(new Intent(this, MainActivity_quan_ly.class));
                overridePendingTransition(0, 0);
                return true;
            }

            return false;
        });

    }

    private void loadData() {
        listMonAn = monAnDAO.getAllMonAn();
        if (listMonAn == null) listMonAn = new ArrayList<>();
    }

    @Override
    protected void onResume() {
        super.onResume();
        capNhatDanhSach();
    }

    public void capNhatDanhSach() {
        List<monan> updateList = monAnDAO.getAllMonAn();
        listMonAn.clear();
        listMonAn.addAll(updateList);
        adapterMonAn.notifyDataSetChanged();
    }
}
