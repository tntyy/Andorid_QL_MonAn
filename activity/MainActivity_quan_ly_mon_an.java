package com.example.quanlymonan.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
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

public class MainActivity_quan_ly_mon_an extends AppCompatActivity {


    ListView listViewQLMonan;

    List<monan> listMonAn;

    MonAn_Adapter adapterMonAn;

    FloatingActionButton fabThem;
    MonAnDAO monAnDAO;

    BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_quan_ly_mon_an);


        listViewQLMonan = findViewById(R.id.ListViewQLMonan);

        listMonAn = new ArrayList<>();

        monAnDAO = new MonAnDAO(this);

        fabThem = findViewById(R.id.floatingThem);

        loatData();

        AddEvents();


        adapterMonAn = new MonAn_Adapter(this, R.layout.item_xoa_sua, listMonAn, null);
        listViewQLMonan.setAdapter(adapterMonAn);


        bottomNavigationView = findViewById(R.id.bottomNavigationQuanLy);

        bottomNavigationView.setSelectedItemId(R.id.nav_quan_ly_mon_an);

        bottomNavigationView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if(id == R.id.nav_quan_ly_mon_an){
                return true;
            } else if (id == R.id.nav_quan_ly_nguoi_dung){
                startActivity(new Intent(this, MainActivity_quan_ly_nguoi_dung.class));
                overridePendingTransition(0,0);
                return true;
            }else if (id == R.id.nav_thong_ke){
                startActivity(new Intent(this, MainActivity_thong_ke.class));
                overridePendingTransition(0,0);
                return true;
            }
            return  false;
        });

    }

    private void AddEvents(){
        fabThem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent it = new Intent(MainActivity_quan_ly_mon_an.this, MainActivity_them_mon_an.class);
                startActivity(it);
            }
        });
    }

    private void loatData(){
        List<monan> data = monAnDAO.getAllMonAn();
        if(data == null) data = new ArrayList<>();

        listMonAn.clear();
        listMonAn.addAll(data);

    }

    @Override
    protected void onResume(){
        super.onResume();
        capNhatDanhSach();
    }

    public void capNhatDanhSach() {
        List<monan> updateList = monAnDAO.getAllMonAn();
        if(updateList == null) updateList = new ArrayList<>();
        listMonAn.clear();
        listMonAn.addAll(updateList);
        adapterMonAn.notifyDataSetChanged();
    }

}