package com.example.quanlymonan.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.quanlymonan.R;
import com.example.quanlymonan.adapter.MonAn_Adapter;
import com.example.quanlymonan.adapter.NguoiDung_Adapter;
import com.example.quanlymonan.model.monan;
import com.example.quanlymonan.model.nguoidung;
import com.example.quanlymonan.splite.NguoiDungDAO;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity_quan_ly_nguoi_dung extends AppCompatActivity {

    BottomNavigationView bottomNavigationView;

    ListView listViewQLNguoidung;

    List<nguoidung> listNguoiDung;

    NguoiDung_Adapter adapterNguoiDung;

    NguoiDungDAO nguoiDungDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_quan_ly_nguoi_dung);

        listViewQLNguoidung = findViewById(R.id.ListViewQLNguoidung);

        nguoiDungDAO = new NguoiDungDAO(this);
        listNguoiDung = new ArrayList<>();

        loatDate();

        // Gắn adapter
        adapterNguoiDung = new NguoiDung_Adapter(this, R.layout.item_nguoi_dung, listNguoiDung);
        listViewQLNguoidung.setAdapter(adapterNguoiDung);



        bottomNavigationView = findViewById(R.id.bottomNavigationQuanLy);

        bottomNavigationView.setSelectedItemId(R.id.nav_quan_ly_nguoi_dung);

        bottomNavigationView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if(id == R.id.nav_quan_ly_mon_an){
                startActivity(new Intent(this, MainActivity_quan_ly_mon_an.class));
                overridePendingTransition(0,0);
                return true;
            } else if (id == R.id.nav_quan_ly_nguoi_dung){
                return true;
            }else if (id == R.id.nav_thong_ke){
                startActivity(new Intent(this, MainActivity_thong_ke.class));
                overridePendingTransition(0,0);
                return true;
            }
            return  false;
        });


    }

    private void loatDate(){
        listNguoiDung = nguoiDungDAO.getAllNguoiDung();
        if(listNguoiDung == null){
            listNguoiDung = new ArrayList<>();
        }
    }


    public void capNhatDanhSach() {
        List<nguoidung> updateList = nguoiDungDAO.getAllNguoiDung();
        listNguoiDung.clear();
        listNguoiDung.addAll(updateList);
        adapterNguoiDung.notifyDataSetChanged();
    }

    @Override
    protected void onResume() {
        super.onResume();
        capNhatDanhSach();
    }
}