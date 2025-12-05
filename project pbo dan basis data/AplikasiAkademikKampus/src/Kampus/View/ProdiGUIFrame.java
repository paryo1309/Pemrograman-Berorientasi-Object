package Kampus.View;
import Kampus.DAO.ProdiDAO;
import Kampus.model.Prodi;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ProdiGUIFrame extends javax.swing.JFrame {
    private ProdiDAO prodiDAO;
    private DefaultTableModel tableModel;

    public ProdiGUIFrame() {
        initComponents(); // untuk memanggil kode yang dihasilkan desainer untuk membuat UI

        // INISIALISASI DAO
        prodiDAO = new ProdiDAO();

        // INISIALISASI DefaultTableModel dan ATUR KE JTable desainer 
        String[] columnNames = {"ID", "Nama Prodi"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelProdi.setModel(tableModel); // Menggunakan variabel 'tabelProdi' dari desainer

        // ATUR ACTION LISTENERS UNTUK TOMBOL
        buttonAdd.addActionListener(new AddButtonListener());
        buttonUpdate.addActionListener(new UpdateButtonListener());
        buttonDelete.addActionListener(new DeleteButtonListener());
        buttonClear.addActionListener(e -> clearForm());
        buttonRefresh.addActionListener(e -> loadProdiData());

        // ATUR LISTENER UNTUK SELEKSI TABEL 
        tabelProdi.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabelProdi.getSelectedRow() != -1) {
                displaySelectedProdi();
            }
        });

        // MUAT DATA AWAL SAAT FRAME DIBUKA 
        loadProdiData();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainContentPanel = new javax.swing.JPanel();
        inputPanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        teksID = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        teksNamaProdi = new javax.swing.JTextField();
        scrollPane = new javax.swing.JScrollPane();
        tabelProdi = new javax.swing.JTable();
        buttonPanel = new javax.swing.JPanel();
        buttonAdd = new javax.swing.JButton();
        buttonUpdate = new javax.swing.JButton();
        buttonDelete = new javax.swing.JButton();
        buttonClear = new javax.swing.JButton();
        buttonRefresh = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Manajemen Prodi");
        setSize(new java.awt.Dimension(600, 400));

        mainContentPanel.setLayout(new java.awt.BorderLayout());

        inputPanel.setBorder(javax.swing.BorderFactory.createTitledBorder("Detail Prodi"));
        inputPanel.setLayout(new java.awt.GridLayout(3, 2, 5, 5));

        jLabel1.setText("ID:");
        inputPanel.add(jLabel1);

        teksID.setEditable(false);
        inputPanel.add(teksID);

        jLabel2.setText("Nama Prodi:");
        inputPanel.add(jLabel2);
        inputPanel.add(teksNamaProdi);

        mainContentPanel.add(inputPanel, java.awt.BorderLayout.PAGE_START);

        tabelProdi.setModel(new javax.swing.table.DefaultTableModel(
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
        scrollPane.setViewportView(tabelProdi);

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
    private void loadProdiData() {
        tableModel.setRowCount(0);
        List<Prodi> prodiList = prodiDAO.getAllProdi();
        for (Prodi prodi : prodiList) {
            Object[] rowData = {prodi.getId(), prodi.getNamaProdi()};
            tableModel.addRow(rowData);
        }
    }

    private void clearForm() {
        teksID.setText("");
        teksNamaProdi.setText("");
        tabelProdi.clearSelection();
    }

    private void displaySelectedProdi() {
        int selectedRow = tabelProdi.getSelectedRow();
        if (selectedRow >= 0) {
            teksID.setText(tableModel.getValueAt(selectedRow, 0).toString());
            teksNamaProdi.setText(tableModel.getValueAt(selectedRow, 1).toString());
        }
    }

    private class AddButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String namaProdi = teksNamaProdi.getText();

                if (namaProdi.isEmpty()) {
                    JOptionPane.showMessageDialog(ProdiGUIFrame.this, "Nama Prodi wajib diisi.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Prodi prodi = new Prodi(namaProdi);
                prodiDAO.addProdi(prodi);
                loadProdiData();
                clearForm();
                JOptionPane.showMessageDialog(ProdiGUIFrame.this, "Prodi berhasil ditambahkan!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(ProdiGUIFrame.this, "Error saat menambah prodi: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private class UpdateButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                if (teksID.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(ProdiGUIFrame.this, "Pilih prodi yang akan diubah dari tabel.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int id = Integer.parseInt(teksID.getText());
                String namaProdi = teksNamaProdi.getText();

                if (namaProdi.isEmpty()) {
                    JOptionPane.showMessageDialog(ProdiGUIFrame.this, "Nama Prodi wajib diisi.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Prodi prodi = new Prodi(id, namaProdi);
                prodiDAO.updateProdi(prodi);
                loadProdiData();
                clearForm();
                JOptionPane.showMessageDialog(ProdiGUIFrame.this, "Prodi berhasil diperbarui!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(ProdiGUIFrame.this, "ID Prodi tidak valid.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(ProdiGUIFrame.this, "Error saat memperbarui prodi: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private class DeleteButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                if (teksID.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(ProdiGUIFrame.this, "Pilih prodi yang akan dihapus dari tabel.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(ProdiGUIFrame.this, "Yakin ingin menghapus prodi ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    int id = Integer.parseInt(teksID.getText());
                    prodiDAO.deleteProdi(id);
                    loadProdiData();
                    clearForm();
                    JOptionPane.showMessageDialog(ProdiGUIFrame.this, "Prodi berhasil dihapus!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(ProdiGUIFrame.this, "ID Prodi tidak valid.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(ProdiGUIFrame.this, "Error saat menghapus prodi: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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
    private javax.swing.JTable tabelProdi;
    private javax.swing.JTextField teksID;
    private javax.swing.JTextField teksNamaProdi;
    // End of variables declaration//GEN-END:variables
}
