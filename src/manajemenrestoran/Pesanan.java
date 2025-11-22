package manajemenrestoran;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Pesanan {
    private ArrayList<MenuItem> listPesanan = new ArrayList<>();

    public void tambahPesanan(MenuItem item) {
        listPesanan.add(item);
        System.out.println(item.getNama() + " ditambahkan ke pesanan.");
    }

    public double hitungTotal() {
        double total = 0;
        double totalDiskon = 0;

        for (MenuItem item : listPesanan) {
            if (item instanceof Diskon) {
                totalDiskon += ((Diskon) item).getBesarDiskon();
            } else {
                total += item.getHarga();
            }
        }

        double grandTotal = total - totalDiskon;
        return (grandTotal < 0) ? 0 : grandTotal; // Mencegah minus
    }

    public void cetakStruk() {
        System.out.println("\n=== STRUK PESANAN ===");
        for (MenuItem item : listPesanan) {
            if (item instanceof Diskon) {
                System.out.println("- " + item.getNama() + " (Potongan): -Rp" + ((Diskon)item).getBesarDiskon());
            } else {
                System.out.println("- " + item.getNama() + ": Rp" + item.getHarga());
            }
        }
        System.out.println("---------------------");
        System.out.println("Total Bayar: Rp" + hitungTotal());
    }

    // I/O File: Simpan Struk
    public void simpanStrukKeFile() {
        try (FileWriter writer = new FileWriter("struk.txt")) {
            writer.write("=== STRUK PESANAN ===\n");
            for (MenuItem item : listPesanan) {
                writer.write(item.getNama() + " : Rp" + item.getHarga() + "\n");
            }
            writer.write("Total Bayar: Rp" + hitungTotal());
            System.out.println("Struk berhasil dicetak ke struk.txt");
        } catch (IOException e) {
            System.out.println("Gagal mencetak struk: " + e.getMessage());
        }
    }
}