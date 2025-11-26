import java.util.ArrayList;

class Product {
    protected String name;
    protected double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    // harga dasar
    public double getTotalPrice() {
        return price;
    }
}

class Food extends Product {
    public Food(String name, double price) {
        super(name, price);
    }

    @Override
    public double getTotalPrice() {
        return price - (price * 0.10); // diskon 10%
    }
}

class Drink extends Product {
    public Drink(String name, double price) {
        super(name, price);
    }

    @Override
    public double getTotalPrice() {
        return price + (price * 0.05); // pajak 5%
    }
}

class Snack extends Product {
    public Snack(String name, double price) {
        super(name, price);
    }

    @Override
    public double getTotalPrice() {
        double d = price - (price * 0.05); // diskon
        return d + (d * 0.02); // pajak 2%
    }
}

public class KasirApp {
    public static void main(String[] args) {

        ArrayList<Product> barang = new ArrayList<>();

        // isi contoh barang
        barang.add(new Food("Nasi Goreng", 15000));
        barang.add(new Drink("Es Teh", 5000));
        barang.add(new Snack("Keripik", 8000));
        barang.add(new Food("Mie Ayam", 13000));
        barang.add(new Drink("Jus Alpukat", 12000));

        double total = 0;

        System.out.println("=== Daftar Belanja ===");

        for (Product p : barang) {
            String jenis = p.getClass().getSimpleName();
            double akhir = p.getTotalPrice();

            System.out.println("----------------------");
            System.out.println("Nama   : " + p.name);
            System.out.println("Jenis  : " + jenis);
            System.out.println("Harga  : " + p.price);
            System.out.println("Akhir  : " + akhir);

            total += akhir;
        }

        System.out.println("----------------------");
        System.out.println("Total Belanja : " + total);
    }
}
