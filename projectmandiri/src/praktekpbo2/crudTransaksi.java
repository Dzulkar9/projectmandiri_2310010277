/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktekpbo2;
/*import java.sql.DriverManager;
import java.sql.Driver;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;
import java.sql.ResultSet;*/
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.io.File;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JRDesignQuery;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.view.JRDesignViewer;
import net.sf.jasperreports.view.JasperViewer;

/**
 *
 * @author User
 */
public class crudTransaksi {
    
    private String database="ikan";
    private String username="root";
    private String password="";
    private String url="jdbc:mysql://localhost/"+database;
    public Connection koneksidb;
    public String var_nama, var_status, var_telp = null;
    public boolean validasi = false;
    
    public crudTransaksi (){
        try {
            Driver driverkoneksi = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverkoneksi);
            koneksidb=DriverManager.getConnection(url,username,password);
            System.out.println("berhasil koneksi");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, " terjadi error:\n"+e.getMessage());
        }
    }
    
    public void loadData(JTable tabel, String sql){
        try {
            Statement perintah=koneksidb.createStatement();
            ResultSet ds=perintah.executeQuery(sql);
            ResultSetMetaData data=ds.getMetaData();
            int kolom=data.getColumnCount();
            DefaultTableModel model=new DefaultTableModel();
            
            
            //for (int i = 1 ; i < kolom; i++){
                //model.addColumn(data.getColumnName(i));
            //}
            
            model.addColumn("ID Transaksi");
            model.addColumn("Jumlah(Kg)");
            model.addColumn("harga");
            model.addColumn("status");
            
            model.getDataVector().clear();
            model.fireTableDataChanged();
            
            while (ds.next()){
                Object[] baris=new Object[kolom];
                for (int j = 1; j <= kolom; j++){
                    baris[j-1]=ds.getObject(j);
                    
                }
                model.addRow(baris);
            }
            tabel.setModel(model);
            
        } catch (Exception e) {
            
            
        }
    }
    
        public void loadDataIkan(JTable tabel, String sql){
        try {
            Statement perintah=koneksidb.createStatement();
            ResultSet ds=perintah.executeQuery(sql);
            ResultSetMetaData data=ds.getMetaData();
            int kolom=data.getColumnCount();
            DefaultTableModel model=new DefaultTableModel();
            
            
            //for (int i = 1 ; i < kolom; i++){
                //model.addColumn(data.getColumnName(i));
            //}
            
            model.addColumn("ID Transaksi");
            model.addColumn("Jumlah");
            model.addColumn("harga");
            model.addColumn("status");
            
            model.getDataVector().clear();
            model.fireTableDataChanged();
            
            while (ds.next()){
                Object[] baris=new Object[kolom];
                for (int j = 1; j <= kolom; j++){
                    baris[j-1]=ds.getObject(j);
                    
                }
                model.addRow(baris);
            }
            tabel.setModel(model);
            
        } catch (Exception e) {
            
            
        }
    }
    
    public void simpanAnggotaSTS(String id, String nm, String tlp, String sts){
        try {
            String sql="insert into transaksi (IDTransaksi, Jumlah, harga,status)"
                    + "value('"+id+"', '"+nm+"', '"+sts+"', '"+tlp+"')";
            String checkPrimary="select * from transaksi where IDTransaksi='"+id+"'";
            Statement checkdata=koneksidb.createStatement();
            ResultSet data=checkdata.executeQuery(checkPrimary);
            if (data.next()){
                
                String isi="\nNama :"+data.getString("Jumlah")+
                        "\nStatus :"+data.getString("harga")+
                        "\nTelpon :"+data.getString("status");
                JOptionPane.showMessageDialog(null, "ID Transaksi Sudah Tedaftar"+isi);
                this.validasi = true;
                this.var_nama = data.getString("Jumlah");
                this.var_status = data.getString("harga");
                this.var_telp = data.getString("status");
            } else {
                Statement perintah = koneksidb.createStatement();
                perintah.execute(sql);
                JOptionPane.showMessageDialog(null, "berhsail disimpan");
                
                this.validasi = false;
                this.var_nama = null;
                this.var_status = null;
                this.var_telp = null;
            }
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
    
    public void simpanAnggotaPST(String id, String nm, String sts, String tlp){
        try {
            String sql="insert into transaksi (IDTransaksi, Jumlah, harga,status) value (?, ?, ?, ?)";
            String checkPrimary="select * from transaksi where IDTransaksi='"+id+"'";
            Statement checkdata=koneksidb.createStatement();
            ResultSet data=checkdata.executeQuery(checkPrimary);
            if (data.next()){
                
                String isi="\nNama :"+data.getString("Jumlah")+
                           "\nStatus :"+data.getString("harga")+
                           "\nTelpon :"+data.getString("status");
                JOptionPane.showMessageDialog(null, "ID Transaksi Sudah Tedaftar"+isi);
                
                this.validasi = true;
                this.var_nama = data.getString("Jumlah");
                this.var_status = data.getString("harga");
                this.var_telp = data.getString("status");
            } else {
                PreparedStatement perintah =koneksidb.prepareStatement(sql);
                perintah.setString(1, id);
                perintah.setString(2, nm);
                perintah.setString(3, sts);
                perintah.setString(4, tlp);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "berhasil disimpan");
                
                this.validasi = false;
                this.var_nama = null;
                this.var_status = null;
                this.var_telp = null;
            }
            
            
        } catch (Exception e) {
              JOptionPane.showMessageDialog(null, e.getMessage());
              //System.err.print(e.getMessage());
        }
    }
    
    public void ubahAnggotaSTS(String id, String nm, String sts, String status){
       try {
           String sqlUbah = "UPDATE transaksi SET "
                   + "Jumlah      = '"+nm+"',"
                   + "harga    = '"+sts+"',"
                   + "status      = '"+status+"'"
                   + "WHERE IDTransaksi = '"+id+"'";
           
           Statement ubah = koneksidb.createStatement();
           ubah.execute(sqlUbah);
           JOptionPane.showMessageDialog(null, "Data berhasil Diubah");
       } catch (Exception e) {
           JOptionPane.showMessageDialog(null, e.getMessage());
       }
   }
    
    public void ubahAnggotaPRT(String id, String nm, String sts, String status){
       try {
           String sqlUbah = "UPDATE transaksi SET Jumlah=?, harga=?, status=? WHERE IDTransaksi=?";    
           PreparedStatement ubah = koneksidb.prepareStatement(sqlUbah);
           ubah.setString(1, nm);
           ubah.setString(2, sts);
           ubah.setString(3, status);
           ubah.setString(4, id);
           ubah.executeUpdate();
           //ubah.execute(sqlUbah);
           JOptionPane.showMessageDialog(null, "Data berhasil Diubah");
       } catch (Exception e) {
           JOptionPane.showMessageDialog(null, e.getMessage());
       }
   }
    
   public void hapusAnggotaSTS (String id) {
       try {
           String sqlHapus = "DELETE FROM transaksi WHERE IDTransaksi='" +id+ "'";
           Statement hapus = koneksidb.createStatement();
           hapus.execute(sqlHapus);
           JOptionPane.showMessageDialog(null, "Data Berhasil Dihapus Good Bye");
       } catch (Exception e) {
           JOptionPane.showMessageDialog(null, e.getMessage());
       }
   }
    
   public void hapusAnggotaPRT (String id) {
       try {
           String sqlHapus = "DELETE FROM transaksi WHERE IDTransaksi=?";
           PreparedStatement hapus = koneksidb.prepareStatement(sqlHapus);
           hapus.execute();
           JOptionPane.showMessageDialog(null, "Data Berhasil Dihapus Good Bye");
       } catch (Exception e) {
           JOptionPane.showMessageDialog(null, e.getMessage());
       }
   }
   
   public void cetaklaporan(String filelaporan, String SQL){
       try {
          File laporan = new File(filelaporan);
          JasperDesign designlaporan = JRXmlLoader.load(laporan);
          JRDesignQuery querylaporan = new JRDesignQuery();
          querylaporan.setText(SQL);
          designlaporan.setQuery(querylaporan);
          JasperReport objeklaporan = JasperCompileManager.compileReport(designlaporan);
          JasperPrint obJasperPrint = JasperFillManager.fillReport(objeklaporan, null, this.koneksidb);
          JasperViewer.viewReport(obJasperPrint, false);
       } catch (Exception e) {
       }
   }
    
}
