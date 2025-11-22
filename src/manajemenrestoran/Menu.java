package manajemenrestoran;
import java.io.*;
import java.util.ArrayList;

public class Menu {
    private ArrayList<MenuItem> daftarMenu = new ArrayList<>();
    private final String FILE_NAME = "menu.txt";

    // Menambah item ke list
    public void tambahItem(MenuItem item) {
        daftarMenu.add(item);
    }

    // Menampilkan semua menu
    public void tampilkanMenu() {
        System.out.println("\n=== DAFTAR MENU RESTORAN ===");
        int i = 1;
        for (MenuItem item : daftarMenu) {
            System.out.print(i + ". ");
            item.tampilMenu(); // Polymorphism berjalan di sini
            i++;
        }
    }

    public MenuItem getItem(int index) {
        if (index >= 0 && index < daftarMenu.size()) {
            return daftarMenu.get(index);
        }
        return null;
    }

    // I/O File: Menyimpan Menu ke File
    // ... (import sama)

    // UPDATE METHOD SIMPAN
    public void simpanMenuKeFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (MenuItem item : daftarMenu) {
                // Format simpan jadi lebih pendek: Tipe;Nama;Harga
                if (item instanceof Makanan) {
                    writer.write("Makanan;" + item.getNama() + ";" + item.getHarga());
                } else if (item instanceof Minuman) {
                    writer.write("Minuman;" + item.getNama() + ";" + item.getHarga());
                } else if (item instanceof Diskon) {
                    // Diskon tetap perlu atribut khususnya (besar diskon)
                    writer.write("Diskon;" + item.getNama() + ";" + ((Diskon)item).getBesarDiskon());
                }
                writer.newLine();
            }
            System.out.println("Data menu berhasil disimpan!");
        } catch (IOException e) {
            System.out.println("Gagal menyimpan file: " + e.getMessage());
        }
    }

    // UPDATE METHOD MUAT (LOAD)
    public void muatMenuDariFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts[0].equals("Makanan")) {
                    // Hanya ambil nama (parts[1]) dan harga (parts[2])
                    daftarMenu.add(new Makanan(parts[1], Double.parseDouble(parts[2])));
                } else if (parts[0].equals("Minuman")) {
                    // Hanya ambil nama (parts[1]) dan harga (parts[2])
                    daftarMenu.add(new Minuman(parts[1], Double.parseDouble(parts[2])));
                } else if (parts[0].equals("Diskon")) {
                    daftarMenu.add(new Diskon(parts[1], Double.parseDouble(parts[2])));
                }
            }
        } catch (IOException e) {
            System.out.println("Gagal memuat file.");
        }
    }
// ...
}