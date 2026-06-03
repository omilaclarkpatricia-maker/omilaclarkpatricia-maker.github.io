/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */



package DBConnection;

import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.Statement;

/**
 *
 * @author clark
 */
public class TABLE {
    public static void main(String[] args) {
        
        Connection con = null;
        Statement st = null;
        try {
            con = DBConnection.getConnection();
            st = con.createStatement();
            
            st.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS users ( id INT AUTO_INCREMENT PRIMARY KEY,Username Varchar(20),Password Varchar(20),Role Varchar(20))" 
            
            );
            
        }
        catch(Exception e){
            e.printStackTrace();
        }
        finally{
            try{
                if (con != null) con.close();
                if (st != null) st.close();
            }
            catch(Exception e){
                e.printStackTrace();
            }
        }
        
    }
    
    
}
