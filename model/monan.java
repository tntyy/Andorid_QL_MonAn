package com.example.quanlymonan.model;

public class monan {

    private  int Id;
    private String TenMon;

    private Double Gia;

    private String LoaiMon;

    private String NoiDung;

    private String HinhAnh;
    public monan() {
    }

    public monan(int id,String tenMon, Double gia, String loaiMon, String noiDung, String hinhAnh) {
        Id = id;
        TenMon = tenMon;
        Gia = gia;
        LoaiMon = loaiMon;
        NoiDung = noiDung;
        HinhAnh = hinhAnh;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getNoiDung() {
        return NoiDung;
    }

    public void setNoiDung(String noiDung) {
        NoiDung = noiDung;
    }

    public String getLoaiMon() {
        return LoaiMon;
    }

    public void setLoaiMon(String loaiMon) {
        LoaiMon = loaiMon;
    }

    public String getTenMon() {
        return TenMon;
    }

    public void setTenMon(String tenMon) {
        TenMon = tenMon;
    }

    public double getGia() {
        return Gia;
    }

    public void setGia(double gia) {
        Gia = gia;
    }

    public String getHinhAnh() {
        return HinhAnh;
    }

    public void setHinhAnh(String hinhAnh) {
        HinhAnh = hinhAnh;
    }
}
