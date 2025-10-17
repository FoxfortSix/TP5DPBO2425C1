public class Product {
    private String id;
    private String nama;
    private double harga;
    private String kategori;
    private int stok;
    private String status; // Tambahkan atribut status

    public Product(String id, String nama, double harga, String kategori, int stok, String status) {
        this.id = id;
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
        this.stok = stok;
        this.status = status;
    }

    // Constructor overload untuk kompatibilitas
/*    public Product(String id, String nama, double harga, String kategori, int stok) {
        this(id, nama, harga, kategori, stok, "Tersedia"); // Default status
    }

    public Product(String id, String nama, double harga, String kategori) {
        this(id, nama, harga, kategori, 0, "Tersedia"); // Default stok dan status
    }*/

    // Getter dan Setter yang sama dengan versi statis
    public void setId(String id) {
        this.id = id;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public void setStok(int stok){
        this.stok = stok;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getStok(){
        return this.stok;
    }

    public String getId() {
        return this.id;
    }

    public String getNama() {
        return this.nama;
    }

    public double getHarga() {
        return this.harga;
    }

    public String getKategori() {
        return this.kategori;
    }

    public String getStatus() {
        return this.status;
    }
}