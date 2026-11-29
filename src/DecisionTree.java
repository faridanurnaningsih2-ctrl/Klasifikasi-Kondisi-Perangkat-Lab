/**
 * Tempat aturan klasifikasi Decision Tree.
 *
 * Lengkapi aturan di method prediksi() sesuai aturan/class diagram dan
 * implementasi asli kelompok. Screenshot PDF tidak cukup jelas untuk
 * memastikan seluruh ambang batas dan cabang keputusan.
 */
public class DecisionTree {
    public String prediksi(DataKondisi data) {
        if (data == null) {
            throw new IllegalArgumentException("Data kondisi tidak boleh null.");
        }

        // TODO: Masukkan aturan Decision Tree asli dari kode kelompok.
        // Nilai keluaran yang disebutkan pada dokumentasi:
        // "Baik", "Perlu Perawatan", dan "Rusak".
        throw new UnsupportedOperationException(
            "Aturan Decision Tree asli belum dimasukkan."
        );
    }
}
