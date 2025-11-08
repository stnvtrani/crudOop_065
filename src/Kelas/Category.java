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
public class Category extends koneksi{
    private int CategoryId;
    private String categoryName;
    private Connection koneksi;
    private PreparedStatement ps;
    private Statement st;
    private ResultSet rs;
    private String query;
    
    
    public Category(){
        koneksi = super.configDb();
        
    }

    public int getCategory() {
        return CategoryId;
    }

    public void setCategory(int Category) {
        this.CategoryId = Category;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }
    
     public void TambahCategory() {
        query  = "INSERT INTO category VALUES(?,?)";
        try {
            ps = koneksi.prepareStatement(query);
            ps.setInt(1, CategoryId);
            ps.setString(2, categoryName);
            ps.executeUpdate();
            ps.close();
            JOptionPane.showMessageDialog(null, "Data Berhasil di tambah!");
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Data Gagal di tambah!" +sQLException.getMessage());
        }

    }
      public void ubahCategory() {
            query = "UPDATE category set categoryName=? WHERE categoryId =?";
          try {
              ps = koneksi.prepareStatement(query);
              ps.setString(1, categoryName);
              ps.setInt(2, CategoryId);
              ps.executeUpdate();
              ps.close();
              JOptionPane.showMessageDialog(null, "Data Berhasil di ubah!");
          } catch (SQLException sQLException) {
              JOptionPane.showMessageDialog(null, "Data Gagal di ubah!" + sQLException.getMessage());

          }
        }

    

    public void Hapus() {
        query = "DELETE FROM category WHERE categoryName = ?";
        try {
            ps = koneksi.prepareStatement(query);
            ps.setString(1, categoryName);

            ps.executeUpdate();
            ps.close();
            JOptionPane.showMessageDialog(null, "Data Berhasil di hapus!");
        } catch (SQLException sQLException) {
            JOptionPane.showMessageDialog(null, "Data Gagal di hapus!" + sQLException.getMessage());
        }
    }

    public ResultSet tampilCategory() {
        query = "SELECT * FROM category";
        try {
            st = koneksi.createStatement();
            rs = st.executeQuery(query);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Data Gagal di Tampilkan" + e.getMessage());
        }
        return rs;
    }
}
