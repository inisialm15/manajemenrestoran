package manajemenrestoran;
public abstract class MenuItem {
    // Encapsulation: atribut bersifat private/protected
    protected String nama;
    protected double harga;
    protected String kategori;

    public MenuItem(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    // Metode abstrak (Polymorphism)
    public abstract void tampilMenu();

    // Getter methods
    public String getNama() { return nama; }
    public double getHarga() { return harga; }
    public String getKategori() { return kategori; }
}