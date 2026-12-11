
package Pertemuan_08;

// ==========================================
// PERTEMUAN 5-7 - ENCAPSULATION
// ==========================================

public class TiketWahana {

    private int pilihanWahana;
    private int jumlahTiket;

    // Constructor
    public TiketWahana() {
        pilihanWahana = 0;
        jumlahTiket = 0;
    }

    // Setter
    public void setPilihanWahana(int pilihanWahana) {
        this.pilihanWahana = pilihanWahana;
    }

    public void setJumlahTiket(int jumlahTiket) {
        if (jumlahTiket > 0) {
            this.jumlahTiket = jumlahTiket;
        }
    }

    // Getter
    public int getPilihanWahana() {
        return pilihanWahana;
    }

    public int getJumlahTiket() {
        return jumlahTiket;
    }
}
