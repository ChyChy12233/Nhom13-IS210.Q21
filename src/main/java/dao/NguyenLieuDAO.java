package dao;

import model.NguyenLieu;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;

public class NguyenLieuDAO {

    public static ArrayList<NguyenLieu>
    getAllNguyenLieu() {

        ArrayList<NguyenLieu> ds =
                new ArrayList<>();

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM NGUYENLIEU";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()) {

                ds.add(

                    new NguyenLieu(

                        rs.getString("MaNL"),

                        rs.getString("TenNL"),

                        rs.getString("DonViTinh"),

                        rs.getDouble("SoLuongTon")
                    )
                );
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return ds;
    }

    public static boolean insertNguyenLieu(
            NguyenLieu nl
    ) {

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    "INSERT INTO NGUYENLIEU VALUES(?,?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(
                    1,
                    nl.getMaNL()
            );

            ps.setString(
                    2,
                    nl.getTenNL()
            );

            ps.setString(
                    3,
                    nl.getDonViTinh()
            );

            ps.setDouble(
                    4,
                    nl.getSoLuongTon()
            );

            return ps.executeUpdate() > 0;

        } catch(Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    public static boolean updateNguyenLieu(
            NguyenLieu nl
    ) {

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    "UPDATE NGUYENLIEU " +
                    "SET TenNL=?, DonViTinh=?, SoLuongTon=? " +
                    "WHERE MaNL=?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(
                    1,
                    nl.getTenNL()
            );

            ps.setString(
                    2,
                    nl.getDonViTinh()
            );

            ps.setDouble(
                    3,
                    nl.getSoLuongTon()
            );

            ps.setString(
                    4,
                    nl.getMaNL()
            );

            return ps.executeUpdate() > 0;

        } catch(Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    public static boolean deleteNguyenLieu(
            String maNL
    ) {

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    "DELETE FROM NGUYENLIEU " +
                    "WHERE MaNL=?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, maNL);

            return ps.executeUpdate() > 0;

        } catch(Exception e) {

            e.printStackTrace();
        }

        return false;
    }
}
