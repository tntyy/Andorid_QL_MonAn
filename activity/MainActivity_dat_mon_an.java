package com.example.quanlymonan.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.example.quanlymonan.R;
import com.example.quanlymonan.adapter.MonAn_Adapter;
import com.example.quanlymonan.model.monan;
import com.example.quanlymonan.splite.MonAnDAO;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class MainActivity_dat_mon_an extends AppCompatActivity {

    ListView listView;

    List<monan> listMonAn;

    MonAn_Adapter adapterMonAn;

    MonAnDAO monAnDAO;

    BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_dat_mon_an);

        List<monan> danhSachDaChon = new ArrayList<>();
        AtomicReference<Double> tongTien = new AtomicReference<>(0.0);


        listView = findViewById(R.id.listMonAn);
        monAnDAO = new MonAnDAO(this);
        listMonAn = new ArrayList<>();
        adapterMonAn = new MonAn_Adapter(this, R.layout.item_mon_an, listMonAn, (mon, isChecked) -> {
            if (isChecked) {
                danhSachDaChon.add(mon);
                tongTien.set(tongTien.get() + mon.getGia());
            } else {
                danhSachDaChon.remove(mon);
                tongTien.set(tongTien.get() - mon.getGia());
            }

            TextView tvTongTien = findViewById(R.id.tvTongTien);
            tvTongTien.setText(String.format("%.0f VNĐ", tongTien.get()));
        });
        Button btnTnhTien = findViewById(R.id.btnTnhTien);
        btnTnhTien.setOnClickListener(v -> {
            if (danhSachDaChon.isEmpty()) {
                Toast.makeText(this, "Bạn chưa chọn món nào!", Toast.LENGTH_SHORT).show();
            } else {
                // Xử lý đơn hàng hoặc chuyển sang màn hình xác nhận
                androidx.appcompat.app.AlertDialog.Builder dialogTinhTien = new androidx.appcompat.app.AlertDialog.Builder(this);
                dialogTinhTien.setTitle("Xác nhận đơn hàng");
                dialogTinhTien.setMessage("Bạn có chắc muốn đặt các món đã chọn với tổng tiền là " + String.format("%.0f VNĐ", tongTien.get()) + "?");
                dialogTinhTien.setCancelable(false);

                dialogTinhTien.setPositiveButton("Đồng ý", (dialogInterface, i) -> {
                    Toast.makeText(this, "Đã đặt món! Tổng tiền: " + String.format("%.0f VNĐ", tongTien.get()), Toast.LENGTH_LONG).show();

                    danhSachDaChon.clear();
                    tongTien.set(0.0);

                    List<monan> dsmoi = monAnDAO.getAllMonAn();
                    adapterMonAn.updata(dsmoi);

                    TextView tvTongTien = findViewById(R.id.tvTongTien);
                    tvTongTien.setText("0 VNĐ");
                });

                dialogTinhTien.setNegativeButton("Hủy", (dialogInterface, i) -> dialogInterface.cancel());

                dialogTinhTien.show();

            }
        });
        listView.setAdapter(adapterMonAn);
        setListViewHeightBasedOnChildren(listView);


        bottomNavigationView = findViewById(R.id.bottomNavigation);

        bottomNavigationView.setSelectedItemId(R.id.nav_dat_mon);



        capNhatDanhSach();

        bottomNavigationView.setOnItemSelectedListener(item ->{
            int id = item.getItemId();

            if(id == R.id.nav_trang_chu){
                startActivity(new Intent(this, trang_chu.class));
                overridePendingTransition(0, 0);
                return true;
            }else if (id == R.id.nav_all_mon) {
                startActivity(new Intent(this, MainActivity_tat_ca_mon_an.class));
                return true;
            } else if (id == R.id.nav_dat_mon) {
                return true;
            } else if (id == R.id.nav_quan_ly) {
                startActivity(new Intent(this, MainActivity_quan_ly.class));
                overridePendingTransition(0, 0);
                return true;
            }

            return false;
        });
    }

    private void loatData() {
        List<monan> ds = monAnDAO.getAllMonAn();
        if (ds == null) ds = new ArrayList<>();

        listMonAn.clear();
        listMonAn.addAll(ds);
        adapterMonAn.notifyDataSetChanged();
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
        setListViewHeightBasedOnChildren(listView);


    }
    public static void setListViewHeightBasedOnChildren(ListView listView) {
        MonAn_Adapter adapter = (MonAn_Adapter) listView.getAdapter();
        if (adapter == null) return;

        int totalHeight = 0;
        for (int i = 0; i < adapter.getCount(); i++) {
            View listItem = adapter.getView(i, null, listView);
            listItem.measure(
                    View.MeasureSpec.makeMeasureSpec(listView.getWidth(), View.MeasureSpec.UNSPECIFIED),
                    View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED));
            totalHeight += listItem.getMeasuredHeight();
        }

        ViewGroup.LayoutParams params = listView.getLayoutParams();
        params.height = totalHeight + (listView.getDividerHeight() * (adapter.getCount() - 1));
        listView.setLayoutParams(params);
        listView.requestLayout();
    }

}