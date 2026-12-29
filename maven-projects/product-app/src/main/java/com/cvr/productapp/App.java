package com.cvr.productapp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) 
    {
        String url="jdbc:mysql://localhost:3306/product_db";
        String username="root";
        String pass="chandu@1602";
        Product p=new Product(1,"Laptop",99999);

        try(Connection con=getConnection(url,username,pass)){
            save(p,con);
            List<Product> products=findAll(con);
            products.forEach(System.out::println);
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    public static Connection getConnection(String url,String user,String pass)throws SQLException{
        
        return DriverManager.getConnection(url,user,pass);
    }
    
    public static void save(Product p, Connection con) throws SQLException {

        Statement st = con.createStatement();

        String sql = "INSERT INTO products VALUES ("
                + p.getId() + ", '"
                + p.getName() + "', "
                + p.getPrice() + ")";

        st.executeUpdate(sql);

        System.out.println("1 Product saved successfully!");

        st.close();
    }
    public static List<Product> findAll(Connection con) throws SQLException {

    List<Product> products = new ArrayList<>();

    String sql = "SELECT * FROM products";

    try (PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Product p = new Product(
                    rs.getInt("pid"),
                    rs.getString("pname"),
                    rs.getDouble("price")
                );

                products.add(p);
            }
        }

        return products;
    }
}
