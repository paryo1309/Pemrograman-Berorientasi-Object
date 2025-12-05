package Kampus.View;
import Kampus.DAO.MahasiswaDAO;
import Kampus.DAO.KelasDAO;
import Kampus.DAO.ProdiDAO;
import Kampus.DAO.SemesterDAO;
import Kampus.model.Mahasiswa;
import Kampus.model.kelas;
import Kampus.model.Prodi;
import Kampus.model.Semester;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MahasiswaGUIFrame extends javax.swing.JFrame {
 private MahasiswaDAO mahasiswaDAO;
    private KelasDAO kelasDAO;
    private ProdiDAO prodiDAO;
    private SemesterDAO semesterDAO;

    private DefaultTableModel tableModel;

    private Map<String, Integer> kelasMap;
    private Map<String, Integer> prodiMap;
    private Map<String, Integer> semesterMap;

    public MahasiswaGUIFrame() {
    initComponents(); 

        // --- INISIALISASI DAO DAN MAPS ---
        mahasiswaDAO = new MahasiswaDAO();
        kelasDAO = new KelasDAO();
        prodiDAO = new ProdiDAO();
        semesterDAO = new SemesterDAO();

        kelasMap = new HashMap<>();
        prodiMap = new HashMap<>();
        semesterMap = new HashMap<>();

        // --- INISIALISASI DefaultTableModel dan ATUR KE JTable desainer ('tabelMahasiswa') ---
        String[] columnNames = {"ID", "NIM", "Nama", "Email", "No. HP", "Kelas", "Prodi", "Semester"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelMahasiswa.setModel(tableModel); // Menggunakan variabel 'tabelMahasiswa' dari desainer

        // --- ATUR ACTION LISTENERS UNTUK TOMBOL ---
        buttonAdd.addActionListener(new AddButtonListener());
        buttonUpdate.addActionListener(new UpdateButtonListener());
        buttonDelete.addActionListener(new DeleteButtonListener());
        buttonClear.addActionListener(e -> clearForm());
        buttonRefresh.addActionListener(e -> {
            populateComboBoxes();
            loadMahasiswaData();
        });

        // --- ATUR LISTENER UNTUK SELEKSI TABEL ---
        tabelMahasiswa.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabelMahasiswa.getSelectedRow() != -1) {
                displaySelectedMahasiswa();
            }
        });

        // --- MUAT DATA AWAL SAAT FRAME DIBUKA ---
        populateComboBoxes();
        loadMahasiswaData();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainContentPanel = new javax.swing.JPanel();
        inputPanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        teksID = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        teksNIM = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        teksNama = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        teksEmail = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        teksNoHp = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        comboKelas = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        comboSemester = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        comboProdi = new javax.swing.JComboBox<>();
        scrollPane = new javax.swing.JScrollPane();
        tabelMahasiswa = new javax.swing.JTable();
        buttonPanel = new javax.swing.JPanel();
        buttonAdd = new javax.swing.JButton();
        buttonUpdate = new javax.swing.JButton();
        buttonDelete = new javax.swing.JButton();
        buttonClear = new javax.swing.JButton();
        buttonRefresh = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Manajemen Mahasiswa");
        setSize(new java.awt.Dimension(900, 650));

        mainContentPanel.setLayout(new java.awt.BorderLayout());

        inputPanel.setBorder(javax.swing.BorderFactory.createTitledBorder("Detail Mahasiswa"));
        inputPanel.setLayout(new java.awt.GridLayout(9, 2, 5, 5));

        jLabel1.setText("ID:");
        inputPanel.add(jLabel1);

        teksID.setEditable(false);
        inputPanel.add(teksID);

        jLabel2.setText("NIM:");
        inputPanel.add(jLabel2);
        inputPanel.add(teksNIM);

        jLabel3.setText("Nama:");
        inputPanel.add(jLabel3);
        inputPanel.add(teksNama);

        jLabel4.setText("Email:");
        inputPanel.add(jLabel4);
        inputPanel.add(teksEmail);

        jLabel5.setText("No Hp:");
        inputPanel.add(jLabel5);
        inputPanel.add(teksNoHp);

        jLabel6.setText("Kelas:");
        inputPanel.add(jLabel6);

        comboKelas.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        inputPanel.add(comboKelas);

        jLabel7.setText("Semester:");
        inputPanel.add(jLabel7);

        comboSemester.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        inputPanel.add(comboSemester);

        jLabel8.setText("Prodi:");
        inputPanel.add(jLabel8);

        comboProdi.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        inputPanel.add(comboProdi);

        mainContentPanel.add(inputPanel, java.awt.BorderLayout.PAGE_START);

        tabelMahasiswa.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        scrollPane.setViewportView(tabelMahasiswa);

        mainContentPanel.add(scrollPane, java.awt.BorderLayout.CENTER);

        buttonPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 10, 10));

        buttonAdd.setText("Tambah");
        buttonPanel.add(buttonAdd);

        buttonUpdate.setText("Ubah");
        buttonPanel.add(buttonUpdate);

        buttonDelete.setText("Hapus");
        buttonPanel.add(buttonDelete);

        buttonClear.setText("Bersihkan Form");
        buttonPanel.add(buttonClear);

        buttonRefresh.setText("Segarkan Data");
        buttonPanel.add(buttonRefresh);

        mainContentPanel.add(buttonPanel, java.awt.BorderLayout.PAGE_END);

        getContentPane().add(mainContentPanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents
    private void populateComboBoxes() {
        comboKelas.removeAllItems();
        comboProdi.removeAllItems();
        comboSemester.removeAllItems();
        kelasMap.clear();
        prodiMap.clear();
        semesterMap.clear();

        List<kelas> kelasList = kelasDAO.getAllKelas();
        for (kelas kelas : kelasList) {
            comboKelas.addItem(kelas.getKelas());
            kelasMap.put(kelas.getKelas(), kelas.getId());
        }

        List<Prodi> prodiList = prodiDAO.getAllProdi();
        for (Prodi prodi : prodiList) {
            comboProdi.addItem(prodi.getNamaProdi());
            prodiMap.put(prodi.getNamaProdi(), prodi.getId());
        }

        List<Semester> semesterList = semesterDAO.getAllSemester();
        for (Semester semester : semesterList) {
            comboSemester.addItem(semester.getSemester());
            semesterMap.put(semester.getSemester(), semester.getId());
        }
    }

    private void loadMahasiswaData() {
        tableModel.setRowCount(0);
        List<Mahasiswa> mahasiswaList = mahasiswaDAO.getAllMahasiswa();
        for (Mahasiswa mhs : mahasiswaList) {
            String kelasNama = (mhs.getKelas() != null) ? mhs.getKelas().getKelas() : "N/A";
            String prodiNama = (mhs.getProdi() != null) ? mhs.getProdi().getNamaProdi() : "N/A";
            String semesterNama = (mhs.getSemester() != null) ? mhs.getSemester().getSemester() : "N/A";

            Object[] rowData = {
                mhs.getId(),
                mhs.getNim(),
                mhs.getNama(),
                mhs.getEmail(),
                mhs.getNoHp(),
                kelasNama,
                prodiNama,
                semesterNama
            };
            tableModel.addRow(rowData);
        }
    }

    private void clearForm() {
        teksID.setText("");
        teksNIM.setText("");
        teksNama.setText("");
        teksEmail.setText("");
        teksNoHp.setText("");
        comboKelas.setSelectedIndex(-1);
        comboProdi.setSelectedIndex(-1);
        comboSemester.setSelectedIndex(-1);
        tabelMahasiswa.clearSelection();
    }

    private void displaySelectedMahasiswa() {
        int selectedRow = tabelMahasiswa.getSelectedRow();
        if (selectedRow >= 0) {
            teksID.setText(tableModel.getValueAt(selectedRow, 0).toString());
            teksNIM.setText(tableModel.getValueAt(selectedRow, 1).toString());
            teksNama.setText(tableModel.getValueAt(selectedRow, 2).toString());
            teksEmail.setText(tableModel.getValueAt(selectedRow, 3).toString());
            teksNoHp.setText(tableModel.getValueAt(selectedRow, 4) != null ? tableModel.getValueAt(selectedRow, 4).toString() : "");

            String kelasNama = tableModel.getValueAt(selectedRow, 5).toString();
            String prodiNama = tableModel.getValueAt(selectedRow, 6).toString();
            String semesterNama = tableModel.getValueAt(selectedRow, 7).toString();

            if (kelasMap.containsKey(kelasNama)) {
                comboKelas.setSelectedItem(kelasNama);
            } else {
                comboKelas.setSelectedIndex(-1);
            }

            if (prodiMap.containsKey(prodiNama)) {
                comboProdi.setSelectedItem(prodiNama);
            } else {
                comboProdi.setSelectedIndex(-1);
            }

            if (semesterMap.containsKey(semesterNama)) {
                comboSemester.setSelectedItem(semesterNama);
            } else {
                comboSemester.setSelectedIndex(-1);
            }
        }
    }

    private class AddButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String nim = teksNIM.getText();
                String nama = teksNama.getText();
                String email = teksEmail.getText().isEmpty() ? null : teksEmail.getText();
                String noHp = teksNoHp.getText().isEmpty() ? null : teksNoHp.getText();

                String selectedKelasName = (String) comboKelas.getSelectedItem();
                String selectedProdiName = (String) comboProdi.getSelectedItem();
                String selectedSemesterName = (String) comboSemester.getSelectedItem();

                if (nim.isEmpty() || nama.isEmpty() || selectedKelasName == null || selectedProdiName == null || selectedSemesterName == null) {
                    JOptionPane.showMessageDialog(MahasiswaGUIFrame.this, "NIM, Nama, Kelas, Prodi, dan Semester wajib diisi.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int idKelas = kelasMap.get(selectedKelasName);
                int idProdi = prodiMap.get(selectedProdiName);
                int idSemester = semesterMap.get(selectedSemesterName);

                Mahasiswa mahasiswa = new Mahasiswa(idKelas, idProdi, idSemester, nim, noHp, email, nama);
                mahasiswaDAO.addMahasiswa(mahasiswa);
                loadMahasiswaData();
                clearForm();
                JOptionPane.showMessageDialog(MahasiswaGUIFrame.this, "Mahasiswa berhasil ditambahkan!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(MahasiswaGUIFrame.this, "Error saat menambah mahasiswa: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private class UpdateButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                if (teksID.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(MahasiswaGUIFrame.this, "Pilih mahasiswa yang akan diubah dari tabel.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int id = Integer.parseInt(teksID.getText());
                String nim = teksNIM.getText();
                String nama = teksNama.getText();
                String email = teksEmail.getText().isEmpty() ? null : teksEmail.getText();
                String noHp = teksNoHp.getText().isEmpty() ? null : teksNoHp.getText();

                String selectedKelasName = (String) comboKelas.getSelectedItem();
                String selectedProdiName = (String) comboProdi.getSelectedItem();
                String selectedSemesterName = (String) comboSemester.getSelectedItem();

                if (nim.isEmpty() || nama.isEmpty() || selectedKelasName == null || selectedProdiName == null || selectedSemesterName == null) {
                    JOptionPane.showMessageDialog(MahasiswaGUIFrame.this, "NIM, Nama, Kelas, Prodi, dan Semester wajib diisi.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int idKelas = kelasMap.get(selectedKelasName);
                int idProdi = prodiMap.get(selectedProdiName);
                int idSemester = semesterMap.get(selectedSemesterName);

                Mahasiswa mahasiswa = new Mahasiswa(id, idKelas, idProdi, idSemester, nim, noHp, email, nama);
                mahasiswaDAO.updateMahasiswa(mahasiswa);
                loadMahasiswaData();
                clearForm();
                JOptionPane.showMessageDialog(MahasiswaGUIFrame.this, "Mahasiswa berhasil diperbarui!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(MahasiswaGUIFrame.this, "ID Mahasiswa tidak valid.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(MahasiswaGUIFrame.this, "Error saat memperbarui mahasiswa: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private class DeleteButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                if (teksID.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(MahasiswaGUIFrame.this, "Pilih mahasiswa yang akan dihapus dari tabel.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(MahasiswaGUIFrame.this, "Yakin ingin menghapus mahasiswa ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    int id = Integer.parseInt(teksID.getText());
                    mahasiswaDAO.deleteMahasiswa(id);
                    loadMahasiswaData();
                    clearForm();
                    JOptionPane.showMessageDialog(MahasiswaGUIFrame.this, "Mahasiswa berhasil dihapus!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(MahasiswaGUIFrame.this, "ID Mahasiswa tidak valid.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(MahasiswaGUIFrame.this, "Error saat menghapus mahasiswa: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton buttonAdd;
    private javax.swing.JButton buttonClear;
    private javax.swing.JButton buttonDelete;
    private javax.swing.JPanel buttonPanel;
    private javax.swing.JButton buttonRefresh;
    private javax.swing.JButton buttonUpdate;
    private javax.swing.JComboBox<String> comboKelas;
    private javax.swing.JComboBox<String> comboProdi;
    private javax.swing.JComboBox<String> comboSemester;
    private javax.swing.JPanel inputPanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel mainContentPanel;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JTable tabelMahasiswa;
    private javax.swing.JTextField teksEmail;
    private javax.swing.JTextField teksID;
    private javax.swing.JTextField teksNIM;
    private javax.swing.JTextField teksNama;
    private javax.swing.JTextField teksNoHp;
    // End of variables declaration//GEN-END:variables
}
