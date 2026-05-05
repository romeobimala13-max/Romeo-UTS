import java.util.ArrayList;
import java.util.Scanner;

public class Kasir {
    private String idTransaksi;
    private int diskon;
    
    public Kasir() {
    }
    
    public Kasir(String idTransaksi, int diskon) {
        this.idTransaksi = idTransaksi;
        this.diskon = diskon;
    }
    
    public String getIdTransaksi() {
        return idTransaksi;
    }
    
    public int getDiskon() {
        return diskon;
    }
    
    public void tampilkanProdukMenu(ArrayList<Produk> daftarProduk) {
        System.out.println("\n=== MENU PRODUK ===");
        for (Produk produk : daftarProduk) {
            System.out.println(produk.getIdProduk() + " - " + produk.getNamaProduk() + " : Rp " + String.format("%,.0f", produk.getHargaProduk()));
        }
    }
    
    public void cekProduk(Produk produk) {
        System.out.println("\n=== DETAIL PRODUK ===");
        System.out.println("ID: " + produk.getIdProduk());
        System.out.println("Nama: " + produk.getNamaProduk());
        System.out.println("Harga: Rp " + String.format("%,.0f", produk.getHargaProduk()));
        System.out.println("Ketersediaan: " + (produk.isKetersediaanProduk() ? "Tersedia" : "Tidak Tersedia"));
    }
    
    public double hitungTotalBayar(Keranjang keranjang) {
        double total = keranjang.getTotalHarga();
        double diskonAmount = total * (diskon / 100.0);
        return total - diskonAmount;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Membuat daftar produk
        ArrayList<Produk> daftarProduk = new ArrayList<>();
        
        // Menambahkan produk makanan
        Makanan nasiGoreng = new Makanan("P001", "Nasi Goreng Spesial", 25000, true, "Nasi Goreng", true);
        Makanan mieAyam = new Makanan("P002", "Mie Ayam", 20000, true, "Mie Ayam", true);
        Makanan sateAyam = new Makanan("P003", "Sate Ayam", 30000, false, "Sate Ayam", true);
        
        // Menambahkan produk minuman
        Minuman esTeh = new Minuman("M001", "Es Teh Manis", 5000, true, "Es Teh", true, true);
        Minuman jusJeruk = new Minuman("M002", "Jus Jeruk", 12000, true, "Jus Jeruk", true, true);
        Minuman airPutih = new Minuman("M003", "Air Putih", 3000, true, "Air Putih", false, false);
        Minuman kopiPanas = new Minuman("M004", "Kopi Panas", 8000, true, "Kopi", false, false);
        
        // Menambahkan semua produk ke daftar
        daftarProduk.add(nasiGoreng);
        daftarProduk.add(mieAyam);
        daftarProduk.add(sateAyam);
        daftarProduk.add(esTeh);
        daftarProduk.add(jusJeruk);
        daftarProduk.add(airPutih);
        daftarProduk.add(kopiPanas);
        
        // Membuat objek kasir
        Kasir kasir = new Kasir("TRX001", 10); // Diskon 10%
        
        // Membuat keranjang belanja
        Keranjang keranjang = null;
        
        int pilihan;
        
        do {
            System.out.println("\n=== SISTEM KASIR RUMAH MAKAN ===");
            System.out.println("1. Tampilkan Semua Menu");
            System.out.println("2. Cek Ketersediaan Produk");
            System.out.println("3. Tambah Pesanan ke Keranjang");
            System.out.println("4. Lihat Isi Keranjang");
            System.out.println("5. Kurangi Pesanan");
            System.out.println("6. Hitung Total Bayar");
            System.out.println("7. Selesai dan Cetak Struk");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = scanner.nextInt();
            scanner.nextLine(); // Membersihkan buffer
            
            switch (pilihan) {
                case 1:
                    kasir.tampilkanProdukMenu(daftarProduk);
                    break;
                    
                case 2:
                    System.out.print("Masukkan ID Produk yang ingin dicek: ");
                    String idCek = scanner.nextLine();
                    Produk produkDitemukan = cariProdukById(daftarProduk, idCek);
                    if (produkDitemukan != null) {
                        kasir.cekProduk(produkDitemukan);
                    } else {
                        System.out.println("Produk dengan ID " + idCek + " tidak ditemukan!");
                    }
                    break;
                    
                case 3:
                    System.out.print("Masukkan ID Produk: ");
                    String idTambah = scanner.nextLine();
                    Produk produkTambah = cariProdukById(daftarProduk, idTambah);
                    
                    if (produkTambah != null) {
                        if (produkTambah.isKetersediaanProduk()) {
                            System.out.print("Masukkan jumlah: ");
                            int jumlah = scanner.nextInt();
                            scanner.nextLine();
                            
                            if (keranjang == null) {
                                keranjang = new Keranjang(produkTambah, jumlah);
                                System.out.println("Berhasil menambahkan " + jumlah + " " + produkTambah.getNamaProduk() + " ke keranjang!");
                            } else {
                                keranjang.tambahPesanan(produkTambah, jumlah);
                                System.out.println("Berhasil menambahkan " + jumlah + " " + produkTambah.getNamaProduk() + " ke keranjang!");
                            }
                        } else {
                            System.out.println("Maaf, produk " + produkTambah.getNamaProduk() + " sedang tidak tersedia!");
                        }
                    } else {
                        System.out.println("Produk tidak ditemukan!");
                    }
                    break;
                    
                case 4:
                    if (keranjang != null) {
                        System.out.println("\n=== ISI KERANJANG ===");
                        System.out.println("Jumlah item: " + keranjang.getJumlah() + " pcs");
                        System.out.println("Total harga sementara: Rp " + String.format("%,.0f", keranjang.getTotalHarga()));
                    } else {
                        System.out.println("Keranjang masih kosong!");
                    }
                    break;
                    
                case 5:
                    if (keranjang != null) {
                        System.out.print("Masukkan ID Produk yang akan dikurangi: ");
                        String idKurang = scanner.nextLine();
                        Produk produkKurang = cariProdukById(daftarProduk, idKurang);
                        
                        if (produkKurang != null) {
                            System.out.print("Masukkan jumlah yang akan dikurangi: ");
                            int jumlahKurang = scanner.nextInt();
                            scanner.nextLine();
                            keranjang.kurangiPesanan(produkKurang, jumlahKurang);
                        } else {
                            System.out.println("Produk tidak ditemukan!");
                        }
                    } else {
                        System.out.println("Keranjang kosong!");
                    }
                    break;
                    
                case 6:
                    if (keranjang != null) {
                        double totalBayar = kasir.hitungTotalBayar(keranjang);
                        System.out.println("\n=== RINCIAN PEMBAYARAN ===");
                        System.out.println("Total harga produk: Rp " + String.format("%,.0f", keranjang.getTotalHarga()));
                        System.out.println("Diskon: " + kasir.getDiskon() + "%");
                        System.out.println("Total yang harus dibayar: Rp " + String.format("%,.0f", totalBayar));
                    } else {
                        System.out.println("Keranjang kosong!");
                    }
                    break;
                    
                case 7:
                    if (keranjang != null) {
                        cetakStruk(kasir, keranjang);
                        System.out.println("\nTerima kasih sudah berbelanja!");
                        keranjang = null; // Reset keranjang setelah selesai
                    } else {
                        System.out.println("Tidak ada pesanan untuk dicetak!");
                    }
                    break;
                    
                case 0:
                    System.out.println("Terima kasih telah menggunakan program kasir!");
                    break;
                    
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 0);
        
        scanner.close();
    }
    
    // Method untuk mencari produk berdasarkan ID
    private static Produk cariProdukById(ArrayList<Produk> daftarProduk, String id) {
        for (Produk produk : daftarProduk) {
            if (produk.getIdProduk().equalsIgnoreCase(id)) {
                return produk;
            }
        }
        return null;
    }
    
    // Method untuk mencetak struk
    private static void cetakStruk(Kasir kasir, Keranjang keranjang) {
        System.out.println("\n=== STRUK PEMBELIAN ===");
        System.out.println("ID Transaksi: " + kasir.getIdTransaksi());
        System.out.println("======================");
        System.out.println("Total item: " + keranjang.getJumlah() + " pcs");
        System.out.println("Subtotal: Rp " + String.format("%,.0f", keranjang.getTotalHarga()));
        System.out.println("Diskon " + kasir.getDiskon() + "%: Rp " + String.format("%,.0f", keranjang.getTotalHarga() * (kasir.getDiskon() / 100)));
        System.out.println("======================");
        System.out.println("Total Bayar: Rp " + String.format("%,.0f", kasir.hitungTotalBayar(keranjang)));
        System.out.println("======================");
        System.out.println("Terima kasih telah berbelanja!");
    }
}