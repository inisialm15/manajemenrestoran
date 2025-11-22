package manajemenrestoran;

public class Minuman extends MenuItem {

    // Constructor jadi lebih pendek
    public Minuman(String nama, double harga) {
        super(nama, harga, "Minuman");
    }

    @Override
    public void tampilMenu() {
        // Tidak lagi menampilkan jenis minuman
        System.out.println("Minuman: " + getNama() + " | Harga: Rp" + getHarga());
    }
}