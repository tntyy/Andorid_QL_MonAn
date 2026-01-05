package com.example.quanlymonan.adapter;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.quanlymonan.R;
import com.example.quanlymonan.activity.DangNhap;
import com.example.quanlymonan.activity.MainActivity_quan_ly_mon_an;
import com.example.quanlymonan.activity.MainActivity_quan_ly_nguoi_dung;
import com.example.quanlymonan.model.monan;
import com.example.quanlymonan.model.nguoidung;
import com.example.quanlymonan.splite.MonAnDAO;
import com.example.quanlymonan.splite.NguoiDungDAO;
import com.google.android.material.textfield.TextInputEditText;

import java.util.List;

public class NguoiDung_Adapter extends ArrayAdapter<nguoidung> {

    private Activity context;

    private int resource;

    private List<nguoidung> objects;

    public NguoiDung_Adapter(@NonNull Activity context, int resource, @NonNull List<nguoidung> objects){
        super(context, resource, objects);
        this.context = context;
        this.resource = resource;
        this.objects = objects;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @Nullable ViewGroup parent){
        View viewItem;

        if(convertView == null){
            LayoutInflater inflater = this.context.getLayoutInflater();
            viewItem = inflater.inflate(this.resource, null);
        } else{
            viewItem = convertView;
        }

        nguoidung nd = objects.get(position);

        TextView tvTen_nguoi_dung = viewItem.findViewById(R.id.tvTenNguoiDung);
        TextView tvTaiKhoan = viewItem.findViewById(R.id.tvTenTaiKhoan);
        TextView tvMatKhau = viewItem.findViewById(R.id.tvMatKhau);
        TextView tvEmail = viewItem.findViewById(R.id.tvEmail);
        TextView tvVaiTro = viewItem.findViewById(R.id.tvVaiTro);
        ImageView imgXoa = viewItem.findViewById(R.id.imgXoaND);
        ImageView imgSua = viewItem.findViewById(R.id.imgSuaND);


        tvTen_nguoi_dung.setText(nd.getTenNguoiDung());
        tvTaiKhoan.setText(nd.getTaiKhoan());
        tvMatKhau.setText(nd.getMatKhau());
        tvEmail.setText(nd.getEmail());
        tvVaiTro.setText(nd.getVaiTro());

        imgSua.setOnClickListener(v ->{
            Dialog dialog = new Dialog(context);
            dialog.setContentView(R.layout.activity_main_sua_nguoi_dung);
            dialog.setCancelable(false);

            TextInputEditText editTextTenNDSua = dialog.findViewById(R.id.editTextTenNDSua);
            TextInputEditText editTextTenSua = dialog.findViewById(R.id.editTextTenSua);
            TextInputEditText editTextMatKhauSua = dialog.findViewById(R.id.editTextMatKhauSua);
            TextInputEditText editTextNhapLaiMatKhauSua = dialog.findViewById(R.id.editTextNhapLaiMatKhauSua);
            TextInputEditText editTextemailSua = dialog.findViewById(R.id.editTextemailSua);
            Button btnSua = dialog.findViewById(R.id.btnSuaND);
            Button btnHuy = dialog.findViewById(R.id.btnHuySuaND);

            editTextTenNDSua.setText(nd.getTenNguoiDung());
            editTextTenSua.setText(nd.getTaiKhoan());
            editTextMatKhauSua.setText(nd.getMatKhau());
            editTextNhapLaiMatKhauSua.setText(nd.getMatKhau());
            editTextemailSua.setText(nd.getEmail());

            btnSua.setOnClickListener(view -> {
                String tenNd = editTextTenNDSua.getText().toString().trim();
                String tenTK = editTextTenSua.getText().toString().trim();
                String mk = editTextMatKhauSua.getText().toString().trim();
                String nlmk = editTextNhapLaiMatKhauSua.getText().toString().trim();
                String email = editTextemailSua.getText().toString().trim();

                // Kiểm tra rỗng
                if (tenNd.isEmpty() || tenTK.isEmpty() || mk.isEmpty() || nlmk.isEmpty() || email.isEmpty()) {
                    Toast.makeText(context, "Vui lòng nhập đầy đủ thông tin!", Toast.LENGTH_SHORT).show();
                    return;
                }

                // Kiểm tra mật khẩu khớp
                if (!mk.equals(nlmk)) {
                    Toast.makeText(context, "Mật khẩu không khớp!", Toast.LENGTH_SHORT).show();
                    return;
                }

                nd.setTenNguoiDung(tenNd);
                nd.setTaiKhoan(tenTK);
                nd.setMatKhau(mk);
                nd.setMatKhau(nlmk);
                nd.setEmail(email);

                NguoiDungDAO dao = new NguoiDungDAO(context);
                dao.update(nd);

                Toast.makeText(context, "Đã cập nhật món ăn!", Toast.LENGTH_SHORT).show();
                dialog.dismiss();

                if(context instanceof MainActivity_quan_ly_nguoi_dung){
                    ((MainActivity_quan_ly_nguoi_dung) context).capNhatDanhSach();
                }



            });

            btnHuy.setOnClickListener(view -> {
                dialog.dismiss();
            });

            dialog.show();

        });


        imgXoa.setOnClickListener(v -> {
            if(nd.getVaiTro().equalsIgnoreCase("admin")){
                Toast.makeText(context, "Không thể xóa Admin!", Toast.LENGTH_SHORT).show();
                return;
            }

            androidx.appcompat.app.AlertDialog.Builder dialogXoa = new androidx.appcompat.app.AlertDialog.Builder(context);
            dialogXoa.setTitle("Thông báo");
            dialogXoa.setMessage("Bạn có muốn xóa người dùng \"" + nd.getTenNguoiDung() + "\" không?");
            dialogXoa.setCancelable(false);

            dialogXoa.setPositiveButton("Xóa", (dialogInterface, i) -> {
                NguoiDungDAO dao = new NguoiDungDAO(context);
                dao.delete(nd.getId());

                Toast.makeText(context, "Đã xóa người dùng!", Toast.LENGTH_SHORT).show();

                if (context instanceof MainActivity_quan_ly_nguoi_dung) {
                    ((MainActivity_quan_ly_nguoi_dung) context).capNhatDanhSach();
                }
            });

            dialogXoa.setNegativeButton("Hủy", (dialogInterface, i) -> dialogInterface.cancel());
            dialogXoa.show();
        });





        return viewItem;
    }

    public void update(List<nguoidung> newData){
        this.objects.clear();
        this.objects.addAll(newData);
        notifyDataSetChanged();
    }
}
