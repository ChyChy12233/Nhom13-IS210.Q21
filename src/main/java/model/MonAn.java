package model;

public class MonAn {

    private String maMon;

    private String tenMon;

    private String maLoai;

    private String tenLoai;

    private double donGia;

    private String donViTinh;

    private String trangThai;

    private String hinhAnh;

    private String moTa;

    public MonAn() {
    }

    public MonAn(
            String maMon,
            String tenMon,
            String maLoai,
            String tenLoai,
            double donGia,
            String donViTinh,
            String trangThai,
            String hinhAnh,
            String moTa
    ) {

        this.maMon = maMon;
        this.tenMon = tenMon;
        this.maLoai = maLoai;
        this.tenLoai = tenLoai;
        this.donGia = donGia;
        this.donViTinh = donViTinh;
        this.trangThai = trangThai;
        this.hinhAnh = hinhAnh;
        this.moTa = moTa;
    }

    public String getMaMon() {
        return maMon;
    }

    public void setMaMon(String maMon) {
        this.maMon = maMon;
    }

    public String getTenMon() {
        return tenMon;
    }

    public void setTenMon(String tenMon) {
        this.tenMon = tenMon;
    }

    public String getMaLoai() {
        return maLoai;
    }

    public void setMaLoai(String maLoai) {
        this.maLoai = maLoai;
    }

    public String getTenLoai() {
        return tenLoai;
    }

    public void setTenLoai(String tenLoai) {
        this.tenLoai = tenLoai;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public String getDonViTinh() {
        return donViTinh;
    }

    public void setDonViTinh(String donViTinh) {
        this.donViTinh = donViTinh;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public String getHinhAnh() {
        return hinhAnh;
    }

    public void setHinhAnh(String hinhAnh) {
        this.hinhAnh = hinhAnh;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }
}