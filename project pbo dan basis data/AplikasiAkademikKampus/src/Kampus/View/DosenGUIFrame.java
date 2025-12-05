
package Kampus.view;

import Kampus.DAO.DosenDAO;
import Kampus.model.Dosen;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;



public class DosenGUIFrame extends javax.swing.JFrame {

    private DosenDAO dosenDAO;
    private DefaultTableModel tableModel;

    public DosenGUIFrame() {
        initComponents();

        dosenDAO = new DosenDAO();

        String[] columnNames = {"ID", "Nama", "NIDN", "Email", "No. HP"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelDosen.setModel(tableModel);

        buttonAdd.addActionListener(new AddButtonListener());
        buttonUpdate.addActionListener(new UpdateButtonListener());
        buttonDelete.addActionListener(new DeleteButtonListener());
        buttonClear.addActionListener(e -> clearForm());
        buttonRefresh.addActionListener(e -> loadDosenData());

        tabelDosen.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabelDosen.getSelectedRow() != -1) {
                displaySelectedDosen();
            }
        });

        loadDosenData();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainContentPanel = new javax.swing.JPanel();
        inputPanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        teksID = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        teksNama = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        teksNIDN = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        teksEmail = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        teksNoHp = new javax.swing.JTextField();
        scrollPane = new javax.swing.JScrollPane();
        tabelDosen = new javax.swing.JTable();
        buttonPanel = new javax.swing.JPanel();
        buttonAdd = new javax.swing.JButton();
        buttonUpdate = new javax.swing.JButton();
        buttonDelete = new javax.swing.JButton();
        buttonClear = new javax.swing.JButton();
        buttonRefresh = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Manajemen Dosen");
        setSize(new java.awt.Dimension(700, 500));

        mainContentPanel.setLayout(new java.awt.BorderLayout());

        inputPanel.setBorder(javax.swing.BorderFactory.createTitledBorder("Detail Dosen"));
        inputPanel.setLayout(new java.awt.GridLayout(6, 2, 5, 5));

        jLabel1.setText("ID:");
        inputPanel.add(jLabel1);

        teksID.setEditable(false);
        inputPanel.add(teksID);

        jLabel2.setText("Nama:");
        inputPanel.add(jLabel2);
        inputPanel.add(teksNama);

        jLabel3.setText("NIDN:");
        inputPanel.add(jLabel3);
        inputPanel.add(teksNIDN);

        jLabel4.setText("Email:");
        inputPanel.add(jLabel4);
        inputPanel.add(teksEmail);

        jLabel5.setText("No HP:");
        inputPanel.add(jLabel5);

        teksNoHp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                teksNoHpActionPerformed(evt);
            }
        });
        inputPanel.add(teksNoHp);

        mainContentPanel.add(inputPanel, java.awt.BorderLayout.PAGE_START);

        tabelDosen.setModel(new javax.swing.table.DefaultTableModel(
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
        scrollPane.setViewportView(tabelDosen);

        mainContentPanel.add(scrollPane, java.awt.BorderLayout.CENTER);

        buttonPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 10, 10));

        buttonAdd.setText("Tambah");
        buttonAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buttonAddActionPerformed(evt);
            }
        });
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

    private void buttonAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonAddActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_buttonAddActionPerformed

    private void teksNoHpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_teksNoHpActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_teksNoHpActionPerformed
    // metode pembantu
    private void loadDosenData() {
        tableModel.setRowCount(0);
        List<Dosen> dosenList = dosenDAO.getAllDosen();
        for (Dosen dosen : dosenList) {
            Object[] rowData = {dosen.getId(), dosen.getNama(), dosen.getNIDN(), dosen.getEmail(), dosen.getNoHp()};
            tableModel.addRow(rowData);
        }
    }

    private void clearForm() {
        teksID.setText("");
        teksNama.setText("");
        teksNIDN.setText("");
        teksEmail.setText("");
        teksNoHp.setText("");
        tabelDosen.clearSelection();
    }

    private void displaySelectedDosen() {
        int selectedRow = tabelDosen.getSelectedRow();
        if (selectedRow >= 0) {
            teksID.setText(tableModel.getValueAt(selectedRow, 0).toString());
            teksNama.setText(tableModel.getValueAt(selectedRow, 1).toString());
            teksNIDN.setText(tableModel.getValueAt(selectedRow, 2).toString());
            teksEmail.setText(tableModel.getValueAt(selectedRow, 3).toString());
            teksNoHp.setText(tableModel.getValueAt(selectedRow, 4) != null ? tableModel.getValueAt(selectedRow, 4).toString() : "");
        }
    }

    private class AddButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                String nama = teksNama.getText();
                String NIDN = teksNIDN.getText();
                String email = teksEmail.getText();
                String noHp = teksNoHp.getText().isEmpty() ? null : teksNoHp.getText();

                if (nama.isEmpty() || NIDN.isEmpty()) {
                    JOptionPane.showMessageDialog(DosenGUIFrame.this, "Nama dan NIDN wajib diisi.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Dosen dosen = new Dosen(nama, NIDN, email, noHp);
                dosenDAO.addDosen(dosen);
                loadDosenData();
                clearForm();
                JOptionPane.showMessageDialog(DosenGUIFrame.this, "Dosen berhasil ditambahkan!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(DosenGUIFrame.this, "Error saat menambah dosen: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private class UpdateButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                if (teksID.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(DosenGUIFrame.this, "Pilih dosen yang akan diubah dari tabel.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int id = Integer.parseInt(teksID.getText());
                String nama = teksNama.getText();
                String NIDN = teksNIDN.getText();
                String email = teksEmail.getText();
                String noHp = teksNoHp.getText().isEmpty() ? null : teksNoHp.getText();

                if (nama.isEmpty() || NIDN.isEmpty()) {
                    JOptionPane.showMessageDialog(DosenGUIFrame.this, "Nama dan NIDN wajib diisi.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Dosen dosen = new Dosen(id, nama, NIDN, email, noHp);
                dosenDAO.updateDosen(dosen);
                loadDosenData();
                clearForm();
                JOptionPane.showMessageDialog(DosenGUIFrame.this, "Dosen berhasil diperbarui!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(DosenGUIFrame.this, "ID Dosen tidak valid.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(DosenGUIFrame.this, "Error saat memperbarui dosen: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private class DeleteButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                if (teksID.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(DosenGUIFrame.this, "Pilih dosen yang akan dihapus dari tabel.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(DosenGUIFrame.this, "Yakin ingin menghapus dosen ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    int id = Integer.parseInt(teksID.getText());
                    dosenDAO.deleteDosen(id);
                    loadDosenData();
                    clearForm();
                    JOptionPane.showMessageDialog(DosenGUIFrame.this, "Dosen berhasil dihapus!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(DosenGUIFrame.this, "ID Dosen tidak valid.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(DosenGUIFrame.this, "Error saat menghapus dosen: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel mainContentPanel;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JTable tabelDosen;
    private javax.swing.JTextField teksEmail;
    private javax.swing.JTextField teksID;
    private javax.swing.JTextField teksNIDN;
    private javax.swing.JTextField teksNama;
    private javax.swing.JTextField teksNoHp;
    // End of variables declaration//GEN-END:variables
}
