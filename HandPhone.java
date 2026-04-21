package PBO1.TUGAS2PBO;
public class HandPhone { // Kurung kurawal buka yang benar
    // Atribut (Gunakan private untuk enkapsulasi yang baik)
    String jenis_hp;
    int tahun_pembuatan;

    // Method Setter yang diperbaiki (void, bukan String public)
    public void setDataHP(String jenis_hp, int tahun_pembuatan) {
        this.jenis_hp = jenis_hp; // Gunakan 'this' agar tidak bingung dengan parameter
        this.tahun_pembuatan = tahun_pembuatan;
    }

    // Method Getter untuk Jenis HP
    public String getJenisHP() {
        return jenis_hp;
    }

    // Method Getter untuk Tahun Pembuatan
    public int getTahunPembuatan() {
        return tahun_pembuatan;
    }

    // Method main yang diperbaiki urutannya
    public static void main(String[] args) {
        HandPhone hp = new HandPhone();
        
        // Memberikan nilai contoh
        hp.setDataHP("Samsung S24", 2024);
        
        // Mencetak hasil (Harus menggunakan System.out.println)
        System.out.println("Jenis HP: " + hp.getJenisHP());
        System.out.println("Tahun: " + hp.getTahunPembuatan());
    }
}