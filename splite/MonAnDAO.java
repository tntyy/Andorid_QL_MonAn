package com.example.quanlymonan.splite;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.quanlymonan.model.monan;

import java.util.ArrayList;
import java.util.List;

public class MonAnDAO {
    private DBHelper dbHelper;

    public MonAnDAO(Context context) {
        dbHelper = new DBHelper(context);
    }

    public List<monan> getAllMonAn() {
        List<monan> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM MonAn", null);
        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(0);
                String ten = cursor.getString(1);
                Double gia = cursor.getDouble(2);
                String loai = cursor.getString(3);
                String noiDung = cursor.getString(4);
                String hinhAnh = cursor.getString(5);
                list.add(new monan(id,ten, gia, loai, noiDung, hinhAnh));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public void delete(int id) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete("MonAn", "id=?", new String[]{String.valueOf(id)});
    }

    public void insert(monan mn) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("TenMon", mn.getTenMon());
        values.put("Gia", mn.getGia());
        values.put("LoaiMon", mn.getLoaiMon());
        values.put("NoiDung", mn.getNoiDung());
        values.put("HinhAnh", mn.getHinhAnh());
        db.insert("MonAn", null, values);
    }

    public void updata(monan mn){
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("TenMon", mn.getTenMon());
        values.put("Gia", mn.getGia());
        values.put("LoaiMon", mn.getLoaiMon());
        values.put("NoiDung", mn.getNoiDung());
        values.put("HinhAnh", mn.getHinhAnh());
        db.update("MonAn", values, "Id = ?", new String[]{String.valueOf(mn.getId())});
    }

}
