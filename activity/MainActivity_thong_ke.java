package com.example.quanlymonan.activity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.quanlymonan.R;
import com.example.quanlymonan.model.monan;
import com.example.quanlymonan.model.nguoidung;
import com.example.quanlymonan.splite.MonAnDAO;
import com.example.quanlymonan.splite.NguoiDungDAO;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.utils.ColorTemplate;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class MainActivity_thong_ke extends AppCompatActivity {

    BottomNavigationView bottomNavigationView;

    PieChart pieChartNguoiDung;

    BarChart barChartMonAn;

    TextView tvTongGiaTriThucDon;

    Button btnQuayVe;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_thong_ke);




        pieChartNguoiDung = findViewById(R.id.pieChartNguoiDung);
        barChartMonAn = findViewById(R.id.barChartMonAn);
        tvTongGiaTriThucDon = findViewById(R.id.tvTongGiaTriThucDon);
        btnQuayVe = findViewById(R.id.btnQuayVe);

        btnQuayVe.setOnClickListener(v ->{
            Toast.makeText(this, "Quay về trang chủ thành công!", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, DangNhap.class));
            finish();
        });

        hienthiThongKeNguoiDUng();

        hienThiThongKeMonAn();

        hienThiTongGiaTriThucDon();

        bottomNavigationView = findViewById(R.id.bottomNavigationQuanLy);

        bottomNavigationView.setSelectedItemId(R.id.nav_thong_ke);

        bottomNavigationView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if(id == R.id.nav_quan_ly_mon_an){
                startActivity(new Intent(this, MainActivity_quan_ly_mon_an.class));
                overridePendingTransition(0,0);
                return true;
            } else if (id == R.id.nav_quan_ly_nguoi_dung){
                startActivity(new Intent(this, MainActivity_quan_ly_nguoi_dung.class));
                overridePendingTransition(0,0);
                return true;
            }else if (id == R.id.nav_thong_ke){

                return true;
            }
            return  false;
        });
    }

    private void hienthiThongKeNguoiDUng(){
        NguoiDungDAO dao = new NguoiDungDAO(this);
        List<nguoidung> ds = dao.getAllNguoiDung();

        int admin = 0, user = 0;
        for(nguoidung nd : ds){
            if(nd.getVaiTro().equalsIgnoreCase("admin")) admin++;
            else user++;
        }

        List<PieEntry> entries = new ArrayList<>();
        entries.add(new PieEntry(admin, "Admin"));
        entries.add(new PieEntry(user, "User"));

        PieDataSet dataSet = new PieDataSet(entries, "Người dùng");
        dataSet.setColors(new int[]{
                Color.parseColor("#FF7043"),
                Color.parseColor("#4DB6AC")
        });

        PieData data = new PieData(dataSet);
        pieChartNguoiDung.setData(data);
        pieChartNguoiDung.invalidate();



    }

    private void hienThiThongKeMonAn() {
        MonAnDAO dao = new MonAnDAO(this);
        List<monan> ds = dao.getAllMonAn();

        HashMap<String, Integer> loaiMap = new HashMap<>();
        for (monan m : ds) {
            String loai = m.getLoaiMon();
            loaiMap.put(loai, loaiMap.getOrDefault(loai, 0) + 1);
        }

        List<BarEntry> entries = new ArrayList<>();
        List<String> labels = new ArrayList<>();
        int index = 0;
        for (String loai : loaiMap.keySet()) {
            entries.add(new BarEntry(index, loaiMap.get(loai)));
            labels.add(loai);
            index++;
        }

        BarDataSet dataSet = new BarDataSet(entries, "Loại món");
        dataSet.setColors(new int[]{
                Color.parseColor("#4FC3F7"),
                Color.parseColor("#81C784"),
                Color.parseColor("#FFD54F")

        });

        BarData data = new BarData(dataSet);
        barChartMonAn.setData(data);
        barChartMonAn.invalidate();
    }

    private void hienThiTongGiaTriThucDon() {
        MonAnDAO dao = new MonAnDAO(this);
        List<monan> ds = dao.getAllMonAn();

        int tong = 0;
        for (monan m : ds) {
            tong += m.getGia();
        }

        tvTongGiaTriThucDon.setText("Tổng giá trị thực đơn: " + tong + " VNĐ");
    }

}