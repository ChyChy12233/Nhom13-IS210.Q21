package dao;

import model.MonAn;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class MonAnDAO {

    // =========================================

    public static ArrayList<MonAn>
    getAllMonAn() {

        ArrayList<MonAn> list =
                new ArrayList<>();

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    """
                    SELECT
                    M.*,
                    L.TenLoai

                    FROM MONAN M

                    JOIN LOAIMON L
                    ON M.MaLoai = L.MaLoai
                    """;

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()) {

                list.add(

                        new MonAn(

                                rs.getString("MaMon"),

                                rs.getString("TenMon"),

                                rs.getString("MaLoai"),

                                rs.getString("TenLoai"),

                                rs.getDouble("DonGia"),

                                rs.getString("DonViTinh"),

                                rs.getString("TrangThai"),

                                rs.getString("HinhAnh"),

                                rs.getString("MoTa")
                        )
                );
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return list;
    }

    // =========================================

    public static boolean insertMonAn(
            MonAn ma
    ) {

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    """
                    INSERT INTO MONAN
                    VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                    """;

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, ma.getMaMon());

            ps.setString(2, ma.getTenMon());

            ps.setString(3, ma.getMaLoai());

            ps.setDouble(4, ma.getDonGia());

            ps.setString(5, ma.getDonViTinh());

            ps.setString(6, ma.getTrangThai());

            ps.setString(7, ma.getHinhAnh());

            ps.setString(8, ma.getMoTa());

            return ps.executeUpdate() > 0;

        } catch(Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // =========================================

    public static boolean deleteMonAn(
            String maMon
    ) {

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    """
                    DELETE FROM MONAN
                    WHERE MaMon = ?
                    """;

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, maMon);

            return ps.executeUpdate() > 0;

        } catch(Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    // =========================================

    public static boolean updateMonAn(
            MonAn ma
    ) {

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    """
                    UPDATE MONAN
                    SET
                    TenMon = ?,
                    MaLoai = ?,
                    DonGia = ?,
                    DonViTinh = ?,
                    TrangThai = ?,
                    HinhAnh = ?,
                    MoTa = ?
                    WHERE MaMon = ?
                    """;

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, ma.getTenMon());

            ps.setString(2, ma.getMaLoai());

            ps.setDouble(3, ma.getDonGia());

            ps.setString(4, ma.getDonViTinh());

            ps.setString(5, ma.getTrangThai());

            ps.setString(6, ma.getHinhAnh());

            ps.setString(7, ma.getMoTa());

            ps.setString(8, ma.getMaMon());

            return ps.executeUpdate() > 0;

        } catch(Exception e) {

            e.printStackTrace();
        }

        return false;
    }
    public static String taoMaMonMoi() {

    try {

        Connection conn =
                DBConnection.getConnection();

        String sql =
                """
                SELECT MAX(MaMon) AS MAX_MA
                FROM MONAN
                """;

        PreparedStatement ps =
                conn.prepareStatement(sql);

        ResultSet rs =
                ps.executeQuery();

        if(rs.next()) {

            String maCu =
                    rs.getString("MAX_MA");

            if(maCu == null) {

                return "MA01";
            }

            int so = Integer.parseInt(
                    maCu.substring(2)
            );

            so++;

            return String.format(
                    "MA%02d",
                    so
            );
        }

    } catch(Exception e) {

        e.printStackTrace();
    }

    return "MA01";
}
}