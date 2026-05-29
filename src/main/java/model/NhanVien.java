package model;

import java.util.Date;

public class NhanVien {

    private String maNV;
    private String hoTen;
    private String soDT;
    private String diaChi;
    private String gioiTinh;
    private Date ngaySinh;
    private double luong;

    private String tenDangNhap;
    private String matKhau;
    private String vaiTro;

    // =========================
    // CONSTRUCTOR RỖNG
    // =========================
    public NhanVien() {
    }

    // =========================
    // CONSTRUCTOR ĐẦY ĐỦ
    // =========================
    public NhanVien(
            String maNV,
            String hoTen,
            String soDT,
            String diaChi,
            String gioiTinh,
            Date ngaySinh,
            double luong,
            String tenDangNhap,
            String matKhau,
            String vaiTro
    ) {

        this.maNV = maNV;
        this.hoTen = hoTen;
        this.soDT = soDT;
        this.diaChi = diaChi;
        this.gioiTinh = gioiTinh;
        this.ngaySinh = ngaySinh;
        this.luong = luong;

        this.tenDangNhap = tenDangNhap;
        this.matKhau = matKhau;
        this.vaiTro = vaiTro;
    }

    // =========================
    // GETTER & SETTER
    // =========================

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getSoDT() {
        return soDT;
    }

    public void setSoDT(String soDT) {
        this.soDT = soDT;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public Date getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(Date ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public double getLuong() {
        return luong;
    }

    public void setLuong(double luong) {
        this.luong = luong;
    }

    public String getTenDangNhap() {
        return tenDangNhap;
    }

    public void setTenDangNhap(
            String tenDangNhap
    ) {
        this.tenDangNhap = tenDangNhap;
    }

    public String getMatKhau() {
        return matKhau;
    }

    public void setMatKhau(
            String matKhau
    ) {
        this.matKhau = matKhau;
    }

    public String getVaiTro() {
        return vaiTro;
    }

    public void setVaiTro(String vaiTro) {
        this.vaiTro = vaiTro;
    }
}