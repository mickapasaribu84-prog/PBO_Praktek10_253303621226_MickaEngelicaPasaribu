import java.io.Serializable;

public class Member implements Serializable {
    // serialVersionUID disarankan untuk menjaga konsistensi versi objek saat diserialisasi
    private static final long serialVersionUID = 1L;
    
    private String id;
    private String nama;

    // Constructor untuk menset id dan nama member
    public Member(String id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    // Getter untuk ID
    public String getId() {
        return id;
    }

    // Getter untuk Nama
    public String getNama() {
        return nama;
    }
}