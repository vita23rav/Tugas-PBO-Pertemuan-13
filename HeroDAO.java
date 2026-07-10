import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HeroDAO {
    
    // Method untuk MENYIMPAN (Insert) objek Hero ke DB
    public void simpanPahlawan(Hero h) {
        
        // Query SQL dengan TANDA TANYA (?) sebagai pengaman (Anti-Injection)
        String sql = "INSERT INTO hero (nama, level) VALUES (?, ?)";

        // Try-With-Resources: Buka Koneksi dan Siapkan Statement
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
             
            // Inject data dari objek 'h' ke dalam tanda tanya '?' berurutan
            pst.setString(1, h.getNama()); // Tanda tanya ke-1 diisi Nama
            pst.setInt(2, h.getLevel());   // Tanda tanya ke-2 diisi Level
            
            // TARIK PELATUK! Eksekusi ke database.
            pst.executeUpdate();
            System.out.println("SUKSES: Hero " + h.getNama() + " berhasil masuk DB!");
            
        } catch (SQLException e) {
            System.out.println("GAGAL: Terjadi Error SQL - " + e.getMessage());
        }
    }
    // Jangan lupa import java.util.ArrayList dan List (Ketik di atas sendiri nanti)
    // Method untuk MEMBACA (Select) semua isi tabel
    public List<Hero> ambilSemuaHero() {
        List<Hero> daftarHero = new ArrayList<>();
        String sql = "SELECT * FROM hero"; // Ambil semua baris

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql);
             // EKSEKUSI BACA! Hasilnya tertampung di ResultSet (Tabel Virtual)
             ResultSet rs = pst.executeQuery()) {

            // Looping membaca tabel virtual baris per baris ke bawah
            while (rs.next()) {
                // Bikin objek Hero kosong, lalu rakit satu per satu
                Hero h = new Hero();
                h.setId(rs.getInt("id"));       // Ambil int dari kolom 'id' DB
                h.setNama(rs.getString("nama"));  // Ambil string dari kolom 'nama' DB
                h.setlevel(rs.getInt("level"));
                
                // Masukkan objek yang udah dirakit ke dalam ArrayList
                daftarHero.add(h); 
            }
        } catch (SQLException e) {
            System.out.println("Error pas narik data: " + e.getMessage());
        }
        return daftarHero; // Kembalikan isi tas ArrayList
    }
    // Method untuk menghapus hero
public void hapusHero(int idTarget) {

    String sql = "DELETE FROM Hero WHERE id = ?";

    try (Connection conn = DatabaseConfig.getConnection();
         PreparedStatement pst = conn.prepareStatement(sql)) {

        pst.setInt(1, idTarget);
        pst.executeUpdate();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
} // Ini kurung tutup milik class HeroDAO