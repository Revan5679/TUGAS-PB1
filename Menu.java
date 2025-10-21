public class Menu {
    private String nama;
    private double harga;
    private String kategori;
    
    // Constructor
    public Menu(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }
    
    // Getter methods
    public String getNama() {
        return nama;
    }
    
    public double getHarga() {
        return harga;
    }
    
    public String getKategori() {
        return kategori;
    }
    
    // Method untuk menampilkan informasi menu
    public void tampilkanMenu() {
        System.out.printf("%-15s Rp %.0f%n", nama, harga);
    }
}