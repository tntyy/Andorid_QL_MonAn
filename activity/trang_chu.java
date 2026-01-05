package com.example.quanlymonan.activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.example.quanlymonan.R;
import com.example.quanlymonan.adapter.anh_gioithieu;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.Arrays;
import java.util.List;

public class trang_chu extends AppCompatActivity {

    private ViewPager2 viewPager;
    private Handler handler = new Handler();
    private Runnable runnable;
    private int currentPage = 0;

    BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_trang_chu);

        // Ánh xạ
        bottomNavigationView = findViewById(R.id.bottomNavigation);
        viewPager = findViewById(R.id.viewPagerAnhQuan);

        // ✅ Đặt mục hiện tại là Trang chủ
        bottomNavigationView.setSelectedItemId(R.id.nav_trang_chu);

        // Xử lý sự kiện nhấn menu
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.nav_trang_chu) {
                // Đang ở trang này -> không làm gì
                return true;
            } else if (id == R.id.nav_all_mon) {
                // Chuyển sang màn hình "Tất cả món"
                Intent intent = new Intent(trang_chu.this, MainActivity_tat_ca_mon_an.class);
                startActivity(intent);
                overridePendingTransition(0, 0); // Không hiệu ứng giật
                return true;
            } else if (id == R.id.nav_dat_mon) {
                Intent intent = new Intent(trang_chu.this, MainActivity_dat_mon_an.class);
                startActivity(intent);
                overridePendingTransition(0, 0);
                return true;
            } else if (id == R.id.nav_quan_ly) {
                Intent intent = new Intent(trang_chu.this, MainActivity_quan_ly.class);
                startActivity(intent);
                overridePendingTransition(0, 0);
                return true;
            }

            return false;
        });

        // Thiết lập ViewPager ảnh tự động chạy
        List<Integer> images = Arrays.asList(
                R.drawable.ic_anhquan,
                R.drawable.ic_anhquan2,
                R.drawable.ic_anhquan1
        );

        anh_gioithieu adapter = new anh_gioithieu(images);
        viewPager.setAdapter(adapter);

        runnable = new Runnable() {
            @Override
            public void run() {
                if (adapter.getItemCount() > 0) {
                    currentPage = (currentPage + 1) % adapter.getItemCount();
                    viewPager.setCurrentItem(currentPage, true);
                    handler.postDelayed(this, 3000);
                }
            }
        };
        handler.postDelayed(runnable, 3000);
    }

    @Override
    protected void onPause() {
        super.onPause();
        handler.removeCallbacks(runnable);
    }

    @Override
    protected void onResume() {
        super.onResume();
        handler.postDelayed(runnable, 3000);
    }
}
