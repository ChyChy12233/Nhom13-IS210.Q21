package model;

public class NguyenLieu {

    private String maNL;

    private String tenNL;

    private String donViTinh;

    private double soLuongTon;

    public NguyenLieu(
            String maNL,
            String tenNL,
            String donViTinh,
            double soLuongTon
    ) {

        this.maNL = maNL;
        this.tenNL = tenNL;
        this.donViTinh = donViTinh;
        this.soLuongTon = soLuongTon;
    }

    public String getMaNL() {
        return maNL;
    }

    public void setMaNL(String maNL) {
        this.maNL = maNL;
    }

    public String getTenNL() {
        return tenNL;
    }

    public void setTenNL(String tenNL) {
        this.tenNL = tenNL;
    }

    public String getDonViTinh() {
        return donViTinh;
    }

    public void setDonViTinh(String donViTinh) {
        this.donViTinh = donViTinh;
    }

    public double getSoLuongTon() {
        return soLuongTon;
    }

    public void setSoLuongTon(
            double soLuongTon
    ) {

        this.soLuongTon = soLuongTon;
    }
}