package acs2;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Employee implements DBOperations{
     
    String dbuname="root"; 
    String dbpass="";
    Connection con;
    Statement stmt;
            
    public void dbconn() throws SQLException, ClassNotFoundException, InstantiationException, IllegalAccessException
    {
        Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
        this.con = DriverManager.getConnection(
                         "jdbc:mysql://localhost:3306/db_feb17?zeroDateTimeBehavior=CONVERT_TO_NULL",
                         this.dbuname,
                         this.dbpass);
    }        
    
    @Override
    public void createEmp(String name, String age, String salary) {
        try {
            this.stmt = this.con.createStatement();
            int success= this.stmt.executeUpdate("INSERT INTO `tbl_employee` ( `name`, `age`, `salary`, `isactive`) VALUES ('"+ name +"', '"+ age +"', '"+ salary +"', '1');");
            if(success > 0)
            {
               System.out.println("New employee added!");
            }
            else 
            {
              System.out.println("Create failed!");
            }
                
        } catch (SQLException ex) {
            Logger.getLogger(Employee.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    
    @Override
    public void updateEmp(int id, String name, String age, String salary) {
      
    }
    @Override
    public void showEmp(int id) {
       
    }
    @Override
    public void deleteEmp(int id) {
       
    }
}
