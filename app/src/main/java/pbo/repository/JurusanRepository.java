package pbo.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import pbo.database.Database;
import pbo.models.Jurusan;

public class JurusanRepository {
    private static final Connection conn;

    static {
        conn = Database.connect();
    }

    //Create
    public static void addJurusan(Jurusan jurusan) {
        String sql = "INSERT INTO jurusan (kode, namajurusan) VALUES (?, ?)";
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, jurusan.kode);
            pstmt.setString(2, jurusan.nama);
            pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //Read
    public static List<Jurusan> getAllJurusan(){
        String sql = "SELECT kode, namaJurusan FROM jurusan";
        List<Jurusan> jurusanList = new ArrayList<>();
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                jurusanList.add(new Jurusan(rs.getString("namaJurusan"), rs.getString("kode")));
            }
        } catch (Exception e) {
            e.printStackTrace();    
        }
        return jurusanList;
    }

    //Update
    public static void updateJurusan(String nama, String kode) {
        String sql = "UPDATE jurusan SET namaJurusan = ? WHERE kode = ?";
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, nama);
            pstmt.setString(2, kode);
            pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //getJurusanByKode
    public static Jurusan getJurusanByKode(String kode) {
        String sql = "SELECT kode, namajurusan FROM jurusan WHERE kode = ?";
        Jurusan jurusan = null;
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, kode);
            ResultSet rs = pstmt.executeQuery();
            if(rs.next()){
                jurusan = new Jurusan(rs.getString("namajurusan"), rs.getString("kode"));
            }else{
                System.out.println("Jurusan dengan Kode: " + kode + " Tidak Ditemukan.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jurusan;
    }

    // Delete Jurusan
    public static void deleteJurusan(String kode) {
        String sql = "DELETE FROM jurusan WHERE kode = ?";
        try{
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, kode);
            pstmt.executeUpdate();
            if (pstmt.getUpdateCount() > 0) {
                System.out.println("Jurusan dengan Kode: " + kode + " Berhasil Dihapus.");
            } else {
                System.out.println("Jurusan dengan Kode: " + kode + " Tidak Ditemukan.");
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
