public class Minuman extends Produk {
    private String namaMinuman;
    private boolean dingin;
    private boolean sedotan;
    public Minuman(String idProduk, String namaProduk, double hargaProduk, boolean ketersediaanProduk, String namaMinuman, boolean dingin, boolean sedotan) {
        super(idProduk, namaProduk, hargaProduk, ketersediaanProduk);
        this.namaMinuman = namaMinuman;
        this.dingin = dingin;
        this.sedotan = sedotan;
    }
    public String getNamaMinuman() {
        return namaMinuman;
    }
    public void setNamaMinuman(String namaMinuman) {
        this.namaMinuman = namaMinuman;
    }
    public boolean isDingin() {
        return dingin;
    }
    public void setDingin(boolean dingin) {
        this.dingin = dingin;
    }
    public boolean isSedotan() {
        return sedotan;
    }
    public void setSedotan(boolean sedotan) {
        this.sedotan = sedotan;
    }
    public double hitungTotalHarga(int jumlah) {
        double totalHarga = super.hitungTotalHarga(jumlah);
        if (dingin) {
            totalHarga *= 1.05; // Tambahkan 5% untuk minuman dingin
        }
        if (sedotan) {
            totalHarga += 0.5 * jumlah; // Tambahkan biaya sedotan per minuman
        }
        return totalHarga;
    }
}