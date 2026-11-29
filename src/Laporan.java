/**
 * Representasi laporan hasil klasifikasi.
 * Sesuaikan method dengan kode laporan asli kelompok.
 */
public class Laporan {
    private int id;
    private String jenisLaporan;
    private String hasilLaporan;

    public Laporan(int id, String jenisLaporan, String hasilLaporan) {
        this.id = id;
        this.jenisLaporan = jenisLaporan;
        this.hasilLaporan = hasilLaporan;
    }

    public int getId() { return id; }
    public String getJenisLaporan() { return jenisLaporan; }
    public String getHasilLaporan() { return hasilLaporan; }

    public void buatLaporan() {
        System.out.println("Laporan: " + jenisLaporan);
        System.out.println(hasilLaporan);
    }

    public void cetakLaporan() {
        buatLaporan();
    }
}
