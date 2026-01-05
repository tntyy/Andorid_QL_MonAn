package com.example.quanlymonan.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.quanlymonan.R;
import com.example.quanlymonan.model.nguoidung;
import com.example.quanlymonan.splite.NguoiDungDAO;
import com.google.android.material.textfield.TextInputEditText;

import java.util.List;

public class MainActivity_dang_ky extends AppCompatActivity {

    TextInputEditText editTenTaiKhoan, editMatKhauDangKy, editNhapLaiMK, editEmail,editTextTenNDDangKy;
    Button btnDangKy, btnHuy;

    NguoiDungDAO nguoiDungDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_dang_ky);

        editTenTaiKhoan = findViewById(R.id.editTextTenDangKy);
        editTextTenNDDangKy = findViewById(R.id.editTextTenNDDangKy);
        editMatKhauDangKy = findViewById(R.id.editTextMatKhauDangKy);
        editNhapLaiMK = findViewById(R.id.editTextNhapLaiMatKhau);
        editEmail = findViewById(R.id.editTextemail);
        btnDangKy = findViewById(R.id.btnDangKy);
        btnHuy = findViewById(R.id.btnHuy);

        nguoiDungDAO = new NguoiDungDAO(this);

        btnDangKy.setOnClickListener(v -> {
            // Lấy dữ liệu từ các ô nhập, kiểm tra null trước khi gọi .toString()
            String tenND = editTextTenNDDangKy.getText() != null ? editTextTenNDDangKy.getText().toString().trim() : "";
            String taiKhoan = editTenTaiKhoan.getText() != null ? editTenTaiKhoan.getText().toString().trim() : "";
            String matKhau = editMatKhauDangKy.getText() != null ? editMatKhauDangKy.getText().toString().trim() : "";
            String nhapLaiMK = editNhapLaiMK.getText() != null ? editNhapLaiMK.getText().toString().trim() : "";
            String email = editEmail.getText() != null ? editEmail.getText().toString().trim() : "";

            // Kiểm tra rỗng
            if (tenND.isEmpty() || taiKhoan.isEmpty() || matKhau.isEmpty() || nhapLaiMK.isEmpty() || email.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Kiểm tra mật khẩu khớp
            if (!matKhau.equals(nhapLaiMK)) {
                Toast.makeText(this, "Mật khẩu không khớp!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Kiểm tra trùng tài khoản hoặc email
            List<nguoidung> ds = nguoiDungDAO.getAllNguoiDung();
            for (nguoidung nd : ds) {
                if (nd.getTaiKhoan() != null && nd.getTaiKhoan().equals(taiKhoan)) {
                    Toast.makeText(this, "Tài khoản đã tồn tại!", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (nd.getEmail() != null && nd.getEmail().equals(email)) {
                    Toast.makeText(this, "Email đã được sử dụng!", Toast.LENGTH_SHORT).show();
                    return;
                }
            }

            // Tạo người dùng mới
            nguoidung ndMoi = new nguoidung(0, tenND, taiKhoan, matKhau, email, "user");
            nguoiDungDAO.insert(ndMoi);

            Toast.makeText(this, "Đăng ký thành công!", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, DangNhap.class));
            finish();
        });



        btnHuy.setOnClickListener(view -> {
            Toast.makeText(this, "Hủy đăng ký thành công!", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, DangNhap.class));
            finish();
        });


    }
}