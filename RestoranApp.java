import java.util.Scanner;

public class RestoranApp {
    // Array untuk menyimpan menu makanan
    static Menu[] menuMakanan = new Menu[4];
    // Array untuk menyimpan menu minuman
    static Menu[] menuMinuman = new Menu[4];
    
    // Array untuk menyimpan pesanan
    static String[] namaPesanan = new String[4];
    static int[] jumlahPesanan = new int[4];
    static double[] hargaPesanan = new double[4];
    static int totalItemPesanan = 0;
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Inisialisasi menu
        inisialisasiMenu();
        
        // Menampilkan menu
        tampilkanDaftarMenu();
        
        // Proses pemesanan
        prosesPemesanan(scanner);
        
        // Menghitung total biaya
        double totalBiaya = hitungTotalBiaya();
        
        // Mencetak struk
        cetakStruk(totalBiaya);
        
        scanner.close();
    }
    
    // Method untuk inisialisasi menu
    public static void inisialisasiMenu() {
        // Inisialisasi menu makanan
        menuMakanan[0] = new Menu("Nasi Pecel", 7500, "makanan");
        menuMakanan[1] = new Menu("Sate Ayam", 12000, "makanan");
        menuMakanan[2] = new Menu("Mie Ayam", 7000, "makanan");
        menuMakanan[3] = new Menu("Seblak", 10000, "makanan");

        //minuman
        menuMinuman[0] = new Menu("Es Jeruk", 2500, "minuman");
        menuMinuman[1] = new Menu("Es Teh", 3000, "minuman");
        menuMinuman[2] = new Menu("Teh Hangat", 4000, "minuman");
        menuMinuman[3] = new Menu("Susu", 5000, "minuman");
    }
    
    // Method untuk menampilkan daftar menu
    public static void tampilkanDaftarMenu() {
        System.out.println("=== DAFTAR MENU RESTORAN ===");
        System.out.println("\n--- MAKANAN ---");
        
        // Menampilkan menu makanan menggunakan if-else if
        if (menuMakanan[0] != null) {
            menuMakanan[0].tampilkanMenu();
        }
        if (menuMakanan[1] != null) {
            menuMakanan[1].tampilkanMenu();
        }
        if (menuMakanan[2] != null) {
            menuMakanan[2].tampilkanMenu();
        }
        if (menuMakanan[3] != null) {
            menuMakanan[3].tampilkanMenu();
        }
        
        System.out.println("\n--- MINUMAN ---");
        // Menampilkan menu minuman menggunakan if-else if
        if (menuMinuman[0] != null) {
            menuMinuman[0].tampilkanMenu();
        }
        if (menuMinuman[1] != null) {
            menuMinuman[1].tampilkanMenu();
        }
        if (menuMinuman[2] != null) {
            menuMinuman[2].tampilkanMenu();
        }
        if (menuMinuman[3] != null) {
            menuMinuman[3].tampilkanMenu();
        }
        System.out.println("============================");
    }
    
    // Method untuk proses pemesanan
    public static void prosesPemesanan(Scanner scanner) {
        System.out.println("\n=== PEMESANAN ===");
        System.out.println("Masukkan pesanan Anda (maksimal 4 menu):");
        System.out.println("Format: Nama Menu = Jumlah");
        
        // Maksimal 4 pesanan
        for (int i = 0; i < 4; i++) {
            System.out.print("Pesanan " + (i + 1) + ": ");
            String input = scanner.nextLine();
            
            // Jika user tidak memasukkan pesanan, berhenti
            if (input.isEmpty()) {
                break;
            }
            
            // Memproses input
            String[] parts = input.split("=");
            if (parts.length == 2) {
                String namaMenu = parts[0].trim();
                int jumlah = Integer.parseInt(parts[1].trim());
                
                // Mencari menu dan harganya
                double harga = cariHargaMenu(namaMenu);
                
                if (harga != -1) {
                    namaPesanan[totalItemPesanan] = namaMenu;
                    jumlahPesanan[totalItemPesanan] = jumlah;
                    hargaPesanan[totalItemPesanan] = harga;
                    totalItemPesanan++;
                    System.out.println("Pesanan berhasil ditambahkan!");
                } else {
                    System.out.println("Menu tidak ditemukan!");
                }
            } else {
                System.out.println("Format input salah!");
            }
        }
    }
    
    // Method untuk mencari harga menu
    public static double cariHargaMenu(String namaMenu) {
        // Mencari di menu makanan
        if (menuMakanan[0] != null && menuMakanan[0].getNama().equalsIgnoreCase(namaMenu)) {
            return menuMakanan[0].getHarga();
        } else if (menuMakanan[1] != null && menuMakanan[1].getNama().equalsIgnoreCase(namaMenu)) {
            return menuMakanan[1].getHarga();
        } else if (menuMakanan[2] != null && menuMakanan[2].getNama().equalsIgnoreCase(namaMenu)) {
            return menuMakanan[2].getHarga();
        } else if (menuMakanan[3] != null && menuMakanan[3].getNama().equalsIgnoreCase(namaMenu)) {
            return menuMakanan[3].getHarga();
        }
        
        // Mencari di menu minuman
        if (menuMinuman[0] != null && menuMinuman[0].getNama().equalsIgnoreCase(namaMenu)) {
            return menuMinuman[0].getHarga();
        } else if (menuMinuman[1] != null && menuMinuman[1].getNama().equalsIgnoreCase(namaMenu)) {
            return menuMinuman[1].getHarga();
        } else if (menuMinuman[2] != null && menuMinuman[2].getNama().equalsIgnoreCase(namaMenu)) {
            return menuMinuman[2].getHarga();
        } else if (menuMinuman[3] != null && menuMinuman[3].getNama().equalsIgnoreCase(namaMenu)) {
            return menuMinuman[3].getHarga();
        }
        
        return -1; // Menu tidak ditemukan
    }
    
    // Method untuk menghitung total biaya
    public static double hitungTotalBiaya() {
        double subtotal = 0;
        
        // Menghitung subtotal dari pesanan
        if (totalItemPesanan > 0) {
            subtotal += jumlahPesanan[0] * hargaPesanan[0];
        }
        if (totalItemPesanan > 1) {
            subtotal += jumlahPesanan[1] * hargaPesanan[1];
        }
        if (totalItemPesanan > 2) {
            subtotal += jumlahPesanan[2] * hargaPesanan[2];
        }
        if (totalItemPesanan > 3) {
            subtotal += jumlahPesanan[3] * hargaPesanan[3];
        }
        
        return subtotal;
    }
    
    // Method untuk mencetak struk
    public static void cetakStruk(double totalBiaya) {
        System.out.println("\n=== STRUK PESANAN ===");
        System.out.println("Item yang dipesan:");
        
        // Menampilkan item pesanan
        if (totalItemPesanan > 0) {
            System.out.printf("%-15s %-5s %-10s %-10s%n", "Menu", "Qty", "Harga", "Subtotal");
            System.out.println("----------------------------------------");
            
            if (namaPesanan[0] != null) {
                double subtotalItem = jumlahPesanan[0] * hargaPesanan[0];
                System.out.printf("%-15s %-5d Rp %-7.0f Rp %.0f%n", 
                    namaPesanan[0], jumlahPesanan[0], hargaPesanan[0], subtotalItem);
            }
            if (namaPesanan[1] != null) {
                double subtotalItem = jumlahPesanan[1] * hargaPesanan[1];
                System.out.printf("%-15s %-5d Rp %-7.0f Rp %.0f%n", 
                    namaPesanan[1], jumlahPesanan[1], hargaPesanan[1], subtotalItem);
            }
            if (namaPesanan[2] != null) {
                double subtotalItem = jumlahPesanan[2] * hargaPesanan[2];
                System.out.printf("%-15s %-5d Rp %-7.0f Rp %.0f%n", 
                    namaPesanan[2], jumlahPesanan[2], hargaPesanan[2], subtotalItem);
            }
            if (namaPesanan[3] != null) {
                double subtotalItem = jumlahPesanan[3] * hargaPesanan[3];
                System.out.printf("%-15s %-5d Rp %-7.0f Rp %.0f%n", 
                    namaPesanan[3], jumlahPesanan[3], hargaPesanan[3], subtotalItem);
            }
        }
        
        System.out.println("----------------------------------------");
        System.out.printf("Subtotal: Rp %.0f%n", totalBiaya);
        
        // Biaya pajak 10%
        double pajak = totalBiaya * 0.1;
        System.out.printf("Pajak (10%%): Rp %.0f%n", pajak);
        
        // Biaya pelayanan
        double biayaPelayanan = 20000;
        System.out.printf("Biaya Pelayanan: Rp %.0f%n", biayaPelayanan);
        
        double totalSebelumDiskon = totalBiaya + pajak + biayaPelayanan;
        System.out.printf("Total Sebelum Diskon: Rp %.0f%n", totalSebelumDiskon);
        
        // Implementasi struktur keputusan untuk diskon dan penawaran
        double diskon = 0;
        boolean dapatPenawaranMinuman = false;
        
        // Nested if untuk penawaran
        if (totalBiaya > 100000) {
            diskon = totalSebelumDiskon * 0.1;
            System.out.printf("Diskon 10%%: -Rp %.0f%n", diskon);
        } else if (totalBiaya > 50000) {
            dapatPenawaranMinuman = true;
            System.out.println("Penawaran: Beli 1 Gratis 1 untuk minuman!");
        }
        
        double totalAkhir = totalSebelumDiskon - diskon;
        System.out.println("----------------------------------------");
        System.out.printf("TOTAL AKHIR: Rp %.0f%n", totalAkhir);
        
        // Informasi tambahan menggunakan switch-like if-else
        if (diskon > 0) {
            System.out.println("Status: Mendapat diskon 10%");
        } else if (dapatPenawaranMinuman) {
            System.out.println("Status: Mendapat penawaran B1G1 minuman");
        } else {
            System.out.println("Status: Tidak ada penawaran khusus");
        }
        
        System.out.println("Terima kasih atas kunjungan Anda!");
    }
}