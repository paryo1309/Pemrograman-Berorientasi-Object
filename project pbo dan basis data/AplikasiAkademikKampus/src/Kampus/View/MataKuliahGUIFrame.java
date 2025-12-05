
package Kampus.View;
import Kampus.DAO.MataKuliahDAO;
import Kampus.model.MataKuliah;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class MataKuliahGUIFrame extends javax.swing.JFrame {
    private MataKuliahDAO mataKuliahDAO;
    private DefaultTableModel tableModel;


    public MataKuliahGUIFrame() {
        initComponents(); // PENTING: Ini memanggil kode yang dihasilkan desainer untuk membuat UI

        // INISIALISASI DAO
        mataKuliahDAO = new MataKuliahDAO();

        //  INISIALISASI DefaultTableModel dan ATUR KE JTable desainer 
        String[] columnNames = {"ID", "Mata Kuliah", "SKS"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelMk.setModel(tableModel); // Menggunakan variabel 'tabelMk' dari desainer

        // ATUR ACTION LISTENERS UNTUK TOMBOL
        buttonAdd.addActionListener(new AddButtonListener());
        buttonUpdate.addActionListener(new UpdateButtonListener());
        buttonDelete.addActionListener(new DeleteButtonListener());
        buttonClear.addActionListener(e -> clearForm());
        buttonRefresh.addActionListener(e -> loadMataKuliahData());

        // ATUR LISTENER UNTUK SELEKSI TABEL
        tabelMk.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabelMk.getSelectedRow() != -1) {
                displaySelectedMataKuliah();
            }
        });

        // MUAT DATA AWAL SAAT FRAME DIBUKA 
        loadMataKuliahData();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainContentPanel = new javax.swing.JPanel();
        inputPanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        teksID = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        teksMk = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        teksSKS = new javax.swing.JTextField();
        scrollPane = new javax.swing.JScrollPane();
        tabelMk = new javax.swing.JTable();
        buttonPanel = new javax.swing.JPanel();
        buttonAdd = new javax.swing.JButton();
        buttonUpdate = new javax.swing.JButton();
        buttonDelete = new javax.swing.JButton();
        buttonClear = new javax.swing.JButton();
        buttonRefresh = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Manajemen Mata Kuliah");
        setSize(new java.awt.Dimension(700, 500));

        mainContentPanel.setLayout(new java.awt.BorderLayout());

        inputPanel.setBorder(javax.swing.BorderFactory.createTitledBorder("Detail Mata Kuliah"));
        inputPanel.setLayout(new java.awt.GridLayout(4, 2, 5, 5));

        jLabel1.setText("ID:");
        inputPanel.add(jLabel1);

        teksID.setEditable(false);
        inputPanel.add(teksID);

        jLabel2.setText("Mata Kuliah:");
        inputPanel.add(jLabel2);
        inputPanel.add(teksMk);

        jLabel3.setText("SKS:");
        inputPanel.add(jLabel3);
        inputPanel.add(teksSKS);

        mainContentPanel.add(inputPanel, java.awt.BorderLayout.PAGE_START);

        tabelMk.setModel(new javax.swing.table.DefaultTableModel(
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
        scrollPane.setViewportView(tabelMk);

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
    private void loadMataKuliahData() {
        tableModel.setRowCount(0);
        List<MataKuliah> mkList = mataKuliahDAO.getAllMataKuliah();
        for (MataKuliah mk : mkList) {
            Object[] rowData = {mk.getId(), mk.getMatkul(), mk.getSks()};
            tableModel.addRow(rowData);
        }
    }

    private void clearForm() {
        teksID.setText("");
        teksMk.setText("");
        teksSKS.setText("");
        tabelMk.clearSelection();
    }

    private void displaySelectedMataKuliah() {
        int selectedRow = tabelMk.getSelectedRow();
        if (selectedRow >= 0) {
            teksID.setText(tableModel.getValueAt(selectedRow, 0).toString());
            teksMk.setText(tableModel.getValueAt(selectedRow, 1).toString());
            teksSKS.setText(tableModel.getValueAt(selectedRow, 2).toString());
        }
    }

    private class AddButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String matkul = teksMk.getText();
                String sks = teksSKS.getText();

                if (matkul.isEmpty() || sks.isEmpty()) {
                    JOptionPane.showMessageDialog(MataKuliahGUIFrame.this, "Nama Mata Kuliah dan SKS wajib diisi.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                MataKuliah mk = new MataKuliah(matkul, sks);
                mataKuliahDAO.addMataKuliah(mk);
                loadMataKuliahData();
                clearForm();
                JOptionPane.showMessageDialog(MataKuliahGUIFrame.this, "Mata Kuliah berhasil ditambahkan!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(MataKuliahGUIFrame.this, "Error saat menambah Mata Kuliah: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private class UpdateButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                if (teksID.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(MataKuliahGUIFrame.this, "Pilih Mata Kuliah yang akan diubah dari tabel.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int id = Integer.parseInt(teksID.getText());
                String matkul = teksMk.getText();
                String sks = teksSKS.getText();

                if (matkul.isEmpty() || sks.isEmpty()) {
                    JOptionPane.showMessageDialog(MataKuliahGUIFrame.this, "Nama Mata Kuliah dan SKS wajib diisi.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                MataKuliah mk = new MataKuliah(id, matkul, sks);
                mataKuliahDAO.updateMataKuliah(mk);
                loadMataKuliahData();
                clearForm();
                JOptionPane.showMessageDialog(MataKuliahGUIFrame.this, "Mata Kuliah berhasil diperbarui!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(MataKuliahGUIFrame.this, "ID Mata Kuliah tidak valid.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(MataKuliahGUIFrame.this, "Error saat memperbarui Mata Kuliah: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private class DeleteButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                if (teksID.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(MataKuliahGUIFrame.this, "Pilih Mata Kuliah yang akan dihapus dari tabel.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(MataKuliahGUIFrame.this, "Yakin ingin menghapus Mata Kuliah ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    int id = Integer.parseInt(teksID.getText());
                    mataKuliahDAO.deleteMataKuliah(id);
                    loadMataKuliahData();
                    clearForm();
                    JOptionPane.showMessageDialog(MataKuliahGUIFrame.this, "Mata Kuliah berhasil dihapus!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(MataKuliahGUIFrame.this, "ID Mata Kuliah tidak valid.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(MataKuliahGUIFrame.this, "Error saat menghapus Mata Kuliah: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel mainContentPanel;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JTable tabelMk;
    private javax.swing.JTextField teksID;
    private javax.swing.JTextField teksMk;
    private javax.swing.JTextField teksSKS;
    // End of variables declaration//GEN-END:variables
}
