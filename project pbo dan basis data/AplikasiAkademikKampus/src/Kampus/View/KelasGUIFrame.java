
package Kampus.View;
import Kampus.DAO.KelasDAO;
import Kampus.model.kelas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class KelasGUIFrame extends javax.swing.JFrame {

    private KelasDAO kelasDAO;
    private DefaultTableModel tableModel;

    public KelasGUIFrame() {
        initComponents();

        kelasDAO = new KelasDAO();

        String[] columnNames = {"ID", "Nama Kelas"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelKelas.setModel(tableModel);

        buttonAdd.addActionListener(new AddButtonListener());
        buttonUpdate.addActionListener(new UpdateButtonListener());
        butonDelete.addActionListener(new DeleteButtonListener());
        buttonClear.addActionListener(e -> clearForm());
        buttonRefresh.addActionListener(e -> loadKelasData());

        tabelKelas.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabelKelas.getSelectedRow() != -1) {
                displaySelectedKelas();
            }
        });

        loadKelasData();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainContentPanel = new javax.swing.JPanel();
        inputPanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        teksID = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        teksKelas = new javax.swing.JTextField();
        scrollPane = new javax.swing.JScrollPane();
        tabelKelas = new javax.swing.JTable();
        buttonPanel = new javax.swing.JPanel();
        buttonAdd = new javax.swing.JButton();
        buttonUpdate = new javax.swing.JButton();
        butonDelete = new javax.swing.JButton();
        buttonClear = new javax.swing.JButton();
        buttonRefresh = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Manajemen Kelas");
        setSize(new java.awt.Dimension(600, 400));

        mainContentPanel.setLayout(new java.awt.BorderLayout());

        inputPanel.setBorder(javax.swing.BorderFactory.createTitledBorder("Detail Kelas"));
        inputPanel.setLayout(new java.awt.GridLayout(3, 2, 5, 5));

        jLabel1.setText("ID:");
        inputPanel.add(jLabel1);

        teksID.setEditable(false);
        inputPanel.add(teksID);

        jLabel2.setText("Nama Kelas:");
        inputPanel.add(jLabel2);
        inputPanel.add(teksKelas);

        mainContentPanel.add(inputPanel, java.awt.BorderLayout.PAGE_START);

        tabelKelas.setModel(new javax.swing.table.DefaultTableModel(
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
        scrollPane.setViewportView(tabelKelas);

        mainContentPanel.add(scrollPane, java.awt.BorderLayout.CENTER);

        buttonPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 10, 10));

        buttonAdd.setText("Tambah");
        buttonPanel.add(buttonAdd);

        buttonUpdate.setText("Ubah");
        buttonPanel.add(buttonUpdate);

        butonDelete.setText("Hapus");
        buttonPanel.add(butonDelete);

        buttonClear.setText("Bersihkan Form");
        buttonPanel.add(buttonClear);

        buttonRefresh.setText("Segarkan Data");
        buttonPanel.add(buttonRefresh);

        mainContentPanel.add(buttonPanel, java.awt.BorderLayout.PAGE_END);

        getContentPane().add(mainContentPanel, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents
    //metode pembantu
   private void loadKelasData() {
        tableModel.setRowCount(0);
        List<kelas> kelasList = kelasDAO.getAllKelas();
        for (kelas kelas : kelasList) {
            Object[] rowData = {kelas.getId(), kelas.getKelas()};
            tableModel.addRow(rowData);
        }
    }

    private void clearForm() {
        teksID.setText("");
        teksKelas.setText("");
        tabelKelas.clearSelection();
    }

    private void displaySelectedKelas() {
        int selectedRow = tabelKelas.getSelectedRow();
        if (selectedRow >= 0) {
            teksID.setText(tableModel.getValueAt(selectedRow, 0).toString());
            teksKelas.setText(tableModel.getValueAt(selectedRow, 1).toString());
        }
    }

    private class AddButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String namaKelas = teksKelas.getText();

                if (namaKelas.isEmpty()) {
                    JOptionPane.showMessageDialog(KelasGUIFrame.this, "Nama Kelas wajib diisi.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                kelas kelas = new kelas(namaKelas);
                kelasDAO.addKelas(kelas);
                loadKelasData();
                clearForm();
                JOptionPane.showMessageDialog(KelasGUIFrame.this, "Kelas berhasil ditambahkan!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(KelasGUIFrame.this, "Error saat menambah kelas: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private class UpdateButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                if (teksID.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(KelasGUIFrame.this, "Pilih kelas yang akan diubah dari tabel.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int id = Integer.parseInt(teksID.getText());
                String namaKelas = teksKelas.getText();

                if (namaKelas.isEmpty()) {
                    JOptionPane.showMessageDialog(KelasGUIFrame.this, "Nama Kelas wajib diisi.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                kelas kelas = new kelas(id, namaKelas);
                kelasDAO.updateKelas(kelas);
                loadKelasData();
                clearForm();
                JOptionPane.showMessageDialog(KelasGUIFrame.this, "Kelas berhasil diperbarui!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(KelasGUIFrame.this, "ID Kelas tidak valid.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(KelasGUIFrame.this, "Error saat memperbarui kelas: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private class DeleteButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                if (teksID.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(KelasGUIFrame.this, "Pilih kelas yang akan dihapus dari tabel.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(KelasGUIFrame.this, "Yakin ingin menghapus kelas ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    int id = Integer.parseInt(teksID.getText());
                    kelasDAO.deleteKelas(id);
                    loadKelasData();
                    clearForm();
                    JOptionPane.showMessageDialog(KelasGUIFrame.this, "Kelas berhasil dihapus!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(KelasGUIFrame.this, "ID Kelas tidak valid.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(KelasGUIFrame.this, "Error saat menghapus kelas: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton butonDelete;
    private javax.swing.JButton buttonAdd;
    private javax.swing.JButton buttonClear;
    private javax.swing.JPanel buttonPanel;
    private javax.swing.JButton buttonRefresh;
    private javax.swing.JButton buttonUpdate;
    private javax.swing.JPanel inputPanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel mainContentPanel;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JTable tabelKelas;
    private javax.swing.JTextField teksID;
    private javax.swing.JTextField teksKelas;
    // End of variables declaration//GEN-END:variables
}
