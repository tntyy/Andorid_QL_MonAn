package com.example.quanlymonan.activity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.quanlymonan.R;
import com.example.quanlymonan.splite.DBHelper;
import com.google.android.material.textfield.TextInputEditText;

public class DangNhap extends AppCompatActivity {

    TextInputEditText editTextTenDangNhap, editTextMatKhau;

    CheckBox editLuuThongTin;

    Button btnDangNhap;

    String pmreNae = "DangNhapData";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dang_nhap);

        TextView batdau = findViewById(R.id.editDangKy);

        batdau.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent in = new Intent(DangNhap.this, MainActivity_dang_ky.class);
                startActivity(in);
            }
        });


        AddView();

        AddEvents();



        RestorPrefeence();

    }

    private void AddView() {
        editTextTenDangNhap = findViewById(R.id.editTextTenDangNhap);
        editTextMatKhau = findViewById(R.id.editTextMatKhau);
        editLuuThongTin = findViewById(R.id.editLuuThongTin);
        btnDangNhap = findViewById(R.id.btnDangNhap);

    }

    private void AddEvents() {
        btnDangNhap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // lay gia tri tai khaon va mat khau
                String taikhoan = editTextTenDangNhap.getText().toString().trim();
                String matkhau = editTextMatKhau.getText().toString().trim();

                if(taikhoan.isEmpty() || matkhau.isEmpty()){
                    Toast.makeText(DangNhap.this, "Vui lòng nhập đầy đủ thông tin!", Toast.LENGTH_SHORT).show();
                    return;
                }

                DBHelper dbHelper = new DBHelper(DangNhap.this);
                SQLiteDatabase db = dbHelper.getReadableDatabase();


                Cursor cursor = db.rawQuery("SELECT TenNguoiDung, Email, VaiTro FROM NguoiDung WHERE TaiKhoan=? AND MatKhau=?", new String[]{taikhoan, matkhau});

                if(cursor.moveToFirst()){
                    String tenNguoiDung = cursor.getString(0);
                    String email = cursor.getString(1);
                    String vaitro = cursor.getString(2);

                    Toast.makeText(DangNhap.this, "Đăng nhập thành công.", Toast.LENGTH_SHORT).show();

                    SharedPreferences preferences = getSharedPreferences(pmreNae, MODE_PRIVATE);
                    SharedPreferences.Editor edit = preferences.edit();

                    if(editLuuThongTin.isChecked()){
                        edit.putString("putUser", taikhoan);
                        edit.putString("putMatKhau", matkhau);
                        edit.putString("putTenNguoiDung", tenNguoiDung);
                        edit.putString("putEmail", email);
                        edit.putString("putVaiTro", vaitro);
                        edit.putBoolean("putSave", true);
                    } else {
                        edit.clear();
                    }
                    edit.commit();

                    finish();

                    if(vaitro.equals("admin")){
                        startActivity(new Intent(DangNhap.this, MainActivity_quan_ly_mon_an.class));
                    } else {
                        startActivity(new Intent(DangNhap.this, trang_chu.class));
                    }
                }

            }
        });
    }

    private  void Save(){
        SharedPreferences preferences = getSharedPreferences(pmreNae, MODE_PRIVATE);
        SharedPreferences.Editor edit = preferences.edit();

        if(editLuuThongTin.isChecked()==true){
            // luu tyhong tin
            edit.putString("putUser", editTextTenDangNhap.getText().toString());
            edit.putString("putMatKhau", editTextMatKhau.getText().toString());
            edit.putBoolean("putSave", editLuuThongTin.isChecked());

        }
        else{
            edit.clear();
        }

        edit.commit();

    }

    @Override
    protected void onPause() {
        super.onPause();
        Save();
    }

    // buoc 8
    private void RestorPrefeence(){
        SharedPreferences preferences = getSharedPreferences(pmreNae, MODE_PRIVATE);
        // luu gia tri putSave neu ko tim thay thi cho gia tri m,acj dinh la fale
        boolean luuthongtin = preferences.getBoolean("putSave", false);
        if(luuthongtin ==  true){
            String taikhoan = preferences.getString("putUser", "");
            String matkhau = preferences.getString("putMatKhau", "");
            editTextTenDangNhap.setText(taikhoan);
            editTextMatKhau.setText(matkhau);
        }
        editLuuThongTin.setChecked(luuthongtin);
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        RestorPrefeence();
    }



}