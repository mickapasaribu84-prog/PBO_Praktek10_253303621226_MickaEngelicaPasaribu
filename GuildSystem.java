import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.util.ArrayList;

public class GuildSystem {
    public static void main(String[] args) {
        String namaFile = "guild_data.dat";

        // =========================================================================
        // 3. PROSES SAVE (Skenario Pertama)
        // =========================================================================
        System.out.println("=== MEMULAI PROSES SAVE ===");
        
        // Buat sebuah ArrayList dengan tipe generics <Member>
        ArrayList<Member> listMemberSave = new ArrayList<>();

        // Isi ArrayList tersebut dengan 3 objek Member secara manual
        listMemberSave.add(new Member("G001", "Micka"));
        listMemberSave.add(new Member("G002", "Slebew Master"));
        listMemberSave.add(new Member("G003", "Pasaribu"));

        // Logika Serialization menggunakan Try-With-Resources agar resource otomatis close()
        try (FileOutputStream fileOut = new FileOutputStream(namaFile);
             ObjectOutputStream objectOut = new ObjectOutputStream(fileOut)) {
            
            // Menyimpan KESELURUHAN ArrayList ke dalam file biner
            objectOut.writeObject(listMemberSave);
            System.out.println("Sukses: Seluruh data member Guild berhasil disave ke '" + namaFile + "'!\n");

        } catch (IOException e) {
            System.err.println("Error saat melakukan Save: " + e.getMessage());
        }


        // =========================================================================
        // 4. PROSES LOAD (Skenario Kedua)
        // =========================================================================
        System.out.println("=== MEMULAI PROSES LOAD ===");
        
        // Logika Deserialization menggunakan Try-With-Resources untuk membaca file biner
        try (FileInputStream fileIn = new FileInputStream(namaFile);
             ObjectInputStream objectIn = new ObjectInputStream(fileIn)) {
            
            // SYARAT MUTLAK: Berkomentar dengan diawali // pada bagian Downcasting ArrayList
            // // Melakukan Downcasting dari hasil readObject() yang bertipe Object menjadi ArrayList<Member> yang spesifik
            @SuppressWarnings("unchecked")
            ArrayList<Member> listMemberLoad = (ArrayList<Member>) objectIn.readObject();

            System.out.println("Sukses: Berhasil meload data dari '" + namaFile + "'.");
            System.out.println("Daftar Member Guild Terdaftar:");
            System.out.println("------------------------------------");

            // Gunakan Foreach loop untuk mencetak semua ID dan Nama Member ke layar terminal
            for (Member member : listMemberLoad) {
                System.out.println("ID: " + member.getId() + " | Nama: " + member.getNama());
            }
            System.out.println("------------------------------------");

        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error saat melakukan Load data: " + e.getMessage());
        }
    }
}