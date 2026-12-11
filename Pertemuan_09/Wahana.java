
package Pertemuan_09;

// ==========================================
// PERTEMUAN 8-9 - INHERITANCE
// SUPERCLASS
// ==========================================

public class Wahana {

    private String namaWahana;
    private int hargaTiket;

    // Constructor
    public Wahana(String namaWahana, int hargaTiket) {
        this.namaWahana = namaWahana;
        this.hargaTiket = hargaTiket;
    }

    // Getter
    public String getNamaWahana() {
        return namaWahana;
    }

    public int getHargaTiket() {
        return hargaTiket;
    }

    // Method superclass
    public void tampilkanInfo() {
        System.out.println(namaWahana + " - Rp" + hargaTiket);
    }
}

// ==========================================
// SUBCLASS 1 - ROLLER COASTER
// ==========================================

class RollerCoaster extends Wahana {

    public RollerCoaster() {
        super("Roller Coaster", 50000);
    }

    // Method Overriding
    @Override
    public void tampilkanInfo() {
        System.out.println(
            "Roller Coaster - Rp50.000 (Wahana Ekstrem)"
        );
    }
}

// ==========================================
// SUBCLASS 2 - BIANG LALA
// ==========================================

class Bianglala extends Wahana {

    public Bianglala() {
        super("Bianglala", 30000);
    }

    // Method Overriding
    @Override
    public void tampilkanInfo() {
        System.out.println(
            "Bianglala - Rp30.000 (Wahana Santai)"
        );
    }
}

// ==========================================
// SUBCLASS 3 - RUMAH HANTU
// ==========================================

class RumahHantu extends Wahana {

    public RumahHantu() {
        super("Rumah Hantu", 25000);
    }

    // Method Overriding
    @Override
    public void tampilkanInfo() {
        System.out.println(
            "Rumah Hantu - Rp25.000 (Wahana Horor)"
        );
    }
}

// ==========================================
// SUBCLASS 4 - KORA-KORA
// ==========================================

class KoraKora extends Wahana {

    public KoraKora() {
        super("Kora-Kora", 35000);
    }

    // Method Overriding
    @Override
    public void tampilkanInfo() {
        System.out.println(
            "Kora-Kora - Rp35.000 (Wahana Air)"
        );
    }
}
