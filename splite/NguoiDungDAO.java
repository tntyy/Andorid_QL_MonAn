package com.example.quanlymonan.splite;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.quanlymonan.model.monan;
import com.example.quanlymonan.model.nguoidung;

import java.util.ArrayList;
import java.util.List;

public class NguoiDungDAO {
    private SQLiteDatabase db;

    public NguoiDungDAO(Context context){
        DBHelper dbHelper =new DBHelper(context);
        db = dbHelper.getWritableDatabase();
    }

    public List<nguoidung> getAllNguoiDung(){
        List<nguoidung>list = new ArrayList<>();
        Cursor cursor = db.rawQuery("SELECT * FROM NguoiDung", null);
        if(cursor.moveToFirst()){
            do{
                int id =cursor.getInt(cursor.getColumnIndexOrThrow("Id"));
                String tennguoidung =cursor.getString(cursor.getColumnIndexOrThrow("TenNguoiDung"));
                String taikhoan =cursor.getString(cursor.getColumnIndexOrThrow("TaiKhoan"));
                String matkhau =cursor.getString(cursor.getColumnIndexOrThrow("MatKhau"));
                String email =cursor.getString(cursor.getColumnIndexOrThrow("Email"));
                String vaiTro =cursor.getString(cursor.getColumnIndexOrThrow("VaiTro"));
                list.add(new nguoidung(id,tennguoidung, taikhoan, matkhau, email, vaiTro));
            }while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public void insert(nguoidung nd){
        ContentValues values = new ContentValues();
        values.put("TenNguoiDung", nd.getTenNguoiDung());
        values.put("TaiKhoan", nd.getTaiKhoan());
        values.put("MatKhau", nd.getMatKhau());
        values.put("Email", nd.getEmail());
        values.put("VaiTro", nd.getVaiTro());
        db.insert("NguoiDung", null,values);
    }

    public void delete(int id){
        db.delete("NguoiDung", "Id = ?", new String[]{String.valueOf(id)});
    }

    public void update(nguoidung nd){
        ContentValues values = new ContentValues();
        values.put("TenNguoiDung", nd.getTenNguoiDung());
        values.put("TaiKhoan", nd.getTaiKhoan());
        values.put("MatKhau", nd.getMatKhau());
        values.put("Email", nd.getEmail());
        values.put("VaiTro", nd.getVaiTro());
        db.update("NguoiDung", values, "Id = ?", new String[]{String.valueOf(nd.getId())});
    }

}
