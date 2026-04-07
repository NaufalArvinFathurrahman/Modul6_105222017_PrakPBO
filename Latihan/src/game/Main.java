package game;

class Hero {
    protected String nama;
    protected double health;
    protected double attackPower;

    public Hero(String nama, double health, double attackPower) {
        this.nama = nama;
        this.health = health;
        this.attackPower = attackPower;
    }

    public void display() {
        System.out.println("Nama         : " + this.nama);
        System.out.println("Health       : " + this.health);
        System.out.println("Attack Power : " + this.attackPower);
    }

    public void berlatih() {
        this.attackPower += 10;
        System.out.println(this.nama + " sedang berlatih! Attack Power bertambah 10.");
    }

    public void terimaSerangan(double damage) {
        this.health -= damage;
        System.out.println(this.nama + " menerima damage sebesar " + damage + "!");
    }
}

class HeroStrength extends Hero {
    private String tipe = "Strength";

    public HeroStrength(String nama, double health, double attackPower) {
        super(nama, health, attackPower);
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Tipe         : " + this.tipe);
    }

    @Override
    public void terimaSerangan(double damage) {
        double damageDiterima = damage * 0.5;
        System.out.println(this.nama + " menahan serangan! Pertahanan Strength aktif.");
        super.terimaSerangan(damageDiterima);
    }
}

public class Main {
    public static void main(String[] args) {
        Hero hero1 = new Hero("Zilong", 1000.0, 150.0);
        HeroStrength hero2 = new HeroStrength("Gatotkaca", 1500.0, 120.0);

        System.out.println("=== STATUS AWAL HERO ===");
        hero1.display();
        System.out.println("------------------------");
        hero2.display();
        
        System.out.println("\n=== SESI LATIHAN ===");
        hero1.berlatih();
        hero2.berlatih();

        System.out.println("\n=== TERKENA SERANGAN ===");
        hero1.terimaSerangan(50);
        hero2.terimaSerangan(50);

        System.out.println("\n=== STATUS AKHIR HERO ===");
        hero1.display();
        System.out.println("------------------------");
        hero2.display();
    }
}