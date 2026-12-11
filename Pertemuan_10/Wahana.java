
package Pertemuan_10;

public class Wahana {
    private String namaWahana;
    private int hargaTiket;

    public Wahana(String namaWahana, int hargaTiket) {
        this.namaWahana = namaWahana;
        this.hargaTiket = hargaTiket;
    }

    public String getNamaWahana() {
        return namaWahana;
    }

    public int getHargaTiket() {
        return hargaTiket;
    }

    public void tampilkanInfo() {
        System.out.println(namaWahana + " - Harga dasar: Rp" + hargaTiket);
    }
}

class RollerCoaster extends Wahana {
    public RollerCoaster() {
        super("Roller Coaster", 50000);
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Roller Coaster - Harga dasar: Rp" + getHargaTiket());
    }
}

class Bianglala extends Wahana {
    public Bianglala() {
        super("Bianglala", 30000);
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Bianglala - Harga dasar: Rp" + getHargaTiket());
    }
}

class RumahHantu extends Wahana {
    public RumahHantu() {
        super("Rumah Hantu", 25000);
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Rumah Hantu - Harga dasar: Rp" + getHargaTiket());
    }
}

class KoraKora extends Wahana {
    public KoraKora() {
        super("Kora-Kora", 35000);
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("Kora-Kora - Harga dasar: Rp" + getHargaTiket());
    }
}
