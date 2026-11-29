/**
 * Data perangkat komputer laboratorium.
 */
public class Perangkat {
    private int id;
    private String nama;
    private String jenis;
    private String lokasi;
    private String spesifikasi;
    private String kondisi;

    public Perangkat(int id, String nama, String jenis, String lokasi,
                     String spesifikasi, String kondisi) {
        this.id = id;
        this.nama = nama;
        this.jenis = jenis;
        this.lokasi = lokasi;
        this.spesifikasi = spesifikasi;
        this.kondisi = kondisi;
    }

    public int getId() { return id; }
    public String getNama() { return nama; }
    public String getJenis() { return jenis; }
    public String getLokasi() { return lokasi; }
    public String getSpesifikasi() { return spesifikasi; }
    public String getKondisi() { return kondisi; }

    public void setKondisi(String kondisi) { this.kondisi = kondisi; }
}
