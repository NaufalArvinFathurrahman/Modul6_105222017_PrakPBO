import rental.Kendaraan;
import rental.Mobil;
import rental.Motor;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Kendaraan> daftarKendaraan = new ArrayList<>();

        daftarKendaraan.add(new Mobil("B 1234 QWE", "Toyota Avanza", 2014, 300000.0, 7));
        daftarKendaraan.add(new Mobil("D 5678 ASD", "Honda Brio", 2020, 250000.0, 4));
        daftarKendaraan.add(new Motor("Z 9012 ZXC", "Kawasaki Ninja", 2021, 150000.0, 250));
        daftarKendaraan.add(new Motor("F 3456 RTY", "Honda Beat", 2019, 100000.0, 110));

        System.out.println("=== DATA PENYEWAAN KENDARAAN ===\n");
        for (Kendaraan k : daftarKendaraan) {
            k.displayInfo();
            System.out.println("Total Biaya Sewa selama 5 Hari: Rp" + k.hitungHargaSewa(5));
            System.out.println("----------------------------------------");
        }
    }
}