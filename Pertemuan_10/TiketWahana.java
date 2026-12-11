
package Pertemuan_10;

public class TiketWahana {

    private int pilihanWahana;
    private int jumlahTiket;
    private int jenisTiket;

    public TiketWahana() {
        pilihanWahana = 0;
        jumlahTiket = 0;
        jenisTiket = 0;
    }

    public void setPilihanWahana(int pilihanWahana) {
        this.pilihanWahana = pilihanWahana;
    }

    public int getPilihanWahana() {
        return pilihanWahana;
    }

    public void setJumlahTiket(int jumlahTiket) {
        if (jumlahTiket > 0) {
            this.jumlahTiket = jumlahTiket;
        }
    }

    public int getJumlahTiket() {
        return jumlahTiket;
    }

    public void setJenisTiket(int jenisTiket) {
        if (jenisTiket >= 1 && jenisTiket <= 3) {
            this.jenisTiket = jenisTiket;
        }
    }

    public int getJenisTiket() {
        return jenisTiket;
    }

    public String getNamaJenisTiket() {
        switch (jenisTiket) {
            case 1:
                return "Reguler";
            case 2:
                return "Fast Track";
            case 3:
                return "VIP";
            default:
                return "Tidak diketahui";
        }
    }

    public int getBiayaTambahan() {
        switch (jenisTiket) {
            case 1:
                return 0;
            case 2:
                return 20000;
            case 3:
                return 40000;
            default:
                return 0;
        }
    }
}
