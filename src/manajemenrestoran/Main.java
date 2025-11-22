package manajemenrestoran;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Menu menuRestoran = new Menu();
        Pesanan pesanan = new Pesanan();

        // Muat data menu jika ada file tersimpan sebelumnya
        menuRestoran.muatMenuDariFile();

        boolean berjalan = true;

        while (berjalan) {
            System.out.println("\n=== SISTEM MANAJEMEN RESTORAN ===");
            System.out.println("1. Tambah Item Baru ke Menu");
            System.out.println("2. Tampilkan Menu");
            System.out.println("3. Pesan Menu");
            System.out.println("4. Hitung Total & Cetak Struk");
            System.out.println("5. Simpan Menu & Keluar");
            System.out.print("Pilih menu: ");

            try {
                int pilihan = scanner.nextInt();
                scanner.nextLine(); // Membersihkan buffer enter

                switch (pilihan) {
                    case 1:
                        System.out.println("\n--- Tambah Menu Baru ---");
                        System.out.print("Pilih Tipe (1.Makanan, 2.Minuman, 3.Diskon): ");
                        int jenis = scanner.nextInt();
                        scanner.nextLine(); // Membersihkan buffer

                        System.out.print("Masukkan Nama Menu: ");
                        String nama = scanner.nextLine();

                        if (jenis == 1) {
                            System.out.print("Masukkan Harga: ");
                            double harga = scanner.nextDouble();
                            // Langsung buat Makanan tanpa atribut 'jenis'
                            menuRestoran.tambahItem(new Makanan(nama, harga));
                            System.out.println("Makanan berhasil ditambahkan!");

                        } else if (jenis == 2) {
                            System.out.print("Masukkan Harga: ");
                            double harga = scanner.nextDouble();
                            // Langsung buat Minuman tanpa atribut 'jenis'
                            menuRestoran.tambahItem(new Minuman(nama, harga));
                            System.out.println("Minuman berhasil ditambahkan!");

                        } else if (jenis == 3) {
                            System.out.print("Besar Potongan Harga (Rp): ");
                            double pot = scanner.nextDouble();
                            menuRestoran.tambahItem(new Diskon(nama, pot));
                            System.out.println("Diskon berhasil ditambahkan!");
                        } else {
                            System.out.println("Tipe tidak valid.");
                        }
                        break;

                    case 2:
                        menuRestoran.tampilkanMenu();
                        break;

                    case 3:
                        menuRestoran.tampilkanMenu();
                        System.out.print("Pilih NOMOR menu yang dipesan: ");
                        int nomorMenu = scanner.nextInt();

                        // Logika sederhana pengecekan index
                        MenuItem item = menuRestoran.getItem(nomorMenu - 1);
                        if (item != null) {
                            pesanan.tambahPesanan(item);
                        } else {
                            System.out.println("Nomor menu tidak ditemukan!");
                        }
                        break;

                    case 4:
                        pesanan.cetakStruk();
                        pesanan.simpanStrukKeFile();
                        break;

                    case 5:
                        menuRestoran.simpanMenuKeFile();
                        System.out.println("Data disimpan. Terima kasih!");
                        berjalan = false;
                        break;

                    default:
                        System.out.println("Pilihan angka tidak valid (1-5).");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Harap masukkan ANGKA, bukan huruf!");
                scanner.nextLine(); // Bersihkan buffer agar tidak looping error
            } catch (Exception e) {
                System.out.println("Terjadi kesalahan: " + e.getMessage());
            }
        }
        scanner.close();
    }
}