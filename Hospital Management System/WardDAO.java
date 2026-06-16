package dao;
import util.DBConnection;
import java.sql.*;

public class WardDAO {

    public static boolean checkCapacity(int wardId) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT capacity FROM ward WHERE ward_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, wardId);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("capacity") > 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public static void reduceCapacity(int wardId) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "UPDATE ward SET capacity = capacity - 1 WHERE ward_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, wardId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}