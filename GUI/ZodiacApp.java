import javax.swing.*;
import java.awt.*;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public class ZodiacApp {
    private static UserDAO userDAO = new UserDAO();
    private static JLabel statusLabel = new JLabel("Ready");
    private static JButton saveButton = new JButton("Hitung & Simpan");
    private static DefaultListModel<String> listModel = new DefaultListModel<>();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Jendela utama
            JFrame frame = new JFrame("Cek Bintang (Zodiak)");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout(10, 10));

            // Panel bagian Input
            JPanel panelForm = new JPanel(new GridLayout(3, 2, 8, 8));
            panelForm.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

            JLabel labelNama = new JLabel("Nama:");
            JTextField inputNama = new JTextField(15);

            JLabel labelTanggal = new JLabel("Tanggal Lahir:");
            Integer[] daftarTanggal = new Integer[31];
            for (int i = 0; i < 31; i++) {
                daftarTanggal[i] = i + 1;
            }
            JComboBox<Integer> pilihTanggal = new JComboBox<>(daftarTanggal);

            JLabel labelBulan = new JLabel("Bulan Lahir:");
            String[] daftarBulan = {
                "Januari", "Februari", "Maret", "April", "Mei", "Juni",
                "Juli", "Agustus", "September", "Oktober", "November", "Desember"
            };
            JComboBox<String> pilihBulan = new JComboBox<>(daftarBulan);

            panelForm.add(labelNama);
            panelForm.add(inputNama);
            panelForm.add(labelTanggal);
            panelForm.add(pilihTanggal);
            panelForm.add(labelBulan);
            panelForm.add(pilihBulan);

            // Bagian tengah: Tombol & Hasil
            JPanel panelTengah = new JPanel(new BorderLayout(5, 10));
            panelTengah.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));

            JButton tombolCek = new JButton("Cek Bintang");
            JLabel labelHasil = new JLabel("Masukkan nama dan tanggal lahir Anda", SwingConstants.CENTER);
            labelHasil.setFont(new Font("SansSerif", Font.BOLD, 13));
            labelHasil.setForeground(new Color(0, 102, 204));

            JPanel bungkusTombol = new JPanel(new FlowLayout());
            bungkusTombol.add(tombolCek);
            bungkusTombol.add(saveButton);

            panelTengah.add(bungkusTombol, BorderLayout.NORTH);
            panelTengah.add(labelHasil, BorderLayout.CENTER);

            // Bagian bawah: Riwayat dari Database & Status
            JPanel panelBawah = new JPanel(new BorderLayout(5, 5));
            panelBawah.setBorder(BorderFactory.createEmptyBorder(5, 15, 15, 15));

            JList<String> listRiwayat = new JList<>(listModel);
            JScrollPane scrollRiwayat = new JScrollPane(listRiwayat);
            scrollRiwayat.setPreferredSize(new Dimension(380, 140));
            scrollRiwayat.setBorder(BorderFactory.createTitledBorder("Riwayat di Database"));

            panelBawah.add(scrollRiwayat, BorderLayout.CENTER);
            panelBawah.add(statusLabel, BorderLayout.SOUTH);

            // Aksi tombol Cek Bintang (tanpa simpan ke DB)
            tombolCek.addActionListener(e -> {
                String nama = inputNama.getText().trim();
                if (nama.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Nama tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int tanggal = (Integer) pilihTanggal.getSelectedItem();
                int bulan = pilihBulan.getSelectedIndex() + 1;

                if (!isTanggalValid(tanggal, bulan)) {
                    labelHasil.setText("Tanggal tidak valid untuk bulan tersebut!");
                    statusLabel.setText("Input tanggal tidak valid");
                    return;
                }

                User pengguna = new User(nama, tanggal, bulan);
                labelHasil.setText(pengguna.greeting());
                statusLabel.setText("Berhasil dicek (belum disimpan)");
            });

            // Aksi tombol Hitung & Simpan (simpan ke DB via UserDAO)
            saveButton.addActionListener(e -> {
                String nama = inputNama.getText().trim();
                if (nama.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Nama tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int tanggal = (Integer) pilihTanggal.getSelectedItem();
                int bulan = pilihBulan.getSelectedIndex() + 1;

                if (!isTanggalValid(tanggal, bulan)) {
                    labelHasil.setText("Tanggal tidak valid untuk bulan tersebut!");
                    statusLabel.setText("Input tanggal tidak valid");
                    return;
                }

                User pengguna = new User(nama, tanggal, bulan);
                String zodiak = pengguna.determineZodiac();
                labelHasil.setText(pengguna.greeting());

                // Pakai tahun 2000 (kabisat) karena form tidak memiliki input tahun
                Date sqlDate = Date.valueOf(LocalDate.of(2000, bulan, tanggal));

                try {
                    userDAO.insertUser(nama, sqlDate, zodiak);
                    statusLabel.setText("Data berhasil disimpan ke database!");
                    loadDataFromDB();
                    inputNama.setText("");
                } catch (SQLException ex) {
                    statusLabel.setText("Gagal menyimpan: " + ex.getMessage());
                    JOptionPane.showMessageDialog(frame, "Error Database:\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

            // Gabungkan semua panel ke frame
            JPanel containerAtas = new JPanel(new BorderLayout());
            containerAtas.add(panelForm, BorderLayout.NORTH);
            containerAtas.add(panelTengah, BorderLayout.CENTER);

            frame.add(containerAtas, BorderLayout.NORTH);
            frame.add(panelBawah, BorderLayout.CENTER);

            // Muat data awal dari database saat aplikasi dibuka
            loadDataFromDB();

            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }

    private static boolean isTanggalValid(int tanggal, int bulan) {
        if (bulan == 2 && tanggal > 29) return false;
        if ((bulan == 4 || bulan == 6 || bulan == 9 || bulan == 11) && tanggal > 30) return false;
        return true;
    }

    private static void loadDataFromDB() {
        listModel.clear();
        try {
            List<String> users = userDAO.getAllUsers();
            for (String u : users) {
                listModel.addElement(u);
            }
            statusLabel.setText("Data dimuat (" + users.size() + " baris)");
        } catch (SQLException ex) {
            statusLabel.setText("Gagal memuat DB: " + ex.getMessage());
        }
    }
}
