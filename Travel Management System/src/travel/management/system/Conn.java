
package travel.management.system;

import java.sql.*;  

public class Conn{
    Connection c;
    Statement s;
    public Conn(){  
        try{  
            Class.forName("com.mysql.cj.jdbc.Driver");  
            c =DriverManager.getConnection("jdbc:mysql:///travel_management_system","root","768728%Me"); 
            
            s =c.createStatement();  
            
           
        }
        catch(Exception e){ 
            e.printStackTrace();
        }  
    }  
}  