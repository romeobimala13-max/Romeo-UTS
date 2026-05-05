public class Produk {
    private String idProduk;
    private String namaProduk;
    private double hargaProduk;
    private boolean ketersediaanProduk;

    public Produk(String idProduk, String namaProduk, double hargaProduk, boolean ketersediaanProduk) {
        this.idProduk = idProduk;
        this.namaProduk = namaProduk;
        this.hargaProduk = hargaProduk;
        this.ketersediaanProduk = ketersediaanProduk;
    }
    public String getIdProduk() {
        return idProduk;
    }
    public void  setIdproduk (String idProduk) {
        this.idProduk = idProduk;
    }
    public String getNamaProduk() {
        return namaProduk;
    }
    public void setNamaProduk(String namaProduk) {
        this.namaProduk = namaProduk;
    }
    public double getHargaProduk() {
        return hargaProduk;
    }
    public void setHargaProduk(double hargaProduk) {
        this.hargaProduk = hargaProduk;
    }
    public boolean isKetersediaanProduk() {
        return ketersediaanProduk;
    }
    public void setKetersediaanProduk(boolean ketersediaanProduk) {
        this.ketersediaanProduk = ketersediaanProduk;
    }
    public double hitungTotalHarga(int jumlah) {
        return hargaProduk * jumlah;
    }   

}