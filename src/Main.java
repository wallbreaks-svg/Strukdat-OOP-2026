public class Main {

    public static void main(String[] args) {

        Hewan kucing = new Kucing("Kitty");
        Hewan anjing = new Anjing("Doggy");

        kucing.suara();
        anjing.suara();
    }
}

// superclass
class Hewan {

    private String nama; // Encapsulation

    public Hewan(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public void suara() {
        System.out.println("Hewan bersuara");
    }
}

// subclass 1
class Kucing extends Hewan {

    public Kucing(String nama) {
        super(nama);
    }

    @Override
    public void suara() { // Polymorphism
        System.out.println(getNama() + " berkata: Meong");
    }
}

// subclass 2
class Anjing extends Hewan {

    public Anjing(String nama) {
        super(nama);
    }

    @Override
    public void suara() { // Polymorphism
        System.out.println(getNama() + " berkata: Guk Guk");
    }
}