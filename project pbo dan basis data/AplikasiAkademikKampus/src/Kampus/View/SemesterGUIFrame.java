package Kampus.View;
import Kampus.DAO.SemesterDAO;
import Kampus.model.Semester;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class SemesterGUIFrame extends javax.swing.JFrame {
    private SemesterDAO semesterDAO;
    private DefaultTableModel tableModel;

    public SemesterGUIFrame() {
        initComponents(); // untuk memanggil kode yang dihasilkan desainer untuk membuat UI

        // INISIALISASI DAO 
        semesterDAO = new SemesterDAO();

        // INISIALISASI DefaultTableModel dan ATUR KE JTable desainer 
        String[] columnNames = {"ID", "Nama Semester"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelSemester.setModel(tableModel); // Menggunakan variabel 'tabelSemester' dari desainer

        // ATUR ACTION LISTENERS UNTUK TOMBOL 
        buttonAdd.addActionListener(new AddButtonListener());
        buttonUpdate.addActionListener(new UpdateButtonListener());
        buttonDelete.addActionListener(new DeleteButtonListener());
        buttonClear.addActionListener(e -> clearForm());
        buttonRefresh.addActionListener(e -> loadSemesterData());

        // ATUR LISTENER UNTUK SELEKSI TABEL 
        tabelSemester.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabelSemester.getSelectedRow() != -1) {
                displaySelectedSemester();
            }
        });

        // MUAT DATA AWAL SAAT FRAME DIBUKA 
        loadSemesterData();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainContentPanel = new javax.swing.JPanel();
        inputPanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        teksID = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        teksSemester = new javax.swing.JTextField();
        scrollPane = new javax.swing.JScrollPane();
        tabelSemester = new javax.swing.JTable();
        buttonPanel = new javax.swing.JPanel();
        buttonAdd = new javax.swing.JButton();
        buttonUpdate = new javax.swing.JButton();
        buttonDelete = new javax.swing.JButton();
        buttonClear = new javax.swing.JButton();
        buttonRefresh = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Manajemen Semester");
        setSize(new java.awt.Dimension(600, 400));

        mainContentPanel.setLayout(new java.awt.BorderLayout());

        inputPanel.setBorder(javax.swing.BorderFactory.createTitledBorder("Detail Semester"));
        inputPanel.setLayout(new java.awt.GridLayout(3, 2, 5, 5));

        jLabel1.setText("ID:");
        inputPanel.add(jLabel1);

        teksID.setEditable(false);
        inputPanel.add(teksID);

        jLabel2.setText("Nama Semester:");
        inputPanel.add(jLabel2);
        inputPanel.add(teksSemester);

        mainContentPanel.add(inputPanel, java.awt.BorderLayout.PAGE_START);

        tabelSemester.setModel(new javax.swing.table.DefaultTableModel(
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
        scrollPane.setViewportView(tabelSemester);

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
     private void loadSemesterData() {
        tableModel.setRowCount(0);
        List<Semester> semesterList = semesterDAO.getAllSemester();
        for (Semester semester : semesterList) {
            Object[] rowData = {semester.getId(), semester.getSemester()};
            tableModel.addRow(rowData);
        }
    }

    private void clearForm() {
        teksID.setText("");
        teksSemester.setText("");
        tabelSemester.clearSelection();
    }

    private void displaySelectedSemester() {
        int selectedRow = tabelSemester.getSelectedRow();
        if (selectedRow >= 0) {
            teksID.setText(tableModel.getValueAt(selectedRow, 0).toString());
            teksSemester.setText(tableModel.getValueAt(selectedRow, 1).toString());
        }
    }

    private class AddButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String namaSemester = teksSemester.getText();

                if (namaSemester.isEmpty()) {
                    JOptionPane.showMessageDialog(SemesterGUIFrame.this, "Nama Semester wajib diisi.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Semester semester = new Semester(namaSemester);
                semesterDAO.addSemester(semester);
                loadSemesterData();
                clearForm();
                JOptionPane.showMessageDialog(SemesterGUIFrame.this, "Semester berhasil ditambahkan!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(SemesterGUIFrame.this, "Error saat menambah semester: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private class UpdateButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                if (teksID.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(SemesterGUIFrame.this, "Pilih semester yang akan diubah dari tabel.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int id = Integer.parseInt(teksID.getText());
                String namaSemester = teksSemester.getText();

                if (namaSemester.isEmpty()) {
                    JOptionPane.showMessageDialog(SemesterGUIFrame.this, "Nama Semester wajib diisi.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Semester semester = new Semester(id, namaSemester);
                semesterDAO.updateSemester(semester);
                loadSemesterData();
                clearForm();
                JOptionPane.showMessageDialog(SemesterGUIFrame.this, "Semester berhasil diperbarui!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(SemesterGUIFrame.this, "ID Semester tidak valid.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(SemesterGUIFrame.this, "Error saat memperbarui semester: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private class DeleteButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                if (teksID.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(SemesterGUIFrame.this, "Pilih semester yang akan dihapus dari tabel.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(SemesterGUIFrame.this, "Yakin ingin menghapus semester ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    int id = Integer.parseInt(teksID.getText());
                    semesterDAO.deleteSemester(id);
                    loadSemesterData();
                    clearForm();
                    JOptionPane.showMessageDialog(SemesterGUIFrame.this, "Semester berhasil dihapus!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(SemesterGUIFrame.this, "ID Semester tidak valid.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(SemesterGUIFrame.this, "Error saat menghapus semester: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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
    private javax.swing.JPanel inputPanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel mainContentPanel;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JTable tabelSemester;
    private javax.swing.JTextField teksID;
    private javax.swing.JTextField teksSemester;
    // End of variables declaration//GEN-END:variables
}
