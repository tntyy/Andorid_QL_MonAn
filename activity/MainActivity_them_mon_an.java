package com.example.quanlymonan.activity;

import android.Manifest;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.example.quanlymonan.R;
import com.example.quanlymonan.model.monan;
import com.example.quanlymonan.splite.MonAnDAO;
import com.google.android.material.textfield.TextInputEditText;

public class MainActivity_them_mon_an extends AppCompatActivity {

    TextInputEditText editThemTen, editThemGia, editThemLoaiMon, editThemNoiDung;
    ImageView imgThemMonAn;
    Button btnCHonHinh, btnThem, btnHuy;
    Uri imageUri;

    ActivityResultLauncher<PickVisualMediaRequest> pickMedia;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_them_mon_an);

        editThemTen = findViewById(R.id.editThemTenMonAn);
        editThemGia = findViewById(R.id.editThemGia);
        editThemLoaiMon = findViewById(R.id.editThemLoaiMonAn);
        editThemNoiDung = findViewById(R.id.editThemNoiDung);
        imgThemMonAn = findViewById(R.id.imgThemMonAn);
        btnCHonHinh = findViewById(R.id.btnChonHinh);
        btnThem = findViewById(R.id.buttonThemMAthem);
        btnHuy = findViewById(R.id.buttonThemMAHuy);

        // Khởi tạo launcher chọn ảnh
        pickMedia = registerForActivityResult(new ActivityResultContracts.PickVisualMedia(), uri -> {
            if (uri != null) {
                imageUri = uri;
                imgThemMonAn.setImageURI(uri);
            } else {
                Toast.makeText(this, "Không chọn được ảnh nào!", Toast.LENGTH_SHORT).show();
            }
        });

        btnCHonHinh.setOnClickListener(v -> {
            if (checkPermission()) {
                pickMedia.launch(new PickVisualMediaRequest.Builder()
                        .setMediaType(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE)
                        .build());
            }
        });

        btnThem.setOnClickListener(view -> {
            String ten = editThemTen.getText().toString().trim();
            String giaStr = editThemGia.getText().toString().trim();
            String loai = editThemLoaiMon.getText().toString().trim();
            String nd = editThemNoiDung.getText().toString().trim();

            if (ten.isEmpty() || giaStr.isEmpty() || loai.isEmpty() || nd.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin!", Toast.LENGTH_SHORT).show();
                return;
            }

            Double gia;

            try {
                gia = Double.parseDouble(giaStr);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Giá phải là số!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (imageUri == null) {
                Toast.makeText(this, "Vui lòng chọn hình ảnh!", Toast.LENGTH_SHORT).show();
                return;
            }

            monan mn = new monan();
            mn.setTenMon(ten);

            double giac = Double.parseDouble(giaStr);
            mn.setGia(giac); // ✅ đúng kiểu
            mn.setLoaiMon(loai);
            mn.setNoiDung(nd);
            mn.setHinhAnh(imageUri.toString());

            MonAnDAO mnDao = new MonAnDAO(this);
            mnDao.insert(mn);

            Toast.makeText(this, "Đã thêm món ăn thành công!", Toast.LENGTH_SHORT).show();
            finish();
        });

        btnHuy.setOnClickListener(view -> finish());
    }

    private boolean checkPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_MEDIA_IMAGES)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.READ_MEDIA_IMAGES}, 101);
                return false;
            }
        } else {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE)
                    != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{Manifest.permission.READ_EXTERNAL_STORAGE}, 101);
                return false;
            }
        }
        return true;
    }

    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 101 && grantResults.length > 0
                && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            btnCHonHinh.performClick();
        } else {
            Toast.makeText(this, "Ứng dụng cần quyền truy cập ảnh!", Toast.LENGTH_SHORT).show();
        }
    }
}