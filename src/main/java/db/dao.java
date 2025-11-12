package db;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class dao {
    private Connection connection;

    public dao() {
        connection = DataBase.getINSTANCE().getConnection();
    }

    public void savePassword(passwordModel password) {
        try {
            String sql = "INSERT INTO passwords (password,created_at) VALUES (?, ?)";
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setString(1, password.getPassword());
            pstmt.setString(2, password.getCreateAt());
            pstmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Error saving password!" + e.getMessage());
        }
    }

    public List<passwordModel> getPasswords() {
        try {
            List<passwordModel> passwords = new ArrayList<passwordModel>();
            String sql = "SELECT * FROM passwords ORDER BY created_at DESC";
            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery(sql);
            while (rs.next()) {
                passwordModel pm = new passwordModel();
                pm.setPassword(rs.getString("password"));
                pm.setCreateAt(rs.getString("created_at"));
                pm.setId(rs.getInt("id"));
                passwords.add(pm);
            }

            statement.close();
            return passwords;
        } catch (SQLException e) {
            System.out.println("Error searching for passwords");
            return null;
        }
    }

    public passwordModel getById(int id) throws SQLException {
        Statement statement = connection.createStatement();
        ResultSet rs =statement.executeQuery("SELECT * FROM passwords WHERE passwords.id =" + id);
        if (rs.next()){
            passwordModel pm =new passwordModel();
            pm.setId(rs.getInt("id"));
            pm.setPassword(rs.getString("password"));
            pm.setCreateAt(rs.getString("created_at"));
            return pm;
        }
        statement.close();
        return null;
    }
}
