package pbo.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import pbo.database.Database;
import pbo.models.MataKuliah;

public class MataKuliahRepository {
    private static final Connection conn;

    static{
        conn = Database.connect();
    }

    //Create
    public static void addMataKuliah(MataKuliah mk) {
        String sql = "INSERT into mata_kuliah (kodemk, namamk, sks) VALUES (?, ?, ?)";
        try{
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, mk.kode);
            pstmt.setString(2, mk.nama);
            pstmt.setInt(3, mk.sks);
            pstmt.executeUpdate();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    // INSERT Mata Kuliah ke Jurusan
    public static void insertMataKuliahToJurusan(String kodeJurusan, String kodeMataKuliah) {
        String sql = "INSERT into jurusan_matkul (kodeMK, kodeJurusan) VALUES (?, ?)";
        try{
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, kodeMataKuliah);
            pstmt.setString(2, kodeJurusan);
            pstmt.executeUpdate();
            if(pstmt.getUpdateCount() > 1){
                System.out.println("Mata Kuliah dengan Kode: " + kodeMataKuliah + " Berhasil Ditambahkan ke Jurusan" + kodeJurusan + ".");
            }else{
                System.out.println("Mata Kuliah dengan Kode: " + kodeMataKuliah + " Tidak Ditemukan.");
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    //Read
    public static List<MataKuliah> getAllMataKuliah() {
        List<MataKuliah> mataKuliahList = new ArrayList<>();
        String sql = "SELECT kodemk, namamk, sks FROM mata_kuliah";
        try{
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                mataKuliahList.add(new MataKuliah(rs.getString("namamk"), rs.getString("kodemk"), rs.getInt("sks")));
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return mataKuliahList;
    }

    // getMataKuliahByKode
    public static MataKuliah getMataKuliahByKode(String kode) {
        String sql = "SELECT kodemk, namamk, sks FROM mata_kuliah WHERE kodemk = ?";
        MataKuliah mk = null;
        try{
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, kode);
            ResultSet rs = pstmt.executeQuery();
            if(rs.next()){
                mk = new MataKuliah(rs.getString("namamk"), rs.getString("kodemk"), rs.getInt("sks"));
            }else{
                System.out.println("Mata Kuliah dengan Kode: " + kode + " Tidak Ditemukan.");
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return mk;
    }

    //Update
    public static void updateMataKuliah(String kodeMataKuliah, String namaMataKuliah) {
        String sql = "UPDATE mata_kuliah SET namamk = ? WHERE kodemk = ?";
        try{
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, namaMataKuliah);
            pstmt.setString(2, kodeMataKuliah);
            pstmt.executeUpdate();
            if(pstmt.getUpdateCount() > 0){
                System.out.println("Mata Kuliah dengan Kode: " + kodeMataKuliah + " Berhasil Diupdate.");
            }else{
                System.out.println("Mata Kuliah dengan Kode: " + kodeMataKuliah + " Tidak Ditemukan.");
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete
    public static void deleteMataKuliah(String kodeMataKuliah) {
        String sql = "DELETE FROM mata_kuliah WHERE kodemk = ?";
        try{
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, kodeMataKuliah);
            pstmt.executeUpdate();
            if(pstmt.getUpdateCount() > 0){
                System.out.println("Mata Kuliah dengan Kode: " + kodeMataKuliah + " Berhasil Dihapus.");
            }else{
                System.out.println("Mata Kuliah dengan Kode: " + kodeMataKuliah + " Tidak Ditemukan.");
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
