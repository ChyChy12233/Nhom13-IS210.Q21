package dao;

import model.NhanVien;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.sql.*;
import java.util.ArrayList;

public class NhanVienDAO {

  public static ArrayList<NhanVien> getAllNhanVien(){

        ArrayList<NhanVien> list =
                new ArrayList<>();

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM NHANVIEN";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                NhanVien nv =
                        new NhanVien(
                                rs.getString("MaNV"),
                                rs.getString("HoTen"),
                                rs.getString("SoDT"),
                                rs.getString("DiaChi"),
                                rs.getString("GioiTinh"),
                                rs.getDate("NgaySinh"),
                                rs.getDouble("Luong"),
                                rs.getString("TenDangNhap"),
                                rs.getString("MatKhau"),
                                rs.getString("VaiTro")
                        );

                list.add(nv);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // =========================
    // THÊM NHÂN VIÊN
    // =========================
    public boolean insertNhanVien(
            NhanVien nv
    ) {

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    "INSERT INTO NHANVIEN " +
                    "VALUES (?,?,?,?,?,?,?,?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, nv.getMaNV());
            ps.setString(2, nv.getHoTen());
            ps.setString(3, nv.getSoDT());
            ps.setString(4, nv.getDiaChi());
            ps.setString(5, nv.getGioiTinh());
            ps.setDate(
                    6,
                    new java.sql.Date(
                            nv.getNgaySinh().getTime()
                    )
            );
            ps.setDouble(7, nv.getLuong());
            ps.setString(8, nv.getTenDangNhap());
            ps.setString(9, nv.getMatKhau());
            ps.setString(10, nv.getVaiTro());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
public static boolean deleteNhanVien(
        String maNV
) {

    try {

        Connection conn =
                DBConnection.getConnection();

        String sql =
                "DELETE FROM NHANVIEN WHERE MaNV = ?";

        PreparedStatement ps =
                conn.prepareStatement(sql);

        ps.setString(1, maNV);

        return ps.executeUpdate() > 0;

    } catch(Exception e) {

        e.printStackTrace();
    }

    return false;
}
    // =========================
    // SỬA NHÂN VIÊN
    // =========================
   public static boolean updateNhanVien(
            NhanVien nv
    ) {

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    "UPDATE NHANVIEN " +
                    "SET HoTen=?, " +
                    "SoDT=?, " +
                    "DiaChi=?, " +
                    "GioiTinh=?, " +
                    "NgaySinh=?, " +
                    "Luong=?, " +
                    "TenDangNhap=?, " +
                    "MatKhau=?, " +
                    "VaiTro=? " +
                    "WHERE MaNV=?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, nv.getHoTen());
            ps.setString(2, nv.getSoDT());
            ps.setString(3, nv.getDiaChi());
            ps.setString(4, nv.getGioiTinh());

            ps.setDate(
                    5,
                    new java.sql.Date(
                            nv.getNgaySinh().getTime()
                    )
            );

            ps.setDouble(6, nv.getLuong());
            ps.setString(7, nv.getTenDangNhap());
            ps.setString(8, nv.getMatKhau());
            ps.setString(9, nv.getVaiTro());

            ps.setString(10, nv.getMaNV());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // =========================
    // XÓA NHÂN VIÊN
    // =========================
  
    // =========================
    // TÌM NHÂN VIÊN THEO TÊN
    // =========================
    public ArrayList<NhanVien>
    searchNhanVien(
            String keyword
    ) {

        ArrayList<NhanVien> list =
                new ArrayList<>();

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * " +
                    "FROM NHANVIEN " +
                    "WHERE LOWER(HoTen) " +
                    "LIKE ?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(
                    1,
                    "%" + keyword.toLowerCase() + "%"
            );

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                NhanVien nv =
                        new NhanVien(
                                rs.getString("MaNV"),
                                rs.getString("HoTen"),
                                rs.getString("SoDT"),
                                rs.getString("DiaChi"),
                                rs.getString("GioiTinh"),
                                rs.getDate("NgaySinh"),
                                rs.getDouble("Luong"),
                                rs.getString("TenDangNhap"),
                                rs.getString("MatKhau"),
                                rs.getString("VaiTro")
                        );

                list.add(nv);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}