
package Kampus.View;
import Kampus.DAO.MahasiswaAmbilMatkulDAO;
import Kampus.DAO.MahasiswaDAO;
import Kampus.DAO.MataKuliahDAO;
import Kampus.DAO.SemesterDAO;
import Kampus.model.MahasiswaAmbilMatkul;
import Kampus.model.Mahasiswa;
import Kampus.model.MataKuliah;
import Kampus.model.Semester;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MahasiswaAmbilMatkulGUIFrame extends javax.swing.JFrame {
    private MahasiswaAmbilMatkulDAO mamDAO;
    private MahasiswaDAO mahasiswaDAO;
    private MataKuliahDAO mataKuliahDAO;
    private SemesterDAO semesterDAO;

    private DefaultTableModel tableModel;

    private Map<String, Integer> mahasiswaMap;
    private Map<String, Integer> mataKuliahMap;
    private Map<String, Integer> semesterMap;

    public MahasiswaAmbilMatkulGUIFrame() {
        initComponents();

        mamDAO = new MahasiswaAmbilMatkulDAO();
        mahasiswaDAO = new MahasiswaDAO();
        mataKuliahDAO = new MataKuliahDAO();
        semesterDAO = new SemesterDAO();

        mahasiswaMap = new HashMap<>();
        mataKuliahMap = new HashMap<>();
        semesterMap = new HashMap<>();

        String[] columnNames = {"ID", "Mahasiswa", "Mata Kuliah", "Semester"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelMam.setModel(tableModel);

        buttonAdd.addActionListener(new AddButtonListener());
        buttonDelete.addActionListener(new DeleteButtonListener());
        buttonClear.addActionListener(e -> clearForm());
        buttonRefesh.addActionListener(e -> {
            populateComboBoxes();
            loadMamData();
        });

        tabelMam.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabelMam.getSelectedRow() != -1) {
                displaySelectedMam();
            }
        });

        populateComboBoxes();
        loadMamData();
    }    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainContentPanel = new javax.swing.JPanel();
        inputPanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        teksID = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        comboMahasiswa = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        comboMk = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        comboSemester = new javax.swing.JComboBox<>();
        scrollPane = new javax.swing.JScrollPane();
        tabelMam = new javax.swing.JTable();
        buttonPanel = new javax.swing.JPanel();
        buttonAdd = new javax.swing.JButton();
        buttonDelete = new javax.swing.JButton();
        buttonClear = new javax.swing.JButton();
        buttonRefesh = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Mahasiswa Ambil Mata Kuliah");
        setSize(new java.awt.Dimension(850, 550));

        mainContentPanel.setLayout(new java.awt.BorderLayout());

        inputPanel.setBorder(javax.swing.BorderFactory.createTitledBorder("Mahasiswa Ambil Mata Kuliah"));
        inputPanel.setLayout(new java.awt.GridLayout(5, 2, 5, 5));

        jLabel1.setText("ID:");
        inputPanel.add(jLabel1);

        teksID.setEditable(false);
        inputPanel.add(teksID);

        jLabel2.setText("Mahasiswa:");
        inputPanel.add(jLabel2);

        comboMahasiswa.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        inputPanel.add(comboMahasiswa);

        jLabel3.setText("Mata Kuliah:");
        inputPanel.add(jLabel3);

        comboMk.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        inputPanel.add(comboMk);

        jLabel4.setText("Semester:");
        inputPanel.add(jLabel4);

        comboSemester.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        inputPanel.add(comboSemester);

        mainContentPanel.add(inputPanel, java.awt.BorderLayout.PAGE_START);

        tabelMam.setModel(new javax.swing.table.DefaultTableModel(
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
        scrollPane.setViewportView(tabelMam);

        mainContentPanel.add(scrollPane, java.awt.BorderLayout.CENTER);

        buttonPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 10, 10));

        buttonAdd.setText("Tambah");
        buttonPanel.add(buttonAdd);

        buttonDelete.setText("Hapus");
        buttonPanel.add(buttonDelete);

        buttonClear.setText("Bersihkan Data");
        buttonPanel.add(buttonClear);

        buttonRefesh.setText("Segarkan Data");
        buttonPanel.add(buttonRefesh);

        mainContentPanel.add(buttonPanel, java.awt.BorderLayout.PAGE_END);

        getContentPane().add(mainContentPanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents
    // metode pembantu
    private void populateComboBoxes() {
        comboMahasiswa.removeAllItems();
        comboMk.removeAllItems();
        comboSemester.removeAllItems();
        mahasiswaMap.clear();
        mataKuliahMap.clear();
        semesterMap.clear();

        List<Mahasiswa> mhsList = mahasiswaDAO.getAllMahasiswa();
        for (Mahasiswa mhs : mhsList) {
            comboMahasiswa.addItem(mhs.getNama() + " (" + mhs.getNim() + ")");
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

    private void loadMamData() {
        tableModel.setRowCount(0);
        List<MahasiswaAmbilMatkul> mamList = mamDAO.getAllMahasiswaAmbilMatkul();
        for (MahasiswaAmbilMatkul mam : mamList) {
            String mhsNama = (mam.getMahasiswa() != null) ? mam.getMahasiswa().getNama() + " (" + mam.getMahasiswa().getNim() + ")" : "N/A";
            String mkNama = (mam.getMataKuliah() != null) ? mam.getMataKuliah().getMatkul() : "N/A";
            String semesterNama = (mam.getSemester() != null) ? mam.getSemester().getSemester() : "N/A";

            Object[] rowData = {
                mam.getId(),
                mhsNama,
                mkNama,
                semesterNama
            };
            tableModel.addRow(rowData);
        }
    }

    private void clearForm() {
        teksID.setText("");
        comboMahasiswa.setSelectedIndex(-1);
        comboMk.setSelectedIndex(-1);
        comboSemester.setSelectedIndex(-1);
        tabelMam.clearSelection();
    }

    private void displaySelectedMam() {
        int selectedRow = tabelMam.getSelectedRow();
        if (selectedRow >= 0) {
            teksID.setText(tableModel.getValueAt(selectedRow, 0).toString());

            String mhsNama = tableModel.getValueAt(selectedRow, 1).toString();
            String mkNama = tableModel.getValueAt(selectedRow, 2).toString();
            String semesterNama = tableModel.getValueAt(selectedRow, 3).toString();

            if (mahasiswaMap.containsKey(mhsNama)) comboMahasiswa.setSelectedItem(mhsNama); else comboMahasiswa.setSelectedIndex(-1);
            if (mataKuliahMap.containsKey(mkNama)) comboMk.setSelectedItem(mkNama); else comboMk.setSelectedIndex(-1);
            if (semesterMap.containsKey(semesterNama)) comboSemester.setSelectedItem(semesterNama); else comboSemester.setSelectedIndex(-1);
        }
    }

    private class AddButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String selectedMhsName = (String) comboMahasiswa.getSelectedItem();
                String selectedMkName = (String) comboMk.getSelectedItem();
                String selectedSemesterName = (String) comboSemester.getSelectedItem();

                if (selectedMhsName == null || selectedMkName == null || selectedSemesterName == null) {
                    JOptionPane.showMessageDialog(MahasiswaAmbilMatkulGUIFrame.this, "Mahasiswa, Mata Kuliah, dan Semester wajib diisi.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int idMahasiswa = mahasiswaMap.get(selectedMhsName);
                int idMk = mataKuliahMap.get(selectedMkName);
                int idSemester = semesterMap.get(selectedSemesterName);

                MahasiswaAmbilMatkul mam = new MahasiswaAmbilMatkul(idMahasiswa, idMk, idSemester);
                mamDAO.addMahasiswaAmbilMatkul(mam);
                loadMamData();
                clearForm();
                JOptionPane.showMessageDialog(MahasiswaAmbilMatkulGUIFrame.this, "Relasi berhasil ditambahkan!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(MahasiswaAmbilMatkulGUIFrame.this, "Error saat menambah relasi: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private class DeleteButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                if (teksID.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(MahasiswaAmbilMatkulGUIFrame.this, "Pilih relasi yang akan dihapus dari tabel.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(MahasiswaAmbilMatkulGUIFrame.this, "Yakin ingin menghapus relasi ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    int id = Integer.parseInt(teksID.getText());
                    mamDAO.deleteMahasiswaAmbilMatkul(id);
                    loadMamData();
                    clearForm();
                    JOptionPane.showMessageDialog(MahasiswaAmbilMatkulGUIFrame.this, "Relasi berhasil dihapus!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(MahasiswaAmbilMatkulGUIFrame.this, "ID relasi tidak valid.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(MahasiswaAmbilMatkulGUIFrame.this, "Error saat menghapus relasi: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton buttonAdd;
    private javax.swing.JButton buttonClear;
    private javax.swing.JButton buttonDelete;
    private javax.swing.JPanel buttonPanel;
    private javax.swing.JButton buttonRefesh;
    private javax.swing.JComboBox<String> comboMahasiswa;
    private javax.swing.JComboBox<String> comboMk;
    private javax.swing.JComboBox<String> comboSemester;
    private javax.swing.JPanel inputPanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel mainContentPanel;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JTable tabelMam;
    private javax.swing.JTextField teksID;
    // End of variables declaration//GEN-END:variables
}
