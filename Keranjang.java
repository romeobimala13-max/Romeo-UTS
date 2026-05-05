public class Keranjang {

    private int jumlah;
    private double totalHarga;

    public Keranjang(Produk produk, int jumlah) {
        this.jumlah = jumlah;
        this.totalHarga = produk.hitungTotalHarga(jumlah);
    }
    public int getJumlah() {
        return jumlah;
    }
    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }
    public double getTotalHarga() {
        return totalHarga;
    }
    public void setTotalHarga(double totalHarga) {
        this.totalHarga = totalHarga;
    }
    public void tambahPesanan(Produk produk, int jumlah) {
        this.jumlah += jumlah;
        this.totalHarga += produk.hitungTotalHarga(jumlah);
    }
    public void kurangiPesanan(Produk produk, int jumlah) {
        if (this.jumlah >= jumlah) {
            this.jumlah -= jumlah;
            this.totalHarga -= produk.hitungTotalHarga(jumlah);
        } else {
            System.out.println("Jumlah yang ingin dikurangi melebihi jumlah yang ada di keranjang.");
        }
    }
}