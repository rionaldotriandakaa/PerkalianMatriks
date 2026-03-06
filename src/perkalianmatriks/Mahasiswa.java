package perkalianmatriks;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
public class Mahasiswa {
    private String nama;
    private String prodi;
    
    public void setNama(String nama){
        this.nama = nama;
    }
    public void setProdi(String prodi) {
        this.prodi = prodi;
    }
    public String getNama() {
        return nama;
    }
    public String getProdi() {
        return prodi;
    }
    public void displayMahasiswa() {
        System.out.println("Nama : " + nama);
        System.out.println("Prodi : " + prodi);
        System.out.println("----------------------");
    } 
}
