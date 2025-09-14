package pbo.models;

public class Mahasiswa {
    public String nama;
    public String nim;
    public Jurusan jurusan;

    public Mahasiswa(String nama, String nim, Jurusan jurusan) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
    }
}
