/**
 * Data input kondisi perangkat yang terlihat pada dokumentasi:
 * suhu, kinerja, kerusakan fisik, daya tahan baterai, dan tanggal input.
 */
public class DataKondisi {
    private int id;
    private double suhu;
    private String kinerja;
    private String kerusakan;
    private double baterai;
    private String tanggalInput;

    public DataKondisi(int id, double suhu, String kinerja, String kerusakan,
                       double baterai, String tanggalInput) {
        this.id = id;
        this.suhu = suhu;
        this.kinerja = kinerja;
        this.kerusakan = kerusakan;
        this.baterai = baterai;
        this.tanggalInput = tanggalInput;
    }

    public int getId() { return id; }
    public double getSuhu() { return suhu; }
    public String getKinerja() { return kinerja; }
    public String getKerusakan() { return kerusakan; }
    public double getBaterai() { return baterai; }
    public String getTanggalInput() { return tanggalInput; }
}
