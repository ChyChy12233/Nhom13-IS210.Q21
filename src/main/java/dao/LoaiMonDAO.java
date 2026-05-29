package dao;

import model.LoaiMon;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class LoaiMonDAO {

    public static ArrayList<LoaiMon>
    getAllLoaiMon() {

        ArrayList<LoaiMon> list =
                new ArrayList<>();

        try {

            Connection conn =
                    DBConnection.getConnection();

            String sql =
                    "SELECT * FROM LOAIMON";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ResultSet rs =
                    ps.executeQuery();

            while(rs.next()) {

                list.add(

                        new LoaiMon(

                                rs.getString("MaLoai"),

                                rs.getString("TenLoai"),

                                rs.getString("GhiChu")
                        )
                );
            }

        } catch(Exception e) {

            e.printStackTrace();
        }

        return list;
    }
}