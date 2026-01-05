package com.example.quanlymonan.model;

public class nguoidung {

    private  int Id;
    private String TenNguoiDung, TaiKhoan, MatKhau, Email, VaiTro;

    public nguoidung(int id, String tenNguoiDung, String taiKhoan, String matKhau, String email , String vaiTro) {
        Id = id;
        TenNguoiDung = tenNguoiDung;
        TaiKhoan = taiKhoan;
        MatKhau = matKhau;
        Email = email;
        VaiTro = vaiTro;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getTaiKhoan() {
        return TaiKhoan;
    }

    public void setTaiKhoan(String taiKhoan) {
        TaiKhoan = taiKhoan;
    }

    public String getMatKhau() {
        return MatKhau;
    }

    public void setMatKhau(String matKhau) {
        MatKhau = matKhau;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }

    public String getTenNguoiDung() {
        return TenNguoiDung;
    }

    public void setTenNguoiDung(String tenNguoiDung) {
        TenNguoiDung = tenNguoiDung;
    }

    public String getVaiTro() {
        return VaiTro;
    }

    public void setVaiTro(String vaiTro) {
        VaiTro = vaiTro;
    }
}
