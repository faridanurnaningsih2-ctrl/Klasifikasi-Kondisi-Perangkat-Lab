/**
 * Menyimpan hasil klasifikasi kondisi perangkat.
 */
public class Klasifikasi {
    private int id;
    private Perangkat perangkat;
    private DataKondisi dataKondisi;
    private String hasil;
    private String tanggal;

    public Klasifikasi(int id, Perangkat perangkat, DataKondisi dataKondisi,
                       String hasil, String tanggal) {
        this.id = id;
        this.perangkat = perangkat;
        this.dataKondisi = dataKondisi;
        this.hasil = hasil;
        this.tanggal = tanggal;
    }

    public int getId() { return id; }
    public Perangkat getPerangkat() { return perangkat; }
    public DataKondisi getDataKondisi() { return dataKondisi; }
    public String getHasil() { return hasil; }
    public String getTanggal() { return tanggal; }
}
