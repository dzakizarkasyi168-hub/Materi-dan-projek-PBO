
package Pertemuan_08;

// ==========================================
// PERTEMUAN 8 - INHERITANCE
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

    public void tampilkanInfo() {
        System.out.println(namaWahana + " - Rp" + hargaTiket);
    }
}

// ==========================================
// PERTEMUAN 8 - SUBCLASS
// ==========================================

class RollerCoaster extends Wahana {

    public RollerCoaster() {
        super("Roller Coaster", 50000);
    }
}

class Bianglala extends Wahana {

    public Bianglala() {
        super("Bianglala", 30000);
    }
}

class RumahHantu extends Wahana {

    public RumahHantu() {
        super("Rumah Hantu", 25000);
    }
}

class KoraKora extends Wahana {

    public KoraKora() {
        super("Kora-Kora", 35000);
    }
}
