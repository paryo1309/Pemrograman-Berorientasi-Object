package Kampus.View;

import Kampus.DAO.JadwalDAO;
import Kampus.DAO.DosenDAO;
import Kampus.DAO.MataKuliahDAO;
import Kampus.DAO.SemesterDAO;
import Kampus.model.Jadwal;
import Kampus.model.Dosen;
import Kampus.model.MataKuliah;
import Kampus.model.Semester;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeParseException;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class JadwalGUIFrame extends javax.swing.JFrame {
    private JadwalDAO jadwalDAO;
    private DosenDAO dosenDAO;
    private MataKuliahDAO mataKuliahDAO;
    private SemesterDAO semesterDAO;

    private DefaultTableModel tableModel;

    private Map<String, Integer> dosenMap;
    private Map<String, Integer> mataKuliahMap;
    private Map<String, Integer> semesterMap;


    public JadwalGUIFrame() {
        initComponents();

        jadwalDAO = new JadwalDAO();
        dosenDAO = new DosenDAO();
        mataKuliahDAO = new MataKuliahDAO();
        semesterDAO = new SemesterDAO();

        dosenMap = new HashMap<>();
        mataKuliahMap = new HashMap<>();
        semesterMap = new HashMap<>();

        // --- KONFIGURASI JSPINNER UNTUK JAM MULAI ---
        SpinnerDateModel smStart = new SpinnerDateModel(new Date(), null, null, Calendar.MINUTE);
        jSpinnerMulai.setModel(smStart); 
        JSpinner.DateEditor deStart = new JSpinner.DateEditor(jSpinnerMulai, "HH:mm:ss");
        jSpinnerMulai.setEditor(deStart);
        LocalTime defaultStartTime = LocalTime.of(0, 0, 0);
        jSpinnerMulai.setValue(Date.from(defaultStartTime.atDate(LocalDate.now()).atZone(ZoneId.systemDefault()).toInstant()));

        // --- KONFIGURASI JSPINNER UNTUK JAM SELESAI ---
        SpinnerDateModel smEnd = new SpinnerDateModel(new Date(), null, null, Calendar.MINUTE);
        jSpinnerSelesai.setModel(smEnd); 
        JSpinner.DateEditor deEnd = new JSpinner.DateEditor(jSpinnerSelesai, "HH:mm:ss");
        jSpinnerSelesai.setEditor(deEnd);
        LocalTime defaultEndTime = LocalTime.of(0, 0, 0);
        jSpinnerSelesai.setValue(Date.from(defaultEndTime.atDate(LocalDate.now()).atZone(ZoneId.systemDefault()).toInstant()));
        
        // --- INISIALISASI DefaultTableModel dan ATUR KE JTable desainer ('tabelJadwal') ---
        String[] columnNames = {"ID", "Hari", "Jam Mulai", "Jam Selesai", "Dosen", "Mata Kuliah", "Semester"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelJadwal.setModel(tableModel);

        // --- ATUR ACTION LISTENERS UNTUK TOMBOL ---
        buttonAdd.addActionListener(new AddButtonListener());
        buttonUpdate.addActionListener(new UpdateButtonListener());
        buttonDelete.addActionListener(new DeleteButtonListener());
        buttonClear.addActionListener(e -> clearForm());
        buttonRefresh.addActionListener(e -> {
            populateComboBoxes();
            loadJadwalData();
        });

        // --- ATUR LISTENER UNTUK SELEKSI TABEL ---
        tabelJadwal.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabelJadwal.getSelectedRow() != -1) {
                displaySelectedJadwal();
            }
        });

        // --- MUAT DATA AWAL SAAT FRAME DIBUKA ---
        populateComboBoxes();
        loadJadwalData();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainContentPanel = new javax.swing.JPanel();
        buttonPanel = new javax.swing.JPanel();
        buttonAdd = new javax.swing.JButton();
        buttonUpdate = new javax.swing.JButton();
        buttonDelete = new javax.swing.JButton();
        buttonClear = new javax.swing.JButton();
        buttonRefresh = new javax.swing.JButton();
        inputPanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        teksID = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        teksHari = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jSpinnerMulai = new com.toedter.calendar.JSpinnerDateEditor();
        jLabel4 = new javax.swing.JLabel();
        jSpinnerSelesai = new com.toedter.calendar.JSpinnerDateEditor();
        jLabel5 = new javax.swing.JLabel();
        comboDosen = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        comboMk = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        teksSemester = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabelJadwal = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Manajemen Data");
        setSize(new java.awt.Dimension(900, 650));

        mainContentPanel.setLayout(new java.awt.BorderLayout());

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

        inputPanel.setBorder(javax.swing.BorderFactory.createTitledBorder("Detail Jadwal"));
        inputPanel.setLayout(new java.awt.GridLayout(8, 2, 5, 5));

        jLabel1.setText("ID:");
        inputPanel.add(jLabel1);

        teksID.setEditable(false);
        inputPanel.add(teksID);

        jLabel2.setText("Hari:");
        inputPanel.add(jLabel2);
        inputPanel.add(teksHari);

        jLabel3.setText("Jam Mulai :");
        inputPanel.add(jLabel3);
        inputPanel.add(jSpinnerMulai);

        jLabel4.setText("Jam Selesai :");
        inputPanel.add(jLabel4);
        inputPanel.add(jSpinnerSelesai);

        jLabel5.setText("Dosen:");
        inputPanel.add(jLabel5);

        inputPanel.add(comboDosen);

        jLabel6.setText("Mata Kuliah:");
        inputPanel.add(jLabel6);

        inputPanel.add(comboMk);

        jLabel7.setText("Semester:");
        inputPanel.add(jLabel7);

        inputPanel.add(teksSemester);

        mainContentPanel.add(inputPanel, java.awt.BorderLayout.PAGE_START);

        tabelJadwal.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tabelJadwal);

        mainContentPanel.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        getContentPane().add(mainContentPanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents
    // metode pembantu
     private void populateComboBoxes() {
        comboDosen.removeAllItems();
        comboMk.removeAllItems();
        teksSemester.removeAllItems();
        dosenMap.clear();
        mataKuliahMap.clear();
        semesterMap.clear();

        comboDosen.addItem("-- Pilih Dosen --");
        comboMk.addItem("-- Pilih Mata Kuliah --");
        teksSemester.addItem("-- Pilih Semester --");

        List<Dosen> dosenList = dosenDAO.getAllDosen();
        for (Dosen dosen : dosenList) {
            comboDosen.addItem(dosen.getNama());
            dosenMap.put(dosen.getNama(), dosen.getId());
        }

        List<MataKuliah> mataKuliahList = mataKuliahDAO.getAllMataKuliah();
        for (MataKuliah mk : mataKuliahList) {
            comboMk.addItem(mk.getMatkul());
            mataKuliahMap.put(mk.getMatkul(), mk.getId());
        }

        List<Semester> semesterList = semesterDAO.getAllSemester();
        for (Semester semester : semesterList) {
            teksSemester.addItem(semester.getSemester());
            semesterMap.put(semester.getSemester(), semester.getId());
        }
    }

    private void loadJadwalData() {
        tableModel.setRowCount(0);
        List<Jadwal> jadwalList = jadwalDAO.getAllJadwal();
        for (Jadwal jadwal : jadwalList) {
            String dosenNama = (jadwal.getDosen() != null) ? jadwal.getDosen().getNama() : "N/A";
            String mkNama = (jadwal.getMataKuliah() != null) ? jadwal.getMataKuliah().getMatkul() : "N/A";
            String semesterNama = (jadwal.getSemester() != null) ? jadwal.getSemester().getSemester() : "N/A";

            Object[] rowData = {
                jadwal.getId(),
                jadwal.getHari(),
                jadwal.getJamMulai(),
                jadwal.getJamSelesai(),
                dosenNama,
                mkNama,
                semesterNama
            };
            tableModel.addRow(rowData);
        }
    }

    private void clearForm() {
        teksID.setText("");
        teksHari.setText("");
        
        LocalTime defaultTime = LocalTime.of(0, 0, 0);
        jSpinnerMulai.setValue(Date.from(defaultTime.atDate(LocalDate.now()).atZone(ZoneId.systemDefault()).toInstant()));
        jSpinnerSelesai.setValue(Date.from(defaultTime.atDate(LocalDate.now()).atZone(ZoneId.systemDefault()).toInstant()));
        
        comboDosen.setSelectedIndex(-1);
        comboMk.setSelectedIndex(-1);
        teksSemester.setSelectedIndex(-1);
        tabelJadwal.clearSelection();
    }

    private void displaySelectedJadwal() {
        int selectedRow = tabelJadwal.getSelectedRow();
        if (selectedRow >= 0) {
            teksID.setText(tableModel.getValueAt(selectedRow, 0).toString());
            teksHari.setText(tableModel.getValueAt(selectedRow, 1).toString());
            
            LocalTime jamMulaiDariTabel = (LocalTime) tableModel.getValueAt(selectedRow, 2);
            if (jamMulaiDariTabel != null) {
                jSpinnerMulai.setValue(Date.from(jamMulaiDariTabel.atDate(LocalDate.now()).atZone(ZoneId.systemDefault()).toInstant()));
            } else {
                LocalTime defaultTime = LocalTime.of(0, 0, 0);
                jSpinnerMulai.setValue(Date.from(defaultTime.atDate(LocalDate.now()).atZone(ZoneId.systemDefault()).toInstant()));
            }

            LocalTime jamSelesaiDariTabel = (LocalTime) tableModel.getValueAt(selectedRow, 3);
            if (jamSelesaiDariTabel != null) {
                jSpinnerSelesai.setValue(Date.from(jamSelesaiDariTabel.atDate(LocalDate.now()).atZone(ZoneId.systemDefault()).toInstant()));
            } else {
                LocalTime defaultTime = LocalTime.of(0, 0, 0);
                jSpinnerSelesai.setValue(Date.from(defaultTime.atDate(LocalDate.now()).atZone(ZoneId.systemDefault()).toInstant()));
            }
            
            String dosenNama = tableModel.getValueAt(selectedRow, 4).toString();
            String mkNama = tableModel.getValueAt(selectedRow, 5).toString();
            String semesterNama = tableModel.getValueAt(selectedRow, 6).toString();

            if (dosenMap.containsKey(dosenNama)) comboDosen.setSelectedItem(dosenNama); else comboDosen.setSelectedIndex(-1);
            if (mataKuliahMap.containsKey(mkNama)) comboMk.setSelectedItem(mkNama); else comboMk.setSelectedIndex(-1);
            if (semesterMap.containsKey(semesterNama)) teksSemester.setSelectedItem(semesterNama); else teksSemester.setSelectedIndex(-1);
        }
    }

    private class AddButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String hari = teksHari.getText();

                Date utilDateMulai = (Date) jSpinnerMulai.getValue();
                LocalTime jamMulai = utilDateMulai.toInstant().atZone(ZoneId.systemDefault()).toLocalTime();

                Date utilDateSelesai = (Date) jSpinnerSelesai.getValue(); // PERBAIKAN PENTING: Menggunakan jSpinnerSelesai
                LocalTime jamSelesai = utilDateSelesai.toInstant().atZone(ZoneId.systemDefault()).toLocalTime();

                String selectedDosenName = (String) comboDosen.getSelectedItem();
                String selectedMkName = (String) comboMk.getSelectedItem();
                String selectedSemesterName = (String) teksSemester.getSelectedItem();

                if (hari.isEmpty() || selectedDosenName == null || selectedMkName == null || selectedSemesterName == null) {
                    JOptionPane.showMessageDialog(JadwalGUIFrame.this, "Hari, Dosen, Mata Kuliah, dan Semester wajib diisi.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int idDosen = dosenMap.get(selectedDosenName);
                int idMk = mataKuliahMap.get(selectedMkName);
                int idSemester = semesterMap.get(selectedSemesterName);

                Jadwal jadwal = new Jadwal(idMk, idSemester, idDosen, hari, jamMulai, jamSelesai);
                jadwalDAO.addJadwal(jadwal);
                loadJadwalData();
                clearForm();
                JOptionPane.showMessageDialog(JadwalGUIFrame.this, "Jadwal berhasil ditambahkan!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(JadwalGUIFrame.this, "Error saat menambah jadwal: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private class UpdateButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                if (teksID.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(JadwalGUIFrame.this, "Pilih jadwal yang akan diubah dari tabel.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int id = Integer.parseInt(teksID.getText());
                String hari = teksHari.getText();

                Date utilDateMulai = (Date) jSpinnerMulai.getValue();
                LocalTime jamMulai = utilDateMulai.toInstant().atZone(ZoneId.systemDefault()).toLocalTime();

                Date utilDateSelesai = (Date) jSpinnerSelesai.getValue();
                LocalTime jamSelesai = utilDateSelesai.toInstant().atZone(ZoneId.systemDefault()).toLocalTime();

                String selectedDosenName = (String) comboDosen.getSelectedItem();
                String selectedMkName = (String) comboMk.getSelectedItem();
                String selectedSemesterName = (String) teksSemester.getSelectedItem();

                if (hari.isEmpty() || selectedDosenName == null || selectedMkName == null || selectedSemesterName == null) {
                    JOptionPane.showMessageDialog(JadwalGUIFrame.this, "Hari, Dosen, Mata Kuliah, dan Semester wajib diisi.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int idDosen = dosenMap.get(selectedDosenName);
                int idMk = mataKuliahMap.get(selectedMkName);
                int idSemester = semesterMap.get(selectedSemesterName);

                Jadwal jadwal = new Jadwal(id, idMk, idSemester, idDosen, hari, jamMulai, jamSelesai);
                jadwalDAO.updateJadwal(jadwal);
                loadJadwalData();
                clearForm();
                JOptionPane.showMessageDialog(JadwalGUIFrame.this, "Jadwal berhasil diperbarui!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(JadwalGUIFrame.this, "ID Jadwal tidak valid.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (DateTimeParseException ex) {
                JOptionPane.showMessageDialog(JadwalGUIFrame.this, "Format jam tidak valid. Gunakan HH:MM:SS", "Input Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(JadwalGUIFrame.this, "Error saat memperbarui jadwal: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private class DeleteButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                if (teksID.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(JadwalGUIFrame.this, "Pilih jadwal yang akan dihapus dari tabel.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(JadwalGUIFrame.this, "Yakin ingin menghapus jadwal ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    int id = Integer.parseInt(teksID.getText());
                    jadwalDAO.deleteJadwal(id);
                    loadJadwalData();
                    clearForm();
                    JOptionPane.showMessageDialog(JadwalGUIFrame.this, "Jadwal berhasil dihapus!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(JadwalGUIFrame.this, "ID Jadwal tidak valid.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(JadwalGUIFrame.this, "Error saat menghapus jadwal: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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
    private javax.swing.JComboBox<String> comboDosen;
    private javax.swing.JComboBox<String> comboMk;
    private javax.swing.JPanel inputPanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private com.toedter.calendar.JSpinnerDateEditor jSpinnerMulai;
    private com.toedter.calendar.JSpinnerDateEditor jSpinnerSelesai;
    private javax.swing.JPanel mainContentPanel;
    private javax.swing.JTable tabelJadwal;
    private javax.swing.JTextField teksHari;
    private javax.swing.JTextField teksID;
    private javax.swing.JComboBox<String> teksSemester;
    // End of variables declaration//GEN-END:variables
}
