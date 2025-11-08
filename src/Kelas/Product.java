/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Kelas;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.SQLException;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

/**
 *
 * @author sitin
 */
public class Product extends koneksi{
    private int productid;
    private String productName;
    private int productCategory;
    private String productDescription;
    private int productPrice;
    private Connection koneksi;
    private PreparedStatement ps;
    private Statement st;
    private ResultSet rs;
    private String query;
    
    public Product() {
        koneksi = super.configDb();
    }

    public int getProductid() {
        return productid;
    }

    public void setProductid(int productid) {
        this.productid = productid;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public int getProductCategory() {
        return productCategory;
    }

    public void setProductCategory(int productCategory) {
        this.productCategory = productCategory;
    }

    public String getProductDescription() {
        return productDescription;
    }

    public void setProductDescription(String productDescription) {
        this.productDescription = productDescription;
    }

    public int getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(int productPrice) {
        this.productPrice = productPrice;
    }




     public void TambahProduct() {
        query  = "INSERT INTO product VALUES(?,?,?,?,?)";
        try {
            ps = koneksi.prepareStatement(query);
            ps.setInt(1, productid);
            ps.setString(2, productName);
            ps.setInt(3, productCategory);
            ps.setString(4, productDescription);
            ps.setInt(5 , productPrice);
            ps.executeUpdate();
            ps.close();
            JOptionPane.showMessageDialog(null, "Data Berhasil di tambah!");
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Data Gagal di tambah!" +sQLException.getMessage());
        }

    }
      public void ubahProduct() {
            query = "UPDATE product set productName=?,productCategory=?,productDescription=?,productPrice=? WHERE productId =?";
            try {
                ps = koneksi.prepareStatement(query);
                ps.setString(1, productName);
                ps.setInt(2, productCategory);
                ps.setString(3, productDescription);
                ps.setInt(4, productPrice);
                ps.setInt(5, productid);

                ps.executeUpdate();
                ps.close();
                JOptionPane.showMessageDialog(null, "Data Berhasil di ubah!");
            } catch (SQLException sQLException) {
                JOptionPane.showMessageDialog(null, "Data Gagal di ubah!" + sQLException.getMessage());
                

            }
        }

    

    public void Hapus() {
        query = "DELETE FROM product WHERE productName = ?";
        try {
            ps = koneksi.prepareStatement(query);
            ps.setString(1, productName);

            ps.executeUpdate();
            ps.close();
            JOptionPane.showMessageDialog(null, "Data Berhasil di hapus!");
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Data Gagal di hapus!" + sQLException.getMessage());
        }
    }

    public ResultSet tampilProduct() {
       query = "SELECT product.productId, product.productName, category.categoryId, "
               + "product.productDescription, product.productPrice "
               + "FROM product JOIN category ON product.productCategory = category.categoryId";

    try {
        st = koneksi.createStatement();
        rs = st.executeQuery(query);
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Data Gagal di Tampilkan: " + e.getMessage());
    }
    return rs;
}

}

  

