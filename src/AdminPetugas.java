/**
 * Representasi akun admin/petugas berdasarkan proyek kelompok.
 */
public class AdminPetugas {
    private int id;
    private String nama;
    private String username;
    private String password;
    private String role;

    public AdminPetugas(int id, String nama, String username, String password, String role) {
        this.id = id;
        this.nama = nama;
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public boolean login(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    public int getId() { return id; }
    public String getNama() { return nama; }
    public String getUsername() { return username; }
    public String getRole() { return role; }
}
