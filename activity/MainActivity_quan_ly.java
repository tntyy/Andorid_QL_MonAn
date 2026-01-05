package com.example.quanlymonan.activity;

import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.quanlymonan.R;
import com.example.quanlymonan.splite.NguoiDungDAO;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity_quan_ly extends AppCompatActivity {

    BottomNavigationView bottomNavigationView;

    TextView tvTenNguoiDunbg, tvEmail, tvVaiTro;

    Button btnDangXuat, btnXoaTaiKhoan;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_quan_ly);


        // anh xa
        tvTenNguoiDunbg = findViewById(R.id.tvTenNguoiDung);
        tvEmail = findViewById(R.id.tvEmailNguoiDung);
        tvVaiTro = findViewById(R.id.tvVaiTro);
        btnDangXuat = findViewById(R.id.btnDangXuat);
        btnXoaTaiKhoan = findViewById(R.id.btnXoaTaiKhoan);

        SharedPreferences preferences = getSharedPreferences("DangNhapData", MODE_PRIVATE);
        String tenNguoiDung = preferences.getString("putTenNguoiDung", "Khách");
        String email = preferences.getString("putEmail", "Không có email");
        String vaiTro = preferences.getString("putVaiTro", "user");

        tvTenNguoiDunbg.setText("Tên người dùng: " + tenNguoiDung);
        tvEmail.setText("Email: " + email);
        tvVaiTro.setText("Vai trò: " + (vaiTro.equals("admin") ? "Admin" : "Khách"));

        btnDangXuat.setOnClickListener(v -> {
            SharedPreferences.Editor editor = preferences.edit();
            editor.clear();
            editor.apply();

            Intent intent = new Intent(MainActivity_quan_ly.this, DangNhap.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });

        btnXoaTaiKhoan.setOnClickListener(v ->{
            new AlertDialog.Builder(this)
                    .setTitle("Xác nhận")
                    .setMessage("Bạn có chắc chắn muốn xóa tài khoản không?")
                    .setPositiveButton("Xóa", (dialog, which) -> {
                        SharedPreferences prefs = getSharedPreferences("DangNhapData", MODE_PRIVATE);
                        int userId = prefs.getInt("putIdNguoiDung", -1);

                        if (userId == -1) {
                            Toast.makeText(this, "Không tìm thấy ID người dùng!", Toast.LENGTH_SHORT).show();
                            return;
                        }

                        // Xóa người dùng khỏi cơ sở dữ liệu
                        new NguoiDungDAO(this).delete(userId);

                        // Xóa dữ liệu đăng nhập
                        prefs.edit().clear().apply();

                        // Thông báo và chuyển về màn hình đăng nhập
                        Toast.makeText(this, "Tài khoản đã bị xóa!", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(this, DangNhap.class)
                                .setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK));
                        finish();
                    })
                    .setNegativeButton("Hủy", null)
                    .show();

        });

        bottomNavigationView = findViewById(R.id.bottomNavigation);

        bottomNavigationView.setSelectedItemId(R.id.nav_quan_ly);

        bottomNavigationView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if(id == R.id.nav_trang_chu){
                startActivity(new Intent(this, trang_chu.class));
                overridePendingTransition(0,0);
                return true;
            } else if (id == R.id.nav_all_mon){
                startActivity(new Intent(this, MainActivity_tat_ca_mon_an.class));
                overridePendingTransition(0,0);
                return true;
            }
            else if (id == R.id.nav_dat_mon){
                startActivity(new Intent(this, MainActivity_dat_mon_an.class));
                overridePendingTransition(0,0);
                return true;
            }else if (id == R.id.nav_quan_ly){
                return true;
            }

            return  false;
        });

    }
}