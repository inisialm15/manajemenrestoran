package manajemenrestoran;

public class Makanan extends MenuItem {

    // Constructor jadi lebih pendek
    public Makanan(String nama, double harga) {
        super(nama, harga, "Makanan");
    }

    @Override
    public void tampilMenu() {
        // Tidak lagi menampilkan jenis makanan
        System.out.println("Makanan: " + getNama() + " | Harga: Rp" + getHarga());
    }
}