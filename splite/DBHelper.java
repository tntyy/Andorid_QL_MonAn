package com.example.quanlymonan.splite;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    public static final String DB_NAME = "DLMonAn.sqlite";
    public static final int DB_VERSION = 2;

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Bảng người dùng
        String sqlNguoiDung = "CREATE TABLE IF NOT EXISTS NguoiDung(" +
                "Id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "TenNguoiDung TEXT NOT NULL ,"+
                "TaiKhoan TEXT NOT NULL UNIQUE, " +
                "MatKhau TEXT NOT NULL, " +
                "Email TEXT NOT NULL UNIQUE,"+
                "VaiTro TEXT NOT NULL)";
        db.execSQL(sqlNguoiDung);

        // ✅ Bảng ghi chú
        String sqlMonAn = "CREATE TABLE IF NOT EXISTS MonAn(" +
                "Id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "TenMon TEXT, " +
                "Gia DOUBLE, " +
                "LoaiMon TEXT, " +
                "NoiDung TEXT," +
                "HinhAnh TEXT)";
        db.execSQL(sqlMonAn);

        db.execSQL("INSERT INTO NguoiDung (TenNguoiDung, TaiKhoan, MatKhau, Email, VaiTro) VALUES ('ADMIN','admin', '123', 'admin@gmail.com', 'admin')");
        db.execSQL("INSERT INTO NguoiDung (TenNguoiDung, TaiKhoan, MatKhau, Email, VaiTro) VALUES ('Khach 1','nguoidung1', '123', 'khahc111@gmail.com', 'user')");


        db.execSQL("INSERT INTO MonAn (TenMon, Gia, LoaiMon, NoiDung, HinhAnh) VALUES ('Burger Bò Phô Mai', 55000, 'Món ăn nhanh', 'Burger bò nướng, phô mai tan chảy và rau tươi', 'burger_bo_pho_mai')");

        db.execSQL("INSERT INTO MonAn (TenMon, Gia, LoaiMon, NoiDung, HinhAnh) VALUES ('Khoai Tây Chiên', 25000, 'Món ăn nhanh', 'Khoai tây chiên giòn vàng, chấm tương cà hoặc sốt phô mai','khoai_tay_chien')");

        db.execSQL("INSERT INTO MonAn (TenMon, Gia, LoaiMon, NoiDung, HinhAnh) VALUES ('Gà Rán Giòn', 45000, 'Món ăn nhanh', 'Miếng gà rán giòn rụm, nóng hổi, vị đậm đà','ga_ran_gion')");

        db.execSQL("INSERT INTO MonAn (TenMon, Gia, LoaiMon, NoiDung, HinhAnh) VALUES ('Hotdog Xúc Xích', 30000, 'Món ăn nhanh', 'Bánh mì kẹp xúc xích với tương cà, mù tạt và rau xà lách','hotdog_xuc_xich')");

        db.execSQL("INSERT INTO MonAn (TenMon, Gia, LoaiMon, NoiDung, HinhAnh) VALUES ('Pizza Mini', 40000, 'Món ăn nhanh', 'Pizza mini phô mai và xúc xích, tiện lợi mang đi','pizza_mini')");

        db.execSQL("INSERT INTO MonAn (TenMon, Gia, LoaiMon, NoiDung, HinhAnh) VALUES ('Sandwich Trứng', 28000, 'Món ăn nhanh', 'Sandwich trứng chiên và thịt nguội, thích hợp buổi sáng','sandwich_trung')");

        db.execSQL("INSERT INTO MonAn (TenMon, Gia, LoaiMon, NoiDung, HinhAnh) VALUES ('Bánh Mì Bò Nướng', 35000, 'Món ăn nhanh', 'Bánh mì kẹp thịt bò nướng tươi ngon, kèm dưa leo và đồ chua','banh_mi_bo_nuong')");

        db.execSQL("INSERT INTO MonAn (TenMon, Gia, LoaiMon, NoiDung, HinhAnh) VALUES ('Mì Ý Sốt Bò Bằm', 50000, 'Món ăn nhanh', 'Mì Ý với sốt cà chua và thịt bò bằm chuẩn vị Âu','mi_y_sot_bo_bam')");

        db.execSQL("INSERT INTO MonAn (TenMon, Gia, LoaiMon, NoiDung, HinhAnh) VALUES ('Nugget Gà', 30000, 'Món ăn nhanh', 'Miếng nugget gà chiên giòn, chấm sốt BBQ','nugget_ga')");


        db.execSQL("INSERT INTO MonAn (TenMon, Gia, LoaiMon, NoiDung, HinhAnh) VALUES ('Trà Chanh Tươi', 20000, 'Đồ uống', 'Trà chanh tươi mát lạnh, giúp giải khát tức thì','tra_chanh_tuoi')");

        db.execSQL("INSERT INTO MonAn (TenMon, Gia, LoaiMon, NoiDung, HinhAnh) VALUES ('Coca-Cola Lon', 15000, 'Đồ uống', 'Nước ngọt có gas sảng khoái, dùng kèm món ăn nhanh','cocacola_lon')");

        db.execSQL("INSERT INTO MonAn (TenMon, Gia, LoaiMon, NoiDung, HinhAnh) VALUES ('Trà Sữa Trân Châu', 30000, 'Đồ uống', 'Trà sữa béo ngậy với trân châu dai ngon','tra_sua_tran_chau')");

        db.execSQL("INSERT INTO MonAn (TenMon, Gia, LoaiMon, NoiDung, HinhAnh) VALUES ('Nước Cam Ép', 25000, 'Đồ uống', 'Nước cam tươi nguyên chất, tốt cho sức khỏe','ep_cam')");

        db.execSQL("INSERT INTO MonAn (TenMon, Gia, LoaiMon, NoiDung, HinhAnh) VALUES ('Cà Phê Đen Đá', 20000, 'Đồ uống', 'Cà phê nguyên chất đậm đà, giúp tỉnh táo suốt ngày dài','ca_phe_den')");

        db.execSQL("INSERT INTO MonAn (TenMon, Gia, LoaiMon, NoiDung, HinhAnh) VALUES ('Kem Vanilla Cốc', 25000, 'Tráng miệng', 'Kem vani mềm mịn, vị ngọt nhẹ nhàng sau bữa ăn','kem_vanilla_coc')");

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Nếu có thay đổi cấu trúc bảng, xóa rồi tạo lại
        db.execSQL("DROP TABLE IF EXISTS NguoiDung");
        db.execSQL("DROP TABLE IF EXISTS MonAn");
        onCreate(db);
    }
}

