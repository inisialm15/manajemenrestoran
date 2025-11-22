package manajemenrestoran;
public class Diskon extends MenuItem {
    private double besarDiskon;

    public Diskon(String nama, double besarDiskon) {
        super(nama, 0, "Diskon"); // Harga 0 karena ini pengurang
        this.besarDiskon = besarDiskon;
    }

    @Override
    public void tampilMenu() {
        System.out.println("Promo: " + nama + " | Potongan: Rp" + besarDiskon);
    }

    public double getBesarDiskon() {
        return besarDiskon;
    }
}