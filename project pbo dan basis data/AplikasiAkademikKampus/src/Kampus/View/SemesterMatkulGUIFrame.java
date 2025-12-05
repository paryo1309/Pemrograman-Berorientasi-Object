package Kampus.View;
import Kampus.DAO.SemesterMatkulDAO;
import Kampus.DAO.MataKuliahDAO;
import Kampus.DAO.SemesterDAO;
import Kampus.model.SemesterMatkul;
import Kampus.model.MataKuliah;
import Kampus.model.Semester;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SemesterMatkulGUIFrame extends javax.swing.JFrame {
    private SemesterMatkulDAO smDAO;
    private MataKuliahDAO mataKuliahDAO;
    private SemesterDAO semesterDAO;

    private DefaultTableModel tableModel;

    private Map<String, Integer> mataKuliahMap;
    private Map<String, Integer> semesterMap;


    public SemesterMatkulGUIFrame() {
       initComponents(); // memanggil kode yang dihasilkan desainer untuk membuat UI

        // INISIALISASI DAO DAN MAPS 
        smDAO = new SemesterMatkulDAO();
        mataKuliahDAO = new MataKuliahDAO();
        semesterDAO = new SemesterDAO();
        
        mataKuliahMap = new HashMap<>();
        semesterMap = new HashMap<>();

        // INISIALISASI DefaultTableModel dan ATUR KE JTable desainer 
        String[] columnNames = {"ID", "Mata Kuliah", "Semester"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelSemesterMatkul.setModel(tableModel); // Menggunakan variabel 'tabelSemesterMatkul' dari desainer

        // ATUR ACTION LISTENERS UNTUK TOMBOL
        buttonAdd.addActionListener(new AddButtonListener());
        buttonDelete.addActionListener(new DeleteButtonListener());
        buttonClear.addActionListener(e -> clearForm());
        buttonRefresh.addActionListener(e -> {
            populateComboBoxes();
            loadSmData();
        });

        //  ATUR LISTENER UNTUK SELEKSI TABEL 
        tabelSemesterMatkul.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabelSemesterMatkul.getSelectedRow() != -1) {
                displaySelectedSm();
            }
        });

        // MUAT DATA AWAL SAAT FRAME DIBUKA 
        populateComboBoxes();
        loadSmData();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainContentPanel = new javax.swing.JPanel();
        inputPanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        teksID = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        comboMataKuliah = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        comboSemester = new javax.swing.JComboBox<>();
        scrollPane = new javax.swing.JScrollPane();
        tabelSemesterMatkul = new javax.swing.JTable();
        buttonPanel = new javax.swing.JPanel();
        buttonAdd = new javax.swing.JButton();
        buttonDelete = new javax.swing.JButton();
        buttonClear = new javax.swing.JButton();
        buttonRefresh = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Semester Mata Kuliah");
        setSize(new java.awt.Dimension(750, 500));

        mainContentPanel.setLayout(new java.awt.BorderLayout());

        inputPanel.setBorder(javax.swing.BorderFactory.createTitledBorder("Semester Mata Kuliah"));
        inputPanel.setLayout(new java.awt.GridLayout(4, 2, 5, 5));

        jLabel1.setText("ID:");
        inputPanel.add(jLabel1);

        teksID.setEditable(false);
        inputPanel.add(teksID);

        jLabel2.setText("Mata Kuliah:");
        inputPanel.add(jLabel2);

        comboMataKuliah.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        inputPanel.add(comboMataKuliah);

        jLabel3.setText("Semester:");
        inputPanel.add(jLabel3);

        comboSemester.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        inputPanel.add(comboSemester);

        mainContentPanel.add(inputPanel, java.awt.BorderLayout.PAGE_START);

        tabelSemesterMatkul.setModel(new javax.swing.table.DefaultTableModel(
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
        scrollPane.setViewportView(tabelSemesterMatkul);

        mainContentPanel.add(scrollPane, java.awt.BorderLayout.CENTER);

        buttonPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 10, 10));

        buttonAdd.setText("Tambah");
        buttonPanel.add(buttonAdd);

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
        comboMataKuliah.removeAllItems();
        comboSemester.removeAllItems();
        mataKuliahMap.clear();
        semesterMap.clear();

        List<MataKuliah> mkList = mataKuliahDAO.getAllMataKuliah();
        for (MataKuliah mk : mkList) {
            comboMataKuliah.addItem(mk.getMatkul());
            mataKuliahMap.put(mk.getMatkul(), mk.getId());
        }

        List<Semester> semesterList = semesterDAO.getAllSemester();
        for (Semester s : semesterList) {
            comboSemester.addItem(s.getSemester());
            semesterMap.put(s.getSemester(), s.getId());
        }
    }

    private void loadSmData() {
        tableModel.setRowCount(0);
        List<SemesterMatkul> smList = smDAO.getAllSemesterMatkul();
        for (SemesterMatkul sm : smList) {
            String mkNama = (sm.getMataKuliah() != null) ? sm.getMataKuliah().getMatkul() : "N/A";
            String semesterNama = (sm.getSemester() != null) ? sm.getSemester().getSemester() : "N/A";

            Object[] rowData = {
                sm.getId(),
                mkNama,
                semesterNama
            };
            tableModel.addRow(rowData);
        }
    }

    private void clearForm() {
        teksID.setText("");
        comboMataKuliah.setSelectedIndex(-1);
        comboSemester.setSelectedIndex(-1);
        tabelSemesterMatkul.clearSelection();
    }

    private void displaySelectedSm() {
        int selectedRow = tabelSemesterMatkul.getSelectedRow();
        if (selectedRow >= 0) {
            teksID.setText(tableModel.getValueAt(selectedRow, 0).toString());

            String mkNama = tableModel.getValueAt(selectedRow, 1).toString();
            String semesterNama = tableModel.getValueAt(selectedRow, 2).toString();

            if (mataKuliahMap.containsKey(mkNama)) comboMataKuliah.setSelectedItem(mkNama); else comboMataKuliah.setSelectedIndex(-1);
            if (semesterMap.containsKey(semesterNama)) comboSemester.setSelectedItem(semesterNama); else comboSemester.setSelectedIndex(-1);
        }
    }

    private class AddButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String selectedMkName = (String) comboMataKuliah.getSelectedItem();
                String selectedSemesterName = (String) comboSemester.getSelectedItem();

                if (selectedMkName == null || selectedSemesterName == null) {
                    JOptionPane.showMessageDialog(SemesterMatkulGUIFrame.this, "Mata Kuliah dan Semester wajib diisi.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int idMk = mataKuliahMap.get(selectedMkName);
                int idSemester = semesterMap.get(selectedSemesterName);

                SemesterMatkul sm = new SemesterMatkul(idMk, idSemester);
                smDAO.addSemesterMatkul(sm);
                loadSmData();
                clearForm();
                JOptionPane.showMessageDialog(SemesterMatkulGUIFrame.this, "Relasi berhasil ditambahkan!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(SemesterMatkulGUIFrame.this, "Error saat menambah relasi: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private class DeleteButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                if (teksID.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(SemesterMatkulGUIFrame.this, "Pilih relasi yang akan dihapus dari tabel.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(SemesterMatkulGUIFrame.this, "Yakin ingin menghapus relasi ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    int id = Integer.parseInt(teksID.getText());
                    smDAO.deleteSemesterMatkul(id);
                    loadSmData();
                    clearForm();
                    JOptionPane.showMessageDialog(SemesterMatkulGUIFrame.this, "Relasi berhasil dihapus!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(SemesterMatkulGUIFrame.this, "ID relasi tidak valid.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(SemesterMatkulGUIFrame.this, "Error saat menghapus relasi: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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
    private javax.swing.JComboBox<String> comboMataKuliah;
    private javax.swing.JComboBox<String> comboSemester;
    private javax.swing.JPanel inputPanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel mainContentPanel;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JTable tabelSemesterMatkul;
    private javax.swing.JTextField teksID;
    // End of variables declaration//GEN-END:variables
}
