
package com.mycompany.lesson_interface_jdbc;

import acs2.Employee;
import java.sql.SQLException;

public class Lesson_interface_jdbc {

    public static void main(String[] args) throws SQLException, ClassNotFoundException, InstantiationException, IllegalAccessException {
        //System.out.println("Hello World!");
        Employee e1 = new Employee();
        e1.dbconn();
        e1.createEmp("Juan Dela Cruz", "30", "10000");
    }
}
