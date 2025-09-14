package pbo.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import pbo.database.Database;
import pbo.models.Jurusan;
import pbo.models.Mahasiswa;

public class MahasiswaRepository {
    private static final Connection conn;

    static {
        conn = Database.connect();
    }

    //Create
    public static void addMahasiswa(Mahasiswa mhs) {
        String sql = "INSERT INTO mahasiswa (nim, nama, kodejurusan) VALUES (?, ?, ?)";
            try {
                PreparedStatement pstmt = conn.prepareStatement(sql);
                pstmt.setString(1, mhs.nim);
                pstmt.setString(2, mhs.nama);
                pstmt.setString(3, mhs.jurusan.kode);
                pstmt.executeUpdate();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    //Read
    public static List<Mahasiswa> getAllMahasiswa() {
        List<Mahasiswa> mahasiswaList = new ArrayList<>();
        String sql = "SELECT nama, nim, namaJurusan, kode FROM mahasiswa JOIN jurusan ON mahasiswa.kodejurusan = jurusan.kode";
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                mahasiswaList.add(new Mahasiswa(rs.getString("nama"), rs.getString("nim"), new Jurusan(rs.getString("namaJurusan"), rs.getString("kode"))));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return mahasiswaList;
    }

    //Read Detail
    public static void getMahasiswaByNim(String nim){
        String sql = "SELECT nama, nim, namaJurusan, kode FROM mahasiswa JOIN jurusan ON mahasiswa.kodejurusan = jurusan.kode WHERE nim = ?";
        try{
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, nim);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()){
                System.out.println("==========================================================================================================");
                System.out.printf("%-20s%-30s%-20s%n","NIM", "Nama", "Jurusan");
                System.out.printf("%-20s%-30s%-20s%n",rs.getString("nim"), rs.getString("nama"), rs.getString("namaJurusan"));
                System.out.println("==========================================================================================================");
            }else{
                System.out.println("Mahasiswa dengan NIM: " + nim + " Tidak Ditemukan.");
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    //Update
    public static void updateMahasiswa(String nama, String nim) {
        String sql = "UPDATE mahasiswa SET nama = ? WHERE nim = ?";
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, nama);
            pstmt.setString(2, nim);
            pstmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //Delete
    public static void deleteMahasiswa(String nim){
        String sql = "DELETE FROM mahasiswa WHERE nim = ?";
        try{
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, nim);
            pstmt.executeUpdate();
            if (pstmt.getUpdateCount() > 0) {
                System.out.println("Mahasiswa dengan NIM: " + nim + " Berhasil Dihapus.");
            } else {
                System.out.println("Mahasiswa dengan NIM: " + nim + " Tidak Ditemukan.");
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}   
