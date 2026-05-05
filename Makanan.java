public class Makanan extends Produk {
    private String namaMakanan;
    private boolean halal;
    public Makanan(String idProduk, String namaProduk, double hargaProduk, boolean ketersediaanProduk, String namaMakanan, boolean halal) {
        super(idProduk, namaProduk, hargaProduk, ketersediaanProduk);
        this.namaMakanan = namaMakanan;
        this.halal = halal;
    }
    public String getNamaMakanan() {
        return namaMakanan;
    }
    public void setNamaMakanan(String namaMakanan) {
        this.namaMakanan = namaMakanan;
    }
    public boolean isHalal() {
        return halal;
    }
    public void setHalal(boolean halal) {
        this.halal = halal;
    }
    public double hitungTotalHarga(int jumlah) {
        double totalHarga = super.hitungTotalHarga(jumlah);
        if (halal) {
            totalHarga *= 1.1; // Tambahkan 10% untuk makanan halal
        }
        return totalHarga;
    }
    
}