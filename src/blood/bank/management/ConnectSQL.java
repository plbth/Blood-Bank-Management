/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package blood.bank.management;

/**
 *
 * @author plbth
 */
import net.proteanit.sql.DbUtils;
import javax.swing.*;
import java.sql.*;

public class ConnectSQL {

    static final String connectionUrl
            = "jdbc:sqlserver://localhost:1433;"
            + "databaseName=BloodDonation;"
            + "user=admin; password= FujiCaWa01062004;"
            + "encrypt=true; trustServerCertificate=true;";

    public static void closeConnect(Connection con) {
        if (con != null) {
            try {
                con.close();
            } catch (SQLException e) {
                System.out.println("Error closing connection");
                e.printStackTrace();
            }
        }
    }
    
    public static Connection ConnectDB(){
        try {
            Connection con = DriverManager.getConnection(connectionUrl);
            //JOptionPane.showMessageDialog(null, "Connected to Database");
            return con;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);
            return null;
        }
    }

    public static void showQuery(String query, JTable resultTable) {
        Connection con = null;
        PreparedStatement stmt;
        ResultSet rs;
        try {
            con = DriverManager.getConnection(connectionUrl);
            stmt = con.prepareStatement(query);
            rs = stmt.executeQuery();
            if (rs.wasNull() ) {
                JOptionPane.showMessageDialog(
                        null,
                        "There aren't any query in this text field. Please retry and input query again!",
                        "Message",
                        JOptionPane.WARNING_MESSAGE);
       
            } else {
                resultTable.setModel(DbUtils.resultSetToTableModel(rs));
                JOptionPane.showMessageDialog(
                        null,
                        "Run query successfully!",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    null, "The database return error: "
                    + e.toString(), "Error", JOptionPane.WARNING_MESSAGE);
            e.printStackTrace();
        } finally {
            closeConnect(con);
        }
    }
}
