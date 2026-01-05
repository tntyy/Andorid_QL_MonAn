package com.example.quanlymonan.adapter;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.quanlymonan.R;
import com.example.quanlymonan.activity.MainActivity_dat_mon_an;
import com.example.quanlymonan.activity.MainActivity_quan_ly_mon_an;
import com.example.quanlymonan.model.monan;
import com.example.quanlymonan.splite.MonAnDAO;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

public class MonAn_Adapter extends ArrayAdapter<monan> {

    private Activity context;
    private int resource;

    private List<monan> objects;

    private MonAnCheckListener listener;

    private List<Boolean> checkdStates;

    public MonAn_Adapter(@NonNull Activity context, int resource, @NonNull List<monan> objects, MonAnCheckListener listener) {
        super(context, resource, objects);
        this.context = context;
        this.resource = resource;
        this.objects = objects;
        this.listener = listener;

        checkdStates = new ArrayList<>();
        for(int i =0; i <  objects.size(); i++){
            checkdStates.add(false);
        }
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent){

        View viewItem;

        if (convertView == null) {
            LayoutInflater inflater = this.context.getLayoutInflater();
            viewItem = inflater.inflate(this.resource, null);
        } else {
            viewItem = convertView;
        }

        monan mn =objects.get(position);

        TextView tvTen = viewItem.findViewById(R.id.tvTenMon);
        TextView tvGia = viewItem.findViewById(R.id.tvGiaMon);
        TextView tvnd = viewItem.findViewById(R.id.tvNoiDung);
        ImageView img = viewItem.findViewById(R.id.imgMonAn);
        Button nut = viewItem.findViewById(R.id.btnDatMon);
        CheckBox checkBox =  viewItem.findViewById(R.id.cbChonMon);
        ImageView imgsua = viewItem.findViewById(R.id.imgSua);
        ImageView imgxoa = viewItem.findViewById(R.id.imgXoa);

        tvTen.setText(mn.getTenMon());
        tvGia.setText("Giá: " + mn.getGia() + "VND");
        tvnd.setText(mn.getNoiDung());

        String hinhAnh = mn.getHinhAnh();

        if (hinhAnh != null && !hinhAnh.isEmpty()) {
            Uri uri = Uri.parse(hinhAnh);

            // Nếu là ảnh từ thư viện (content:// hoặc file://)
            if (hinhAnh.startsWith("content://") || hinhAnh.startsWith("file://")) {
                try {
                    img.setImageURI(uri);
                } catch (Exception e) {
                    img.setImageResource(R.drawable.logo1); // fallback nếu lỗi
                }
            } else {
                // Nếu là tên ảnh trong drawable
                int imageResId = context.getResources().getIdentifier(
                        hinhAnh, "drawable", context.getPackageName());
                if (imageResId != 0) {
                    img.setImageResource(imageResId);
                } else {
                    img.setImageResource(R.drawable.logo1);
                }
            }
        } else {
            img.setImageResource(R.drawable.logo1); // ảnh mặc định nếu không có gì
        }

        if(checkBox != null){
            checkBox.setOnCheckedChangeListener(null);
            if (position < checkdStates.size()) {
                checkBox.setChecked(checkdStates.get(position));
            } else {
                checkBox.setChecked(false);
            }

            checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if(listener != null){
                    listener.onMonChecked(mn, isChecked);
                }
            });
        }




        if(nut != null){
            nut.setOnClickListener(v -> {
                Intent intent = new Intent(context, MainActivity_dat_mon_an.class);
                intent.putExtra("Tên món", mn.getTenMon());
                intent.putExtra("Giá món", mn.getGia());
                intent.putExtra("Nội dung", mn.getNoiDung());

                context.startActivity(intent);
            });
        }



        if(imgsua != null){
            imgsua.setOnClickListener(v -> {
                Dialog dialog = new Dialog(context);
                dialog.setContentView(R.layout.activity_main_sua_mon_an);
                dialog.setCancelable(false);

                TextInputEditText editSuaTen = dialog.findViewById(R.id.editSuaTenMonAn);
                TextInputEditText editSuaGia = dialog.findViewById(R.id.editSuaGia);
                TextInputEditText editSuaLoai = dialog.findViewById(R.id.editSuaLoaiMonAn);
                TextInputEditText editSuaND = dialog.findViewById(R.id.editSuaNoiDung);
                ImageView imgSuaAnh = dialog.findViewById(R.id.imgSuaMonAn);
                Button btnChonHinh = dialog.findViewById(R.id.btnSuaChonHinh);
                Button btnSua = dialog.findViewById(R.id.buttonSuaMAthem);
                Button btnHuy = dialog.findViewById(R.id.buttonSuaMAHuy);

                editSuaTen.setText(mn.getTenMon());
                editSuaGia.setText(String.valueOf(mn.getGia()));
                editSuaLoai.setText(mn.getLoaiMon());
                editSuaND.setText(mn.getNoiDung());
                final Uri[] imageUriSua = {null};

                // Hiển thị ảnh cũ
                String hinhAnhSua = mn.getHinhAnh();
                if (hinhAnhSua != null && !hinhAnhSua.isEmpty()) {
                    Uri uri = Uri.parse(hinhAnhSua);
                    if (hinhAnhSua.startsWith("content://") || hinhAnhSua.startsWith("file://")) {
                        try {
                            imgSuaAnh.setImageURI(uri);
                        } catch (Exception e) {
                            imgSuaAnh.setImageResource(R.drawable.logo1);
                        }
                    } else {
                        int imageResId = context.getResources().getIdentifier(
                                hinhAnhSua, "drawable", context.getPackageName());
                        if (imageResId != 0) {
                            imgSuaAnh.setImageResource(imageResId);
                        } else {
                            imgSuaAnh.setImageResource(R.drawable.logo1);
                        }
                    }
                } else {
                    imgSuaAnh.setImageResource(R.drawable.logo1);
                }

                // Chọn ảnh mới
                btnChonHinh.setOnClickListener(v1 -> {
                    Intent intent = new Intent(Intent.ACTION_PICK);
                    intent.setType("image/*");
                    ((Activity) context).startActivityForResult(intent, 1001);

                    // Gợi ý: bạn cần xử lý kết quả trong Activity cha (MainActivity_quan_ly_mon_an)
                    // và truyền lại Uri ảnh mới vào Adapter nếu muốn cập nhật ngay
                    Toast.makeText(context, "Chức năng chọn ảnh cần xử lý trong Activity!", Toast.LENGTH_SHORT).show();
                });




                btnSua.setOnClickListener(view ->{
                    String ten = editSuaTen.getText().toString().trim();
                    String giaStr = editSuaGia.getText().toString().trim();
                    String loai = editSuaLoai.getText().toString().trim();
                    String nd = editSuaND.getText().toString().trim();

                    if (ten.isEmpty() || giaStr.isEmpty() || loai.isEmpty() || nd.isEmpty()) {
                        Toast.makeText(context, "Vui lòng nhập đầy đủ thông tin!", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    double gia;
                    try {
                        gia = Double.parseDouble(giaStr);
                    } catch (NumberFormatException e) {
                        Toast.makeText(context, "Giá phải là số!", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    mn.setTenMon(ten);
                    mn.setGia(gia);
                    mn.setLoaiMon(loai);
                    mn.setNoiDung(nd);

                    if (imageUriSua[0] != null) {
                        mn.setHinhAnh(imageUriSua[0].toString());
                    }

                    com.example.quanlymonan.splite.MonAnDAO dao = new com.example.quanlymonan.splite.MonAnDAO(context);
                    dao.updata(mn);

                    Toast.makeText(context, "Đã cập nhật món ăn!", Toast.LENGTH_SHORT).show();
                    dialog.dismiss();

                    if (context instanceof MainActivity_quan_ly_mon_an) {
                        ((MainActivity_quan_ly_mon_an) context).capNhatDanhSach();
                    }

                });

                btnHuy.setOnClickListener(view -> {
                    dialog.dismiss();
                });

                dialog.show();

            });
        }

        if(imgxoa != null){
            imgxoa.setOnClickListener(v -> {
                androidx.appcompat.app.AlertDialog.Builder dialogXoa = new androidx.appcompat.app.AlertDialog.Builder(context);
                dialogXoa.setTitle("Thông báo");
                dialogXoa.setMessage("Bạn có muốn xóa món ăn \"" + mn.getTenMon() + "\" không?");
                dialogXoa.setCancelable(false);

                dialogXoa.setPositiveButton("Xóa", (dialogInterface, i) -> {
                    MonAnDAO dao = new MonAnDAO(context);
                    dao.delete(mn.getId());

                    Toast.makeText(context, "Đã xóa món ăn!", Toast.LENGTH_SHORT).show();

                    if (context instanceof MainActivity_quan_ly_mon_an) {
                        ((MainActivity_quan_ly_mon_an) context).capNhatDanhSach();
                    }
                });

                dialogXoa.setNegativeButton("Hủy", (dialogInterface, i) -> dialogInterface.cancel());
                dialogXoa.show();
            });
        }

        return viewItem;
    }

    public interface MonAnCheckListener {
        void onMonChecked(monan mon, boolean isChecked);
    }

    public void clearSelections(){
        for (int i = 0; i < checkdStates.size(); i++){
            checkdStates.set(i, false);
        }
    }

    public void updata(List<monan> newData){
        this.objects.clear();
        this.objects.addAll(newData);

        checkdStates.clear();;
        for(int i =0; i< newData.size(); i++){
            checkdStates.add(false);
        }
        notifyDataSetChanged();
    }

}
