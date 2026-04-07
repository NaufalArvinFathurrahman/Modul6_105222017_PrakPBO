package rental;

public class Kendaraan {
    protected String nomorPolisi;
    protected String merk;
    protected int tahunProduksi;
    protected double hargaSewaDasar;

    public Kendaraan(String nomorPolisi, String merk, int tahunProduksi, double hargaSewaDasar) {
        this.nomorPolisi = nomorPolisi;
        this.merk = merk;
        this.tahunProduksi = tahunProduksi;
        this.hargaSewaDasar = hargaSewaDasar;
    }

    public void displayInfo() {
        System.out.println("Nomor Polisi       : " + nomorPolisi);
        System.out.println("Merk               : " + merk);
        System.out.println("Tahun Produksi     : " + tahunProduksi);
        System.out.println("Harga Sewa Dasar   : Rp" + hargaSewaDasar);
    }

    public double hitungHargaSewa(int hari) {
        double totalDasar = hargaSewaDasar * hari;
        if (tahunProduksi < 2015) {
            totalDasar = totalDasar - (totalDasar * 0.10);
        }
        return totalDasar;
    }
}