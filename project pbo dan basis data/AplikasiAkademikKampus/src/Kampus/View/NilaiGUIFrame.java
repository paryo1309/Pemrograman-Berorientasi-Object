
package Kampus.View;
import Kampus.DAO.NilaiDAO;
import Kampus.DAO.MahasiswaDAO;
import Kampus.DAO.MataKuliahDAO;
import Kampus.DAO.SemesterDAO;
import Kampus.model.Nilai;
import Kampus.model.Mahasiswa;
import Kampus.model.MataKuliah;
import Kampus.model.Semester;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NilaiGUIFrame extends javax.swing.JFrame {
    private NilaiDAO nilaiDAO;
    private MahasiswaDAO mahasiswaDAO;
    private MataKuliahDAO mataKuliahDAO;
    private SemesterDAO semesterDAO;

    private DefaultTableModel tableModel;

    private Map<String, Integer> mahasiswaMap;
    private Map<String, Integer> mataKuliahMap;
    private Map<String, Integer> semesterMap;


    public NilaiGUIFrame() {
     initComponents(); // untuk memanggil kode yang dihasilkan desainer untuk membuat UI

        // INISIALISASI DAO DAN MAPS 
        nilaiDAO = new NilaiDAO();
        mahasiswaDAO = new MahasiswaDAO();
        mataKuliahDAO = new MataKuliahDAO();
        semesterDAO = new SemesterDAO();

        mahasiswaMap = new HashMap<>();
        mataKuliahMap = new HashMap<>();
        semesterMap = new HashMap<>();
        
        // INISIALISASI DefaultTableModel dan ATUR KE JTable desainer 
        String[] columnNames = {"ID", "Nilai Angka", "Nilai Abjad", "Mahasiswa", "Mata Kuliah", "Semester"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelNilai.setModel(tableModel); // Menggunakan variabel 'tabelNilai' dari desainer

        // ATUR ACTION LISTENERS UNTUK TOMBOL
        buttonAdd.addActionListener(new AddButtonListener());
        buttonUpdate.addActionListener(new UpdateButtonListener());
        buttonDelete.addActionListener(new DeleteButtonListener());
        buttonClear.addActionListener(e -> clearForm());
        buttonRefresh.addActionListener(e -> {
            populateComboBoxes();
            loadNilaiData();
        });

        // ATUR LISTENER UNTUK SELEKSI TABEL
        tabelNilai.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabelNilai.getSelectedRow() != -1) {
                displaySelectedNilai();
            }
        });

        // MUAT DATA AWAL SAAT FRAME DIBUKA 
        populateComboBoxes();
        loadNilaiData();
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainContentPanel = new javax.swing.JPanel();
        inputPanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        teksID = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        teksNilaiAngka = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        ComboNilaiAbjad = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        comboMhs = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        comboMk = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        comboSemester = new javax.swing.JComboBox<>();
        scrollPane = new javax.swing.JScrollPane();
        tabelNilai = new javax.swing.JTable();
        buttonPanel = new javax.swing.JPanel();
        buttonAdd = new javax.swing.JButton();
        buttonUpdate = new javax.swing.JButton();
        buttonDelete = new javax.swing.JButton();
        buttonClear = new javax.swing.JButton();
        buttonRefresh = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Manajemen Nilai");
        setSize(new java.awt.Dimension(850, 600));

        mainContentPanel.setLayout(new java.awt.BorderLayout());

        inputPanel.setBorder(javax.swing.BorderFactory.createTitledBorder("Detail Nilai"));
        inputPanel.setLayout(new java.awt.GridLayout(7, 2, 5, 5));

        jLabel1.setText("ID:");
        inputPanel.add(jLabel1);

        teksID.setEditable(false);
        inputPanel.add(teksID);

        jLabel2.setText("Nilai Angka:");
        inputPanel.add(jLabel2);
        inputPanel.add(teksNilaiAngka);

        jLabel3.setText("Nilai Abjad:");
        inputPanel.add(jLabel3);

        ComboNilaiAbjad.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "A", "A-", "B+", "B-", "B", "C+", "C-", "C", "D", "E" }));
        inputPanel.add(ComboNilaiAbjad);

        jLabel4.setText("Mahasiswa:");
        inputPanel.add(jLabel4);

        comboMhs.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        inputPanel.add(comboMhs);

        jLabel5.setText("Mata Kuliah:");
        inputPanel.add(jLabel5);

        comboMk.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        inputPanel.add(comboMk);

        jLabel6.setText("Semester:");
        inputPanel.add(jLabel6);

        comboSemester.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        inputPanel.add(comboSemester);

        mainContentPanel.add(inputPanel, java.awt.BorderLayout.PAGE_START);

        tabelNilai.setModel(new javax.swing.table.DefaultTableModel(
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
        scrollPane.setViewportView(tabelNilai);

        mainContentPanel.add(scrollPane, java.awt.BorderLayout.CENTER);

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
        comboMhs.removeAllItems();
        comboMk.removeAllItems();
        comboSemester.removeAllItems();
        mahasiswaMap.clear();
        mataKuliahMap.clear();
        semesterMap.clear();

        // Opsional: Tambahkan placeholder item
        comboMhs.addItem("-- Pilih Mahasiswa --");
        comboMk.addItem("-- Pilih Mata Kuliah --");
        comboSemester.addItem("-- Pilih Semester --");

        List<Mahasiswa> mhsList = mahasiswaDAO.getAllMahasiswa();
        for (Mahasiswa mhs : mhsList) {
            comboMhs.addItem(mhs.getNama() + " (" + mhs.getNim() + ")");
            mahasiswaMap.put(mhs.getNama() + " (" + mhs.getNim() + ")", mhs.getId());
        }

        List<MataKuliah> mkList = mataKuliahDAO.getAllMataKuliah();
        for (MataKuliah mk : mkList) {
            comboMk.addItem(mk.getMatkul());
            mataKuliahMap.put(mk.getMatkul(), mk.getId());
        }

        List<Semester> semesterList = semesterDAO.getAllSemester();
        for (Semester s : semesterList) {
            comboSemester.addItem(s.getSemester());
            semesterMap.put(s.getSemester(), s.getId());
        }
    }

    private void loadNilaiData() {
        tableModel.setRowCount(0);
        List<Nilai> nilaiList = nilaiDAO.getAllNilai();
        for (Nilai nilai : nilaiList) {
            String mhsNama = (nilai.getMahasiswa() != null) ? nilai.getMahasiswa().getNama() + " (" + nilai.getMahasiswa().getNim() + ")" : "N/A";
            String mkNama = (nilai.getMataKuliah() != null) ? nilai.getMataKuliah().getMatkul() : "N/A";
            String semesterNama = (nilai.getSemester() != null) ? nilai.getSemester().getSemester() : "N/A";

            Object[] rowData = {
                nilai.getId(),
                nilai.getNilaiAngka(),
                nilai.getNilaiAbjad(),
                mhsNama,
                mkNama,
                semesterNama
            };
            tableModel.addRow(rowData);
        }
    }

    private void clearForm() {
        teksID.setText("");
        teksNilaiAngka.setText("");
        ComboNilaiAbjad.setSelectedIndex(0); // Menggunakan ComboNilaiAbjad
        comboMhs.setSelectedIndex(-1);
        comboMk.setSelectedIndex(-1);
        comboSemester.setSelectedIndex(-1);
        tabelNilai.clearSelection();
    }

    private void displaySelectedNilai() {
        int selectedRow = tabelNilai.getSelectedRow();
        if (selectedRow >= 0) {
            teksID.setText(tableModel.getValueAt(selectedRow, 0).toString());
            teksNilaiAngka.setText(tableModel.getValueAt(selectedRow, 1).toString());
            // Gunakan ComboNilaiAbjad
            ComboNilaiAbjad.setSelectedItem(tableModel.getValueAt(selectedRow, 2) != null ? tableModel.getValueAt(selectedRow, 2).toString() : "");

            String mhsNama = tableModel.getValueAt(selectedRow, 3).toString();
            String mkNama = tableModel.getValueAt(selectedRow, 4).toString();
            String semesterNama = tableModel.getValueAt(selectedRow, 5).toString();

            if (mahasiswaMap.containsKey(mhsNama)) {
                comboMhs.setSelectedItem(mhsNama);
            } else {
                comboMhs.setSelectedIndex(-1);
            }

            if (mataKuliahMap.containsKey(mkNama)) {
                comboMk.setSelectedItem(mkNama);
            } else {
                comboMk.setSelectedIndex(-1);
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
                BigDecimal nilaiAngka = teksNilaiAngka.getText().isEmpty() ? null : new BigDecimal(teksNilaiAngka.getText());
                String nilaiAbjad = (String) ComboNilaiAbjad.getSelectedItem(); // Menggunakan ComboNilaiAbjad

                String selectedMhsName = (String) comboMhs.getSelectedItem();
                String selectedMkName = (String) comboMk.getSelectedItem();
                String selectedSemesterName = (String) comboSemester.getSelectedItem();

                if (selectedMhsName == null || selectedMkName == null || selectedSemesterName == null) {
                    JOptionPane.showMessageDialog(NilaiGUIFrame.this, "Mahasiswa, Mata Kuliah, dan Semester wajib diisi.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                if (nilaiAbjad == null || nilaiAbjad.startsWith("-- Pilih")) { // Validasi placeholder jika ada
                    nilaiAbjad = null;
                }
                if (selectedMhsName.startsWith("-- Pilih")) { // Validasi placeholder jika ada
                    JOptionPane.showMessageDialog(NilaiGUIFrame.this, "Pilih Mahasiswa yang valid.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (selectedMkName.startsWith("-- Pilih")) { // Validasi placeholder jika ada
                    JOptionPane.showMessageDialog(NilaiGUIFrame.this, "Pilih Mata Kuliah yang valid.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (selectedSemesterName.startsWith("-- Pilih")) { // Validasi placeholder jika ada
                    JOptionPane.showMessageDialog(NilaiGUIFrame.this, "Pilih Semester yang valid.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }


                int idMahasiswa = mahasiswaMap.get(selectedMhsName);
                int idMk = mataKuliahMap.get(selectedMkName);
                int idSemester = semesterMap.get(selectedSemesterName);

                Nilai nilai = new Nilai(idMk, idMahasiswa, idSemester, nilaiAbjad, nilaiAngka);
                nilaiDAO.addNilai(nilai);
                loadNilaiData();
                clearForm();
                JOptionPane.showMessageDialog(NilaiGUIFrame.this, "Nilai berhasil ditambahkan!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(NilaiGUIFrame.this, "Format nilai angka tidak valid (contoh: 85.5).", "Input Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(NilaiGUIFrame.this, "Error saat menambah nilai: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private class UpdateButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                if (teksID.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(NilaiGUIFrame.this, "Pilih nilai yang akan diubah dari tabel.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int id = Integer.parseInt(teksID.getText());
                BigDecimal nilaiAngka = teksNilaiAngka.getText().isEmpty() ? null : new BigDecimal(teksNilaiAngka.getText());
                String nilaiAbjad = (String) ComboNilaiAbjad.getSelectedItem(); // Menggunakan ComboNilaiAbjad

                String selectedMhsName = (String) comboMhs.getSelectedItem();
                String selectedMkName = (String) comboMk.getSelectedItem();
                String selectedSemesterName = (String) comboSemester.getSelectedItem();

                if (selectedMhsName == null || selectedMkName == null || selectedSemesterName == null) {
                    JOptionPane.showMessageDialog(NilaiGUIFrame.this, "Mahasiswa, Mata Kuliah, dan Semester wajib diisi.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (nilaiAbjad == null || nilaiAbjad.startsWith("-- Pilih")) { // Validasi placeholder jika ada
                    nilaiAbjad = null;
                }
                if (selectedMhsName.startsWith("-- Pilih")) { // Validasi placeholder jika ada
                    JOptionPane.showMessageDialog(NilaiGUIFrame.this, "Pilih Mahasiswa yang valid.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (selectedMkName.startsWith("-- Pilih")) { // Validasi placeholder jika ada
                    JOptionPane.showMessageDialog(NilaiGUIFrame.this, "Pilih Mata Kuliah yang valid.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                if (selectedSemesterName.startsWith("-- Pilih")) { // Validasi placeholder jika ada
                    JOptionPane.showMessageDialog(NilaiGUIFrame.this, "Pilih Semester yang valid.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int idMahasiswa = mahasiswaMap.get(selectedMhsName);
                int idMk = mataKuliahMap.get(selectedMkName);
                int idSemester = semesterMap.get(selectedSemesterName);

                Nilai nilai = new Nilai(id, idMk, idMahasiswa, idSemester, nilaiAbjad, nilaiAngka);
                nilaiDAO.updateNilai(nilai);
                loadNilaiData();
                clearForm();
                JOptionPane.showMessageDialog(NilaiGUIFrame.this, "Nilai berhasil diperbarui!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(NilaiGUIFrame.this, "Format nilai angka atau ID tidak valid.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(NilaiGUIFrame.this, "Error saat memperbarui nilai: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private class DeleteButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                if (teksID.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(NilaiGUIFrame.this, "Pilih nilai yang akan dihapus dari tabel.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(NilaiGUIFrame.this, "Yakin ingin menghapus nilai ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    int id = Integer.parseInt(teksID.getText());
                    nilaiDAO.deleteNilai(id);
                    loadNilaiData();
                    clearForm();
                    JOptionPane.showMessageDialog(NilaiGUIFrame.this, "Nilai berhasil dihapus!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(NilaiGUIFrame.this, "ID Nilai tidak valid.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(NilaiGUIFrame.this, "Error saat menghapus nilai: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> ComboNilaiAbjad;
    private javax.swing.JButton buttonAdd;
    private javax.swing.JButton buttonClear;
    private javax.swing.JButton buttonDelete;
    private javax.swing.JPanel buttonPanel;
    private javax.swing.JButton buttonRefresh;
    private javax.swing.JButton buttonUpdate;
    private javax.swing.JComboBox<String> comboMhs;
    private javax.swing.JComboBox<String> comboMk;
    private javax.swing.JComboBox<String> comboSemester;
    private javax.swing.JPanel inputPanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel mainContentPanel;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JTable tabelNilai;
    private javax.swing.JTextField teksID;
    private javax.swing.JTextField teksNilaiAngka;
    // End of variables declaration//GEN-END:variables
}
