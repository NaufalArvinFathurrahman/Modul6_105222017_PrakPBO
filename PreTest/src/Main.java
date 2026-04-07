class Produk {
    protected String namaProduk;
    protected double harga;

    public Produk(String namaProduk, double harga) {
        this.namaProduk = namaProduk;
        this.harga = harga;
    }

    public void tampilkanDetail() {
        System.out.println("Nama Produk: " + namaProduk);
        System.out.println("Harga: " + harga);
    }
}

class MakananRingan extends Produk {
    private String rasa;

    public MakananRingan(String namaProduk, double harga, String rasa) {
        super(namaProduk, harga);
        this.rasa = rasa;
    }

    @Override
    public void tampilkanDetail() {
        super.tampilkanDetail();
        System.out.println("Rasa: " + rasa);
    }
}

public class Main {
    public static void main(String[] args) {
        MakananRingan snack = new MakananRingan("Keripik Kentang", 15000.0, "Balado Pedas");
        
        snack.tampilkanDetail();
    }
}