import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.NumberFormat;
import java.util.Locale;

public class ProductMenu extends JFrame {
    public static void main(String[] args) {
        // buat object window
        ProductMenu menu = new ProductMenu();
        // atur ukuran window
        menu.setSize(700, 500);
        // letakkan window di tengah layar
        menu.setLocationRelativeTo(null);
        // isi window
        menu.setContentPane(menu.mainPanel);
        // ubah warna background
        menu.getContentPane().setBackground(Color.WHITE);
        // tampilkan window
        menu.setVisible(true);
        // agar program ikut berhenti saat window diclose
        menu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // index baris yang diklik
    private int selectedIndex = -1;
    // list untuk menampung semua produk
    private ArrayList<Product> listProduct;
    private Database database;

    // Komponen UI
    private JPanel mainPanel;
    private JTextField idField;
    private JTextField namaField;
    private JTextField hargaField;
    private JTable productTable;
    private JButton addUpdateButton;
    private JButton cancelButton;
    private JComboBox<String> kategoriComboBox;
    private JButton deleteButton;
    private JLabel titleLabel;
    private JLabel idLabel;
    private JLabel namaLabel;
    private JLabel hargaLabel;
    private JLabel kategoriLabel;
    private JTextField stokField;
    private JRadioButton tersediaRadioButton;
    private JRadioButton habisRadioButton;
    private JLabel stokLabel;
    private JLabel statusLabel;
    private ButtonGroup statusButtonGroup;

    // constructor
    public ProductMenu() {
        // inisialisasi listProduct
        listProduct = new ArrayList<>();
        // buat objek database
        database = new Database();

        // Inisialisasi ButtonGroup untuk radio button
        statusButtonGroup = new ButtonGroup();
        statusButtonGroup.add(tersediaRadioButton);
        statusButtonGroup.add(habisRadioButton);

        // Set default radio button
        tersediaRadioButton.setSelected(true);

        // isi tabel produk
        productTable.setModel(setTable());
        // ubah styling title
        titleLabel.setFont(titleLabel.getFont().deriveFont(Font.BOLD, 25f));
        // atur isi combo box (gunakan daftar kategori)
        String[] kategoriList = {"Elektronik", "Makanan", "Minuman", "Pakaian", "Alat Tulis"};
        kategoriComboBox.setModel(new DefaultComboBoxModel<>(kategoriList));
        // sembunyikan button delete
        deleteButton.setVisible(false);

        // saat tombol add/update ditekan
        addUpdateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (selectedIndex == -1){
                    insertData();
                } else {
                    updateData();
                }
            }
        });

        // saat tombol delete ditekan
        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteData();
            }
        });

        // saat tombol cancel ditekan
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearForm();
            }
        });

        // saat salah satu baris tabel ditekan
        productTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                // ubah selectedIndex menjadi baris tabel yang diklik
                selectedIndex = productTable.getSelectedRow();

                if (selectedIndex >= 0) { // Pastikan baris valid dipilih
                    try {
                        Object idObj = productTable.getModel().getValueAt(selectedIndex, 1);
                        String curId = (idObj != null) ? idObj.toString() : "";

                        Object namaObj = productTable.getModel().getValueAt(selectedIndex, 2);
                        String curNama = (namaObj != null) ? namaObj.toString() : "";

                        Object hargaObj = productTable.getModel().getValueAt(selectedIndex, 3);
                        String curHarga = (hargaObj != null) ? hargaObj.toString().replace("Rp", "").replace(".", "").replace(",", ".").trim() : "0";

                        Object kategoriObj = productTable.getModel().getValueAt(selectedIndex, 4);
                        String curKategori = (kategoriObj != null) ? kategoriObj.toString() : "";

                        Object stokObj = productTable.getModel().getValueAt(selectedIndex, 5);
                        String curStok = (stokObj != null) ? stokObj.toString() : "0";

                        Object statusObj = productTable.getModel().getValueAt(selectedIndex, 6);
                        String curStatus = (statusObj != null) ? statusObj.toString() : "Tersedia";

                        // ubah isi textfield dan combo box
                        idField.setText(curId);
                        namaField.setText(curNama);
                        hargaField.setText(curHarga);
                        stokField.setText(curStok);
                        kategoriComboBox.setSelectedItem(curKategori);

                        // set radio button status
                        if (curStatus.equals("Tersedia")) {
                            tersediaRadioButton.setSelected(true);
                        } else {
                            habisRadioButton.setSelected(true);
                        }

                        // Nonaktifkan field ID agar tidak bisa diubah saat update
                        idField.setEditable(false);

                        // ubah button "Add" menjadi "Update"
                        addUpdateButton.setText("Update");
                        // tampilkan button delete
                        deleteButton.setVisible(true);

                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(null, "Terjadi kesalahan saat membaca data dari tabel: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
    }

    public final DefaultTableModel setTable() {
        // tentukan kolom tabel
        Object[] cols = {"No", "ID Produk", "Nama Produk", "Harga", "Kategori", "Stok", "Status"};
        // buat objek tabel dengan kolom yang sudah dibuat
        DefaultTableModel tmp = new DefaultTableModel(null, cols) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Membuat tabel tidak bisa diedit
            }
        };

        try{
            ResultSet resultSet = database.selectQuery("SELECT * FROM product");
            NumberFormat rupiahFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
            int i = 0;
            while(resultSet.next()){
                Object[] row = new Object[7];
                row[0] = i + 1;
                row[1] = resultSet.getString("id");
                row[2] = resultSet.getString("nama");
                row[3] = rupiahFormat.format(resultSet.getDouble("harga"));
                row[4] = resultSet.getString("kategori");
                row[5] = resultSet.getInt("stok");
                row[6] = resultSet.getString("status");
                tmp.addRow(row);
                i++;
            }
        } catch (SQLException e){
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
        return tmp;
    }
    public void insertData() {
        try {
            // --- Langkah 1: Ambil semua data dari form ---
            String id = idField.getText().trim();
            String nama = namaField.getText().trim();

            // --- Langkah 2: Validasi input yang kosong (sebelum ke database) ---
            if (id.isEmpty() || nama.isEmpty() || hargaField.getText().trim().isEmpty() || stokField.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Semua kolom harus diisi!", "Error", JOptionPane.ERROR_MESSAGE);
                return; // Hentikan proses jika ada yang kosong
            }

            // --- Langkah 3: Cek duplikasi ID di database ---
            String checkIdQuery = "SELECT COUNT(*) FROM product WHERE id='" + id + "'";
            ResultSet rs = database.selectQuery(checkIdQuery);
            if (rs.next() && rs.getInt(1) > 0) {
                // Jika hasil count > 0, berarti ID sudah ada
                JOptionPane.showMessageDialog(this, "ID Produk sudah ada!", "Error", JOptionPane.ERROR_MESSAGE);
                rs.close(); // Selalu tutup ResultSet setelah digunakan
                return;     // Hentikan proses insert
            }
            rs.close(); // Tutup ResultSet

            // --- Langkah 4: Jika semua validasi lolos, lanjutkan proses INSERT ---
            String hargaStr = hargaField.getText().replace(',', '.');
            double harga = Double.parseDouble(hargaStr);
            int stok = Integer.parseInt(stokField.getText());
            String kategori = kategoriComboBox.getSelectedItem().toString();
            String status = tersediaRadioButton.isSelected() ? "Tersedia" : "Habis";

            // Buat query INSERT
            String sqlQuery = "INSERT INTO product (id, nama, harga, kategori, stok, status) VALUES ('" + id + "', '" + nama + "', " + harga + ", '" + kategori + "', " + stok + ", '" + status + "')";
            int result = database.insertUpdateDeleteQuery(sqlQuery);

            if (result > 0) {
                // update tabel
                productTable.setModel(setTable());
                // bersihkan form
                clearForm();
                // feedback
                JOptionPane.showMessageDialog(this, "Data berhasil ditambahkan");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Harga dan Stok harus berupa angka yang valid!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException ex) {
            // Tangani error SQL secara spesifik
            JOptionPane.showMessageDialog(this, "Terjadi kesalahan database: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            // Tangani error umum lainnya
            JOptionPane.showMessageDialog(this, "Terjadi error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    public void updateData() {
        try {
            // ambil data dari form
            String id = idField.getText().trim();
            String nama = namaField.getText().trim();

            // Validasi input
            if (id.isEmpty() || nama.isEmpty()) {
                JOptionPane.showMessageDialog(null, "ID dan Nama tidak boleh kosong!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String hargaStr = hargaField.getText().replace(',', '.');
            double harga = Double.parseDouble(hargaStr);

            int stok = Integer.parseInt(stokField.getText());
            String kategori = kategoriComboBox.getSelectedItem().toString();
            String status = tersediaRadioButton.isSelected() ? "Tersedia" : "Habis";

            // Update query untuk include stok dan status
            String sqlQuery = "UPDATE product SET nama='" + nama + "', harga=" + harga + ", kategori='" + kategori + "', stok=" + stok + ", status='" + status + "' WHERE id='" + id + "'";
            int result = database.insertUpdateDeleteQuery(sqlQuery);

            if (result > 0) {
                // update tabel
                productTable.setModel(setTable());
                // bersihkan form
                clearForm();
                // feedback
                JOptionPane.showMessageDialog(null, "Data berhasil diupdate!");
            } else {
                JOptionPane.showMessageDialog(null, "Data tidak ditemukan!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex){
            JOptionPane.showMessageDialog(null, "Harga dan Stok harus berupa angka yang valid!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void deleteData() {
        // Tampilkan dialog konfirmasi
        int confirmation = JOptionPane.showConfirmDialog(
                mainPanel,
                "Apakah Anda yakin ingin menghapus data ini?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmation == JOptionPane.YES_OPTION) {
            try {
                String id = idField.getText();
                String sqlQuery = "DELETE FROM product WHERE id='" + id + "'";
                int result = database.insertUpdateDeleteQuery(sqlQuery);

                if (result > 0) {
                    // update tabel
                    productTable.setModel(setTable());
                    // bersihkan form
                    clearForm();
                    // feedback
                    JOptionPane.showMessageDialog(null, "Data berhasil dihapus!");
                } else {
                    JOptionPane.showMessageDialog(null, "Data tidak ditemukan!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public void clearForm() {
        // kosongkan semua textfield dan combo box
        idField.setText("");
        namaField.setText("");
        hargaField.setText("");
        stokField.setText("");
        kategoriComboBox.setSelectedIndex(0);

        // Reset radio button ke default
        tersediaRadioButton.setSelected(true);

        idField.setEditable(true);

        // ubah button "Update" menjadi "Add"
        addUpdateButton.setText("Add");
        // sembunyikan button delete
        deleteButton.setVisible(false);
        // ubah selectedIndex menjadi -1 (tidak ada baris yang dipilih)
        selectedIndex = -1;
    }

    private void createUIComponents() {
        // TODO: place custom component creation code here
    }
}