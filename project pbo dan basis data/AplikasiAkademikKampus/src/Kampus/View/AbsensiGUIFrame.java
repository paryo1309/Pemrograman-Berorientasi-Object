
package Kampus.View;
import Kampus.DAO.AbsensiDAO;
import Kampus.DAO.DosenDAO;
import Kampus.DAO.MahasiswaDAO;
import Kampus.DAO.MataKuliahDAO;
import Kampus.model.Absensi;
import Kampus.model.Dosen;
import Kampus.model.Mahasiswa;
import Kampus.model.MataKuliah;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.time.ZoneId; 
import java.util.Date; 

public class AbsensiGUIFrame extends javax.swing.JFrame {
    private AbsensiDAO absensiDAO;
    private DosenDAO dosenDAO;
    private MahasiswaDAO mahasiswaDAO;
    private MataKuliahDAO mataKuliahDAO;
    private Map<String, Integer> dosenMap;
    private Map<String, Integer> mahasiswaMap;
    private Map<String, Integer> mataKuliahMap;
    private DefaultTableModel tableModel;



    public AbsensiGUIFrame() {
        initComponents(); // untuk memanggil kode yang dihasilkan desainer untuk membuat UI

        //  INISIALISASI DAO DAN MAPS 
        absensiDAO = new AbsensiDAO();
        dosenDAO = new DosenDAO();
        mahasiswaDAO = new MahasiswaDAO();
        mataKuliahDAO = new MataKuliahDAO();

        dosenMap = new HashMap<>();
        mahasiswaMap = new HashMap<>();
        mataKuliahMap = new HashMap<>();
        
        // INISIALISASI DefaultTableModel dan ATUR KE JTable desainer 
        String[] columnNames = {"ID", "Tanggal", "Status", "Dosen", "Mahasiswa", "Mata Kuliah"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }    
        };
        tabelAbsensi.setModel(tableModel); // Menggunakan variabel 'tabelAbsensi' dari desainer

        // ATUR ACTION LISTENERS UNTUK TOMBOL (menggunakan nama variabel desainer) 
        buttonAdd.addActionListener(new AddButtonListener());
        buttonUpdate.addActionListener(new UpdateButtonListener());
        buttonDelete.addActionListener(new DeleteButtonListener());
        buttonClear.addActionListener(e -> clearForm());
        buttonRefresh.addActionListener(e -> {
            populateComboBoxes();
            loadAbsensiData();
        });

        // ATUR LISTENER UNTUK SELEKSI TABEL (menggunakan nama variabel desainer) 
        tabelAbsensi.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabelAbsensi.getSelectedRow() != -1) {
                displaySelectedAbsensi();
            }
        });

        // MUAT DATA AWAL SAAT FRAME DIBUKA 
        populateComboBoxes();
        loadAbsensiData();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jDateChooser2 = new com.toedter.calendar.JDateChooser();
        jPanel1 = new javax.swing.JPanel();
        mainContentPanel = new javax.swing.JPanel();
        scrollPane = new javax.swing.JScrollPane();
        tabelAbsensi = new javax.swing.JTable();
        inputPanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        teksId = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jDateChooser3 = new com.toedter.calendar.JDateChooser();
        jLabel3 = new javax.swing.JLabel();
        comboStatus = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        comboDosen = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        comboMhs = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        comboMk = new javax.swing.JComboBox<>();
        buttonPanel = new javax.swing.JPanel();
        buttonAdd = new javax.swing.JButton();
        buttonUpdate = new javax.swing.JButton();
        buttonDelete = new javax.swing.JButton();
        buttonClear = new javax.swing.JButton();
        buttonRefresh = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Manajemen Absensi");
        setSize(new java.awt.Dimension(800, 600));

        mainContentPanel.setLayout(new java.awt.BorderLayout());

        scrollPane.setViewportView(null);

        tabelAbsensi.setModel(new javax.swing.table.DefaultTableModel(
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
        scrollPane.setViewportView(tabelAbsensi);

        mainContentPanel.add(scrollPane, java.awt.BorderLayout.CENTER);

        inputPanel.setBorder(javax.swing.BorderFactory.createTitledBorder("Detail Absensi"));
        inputPanel.setLayout(new java.awt.GridLayout(7, 2, 5, 5));

        jLabel1.setText("ID:");
        inputPanel.add(jLabel1);

        teksId.setEditable(false);
        teksId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                teksIdActionPerformed(evt);
            }
        });
        inputPanel.add(teksId);

        jLabel2.setText("Tanggal Absensi (YYYY-MM-DD):");
        inputPanel.add(jLabel2);
        inputPanel.add(jDateChooser3);

        jLabel3.setText("Status:");
        inputPanel.add(jLabel3);

        comboStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "hadir", "sakit", "izin", "alpha" }));
        inputPanel.add(comboStatus);

        jLabel4.setText("Dosen:");
        inputPanel.add(jLabel4);

        comboDosen.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        comboDosen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                comboDosenActionPerformed(evt);
            }
        });
        inputPanel.add(comboDosen);

        jLabel5.setText("Mahasiswa:");
        inputPanel.add(jLabel5);

        comboMhs.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        inputPanel.add(comboMhs);

        jLabel6.setText("Mata Kuliah:");
        inputPanel.add(jLabel6);

        comboMk.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        inputPanel.add(comboMk);

        mainContentPanel.add(inputPanel, java.awt.BorderLayout.PAGE_START);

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

        buttonClear.setText("Bersihkan form");
        buttonPanel.add(buttonClear);

        buttonRefresh.setText("Bersihkan data");
        buttonPanel.add(buttonRefresh);

        mainContentPanel.add(buttonPanel, java.awt.BorderLayout.PAGE_END);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(mainContentPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 439, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(mainContentPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 460, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void teksIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_teksIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_teksIdActionPerformed

    private void buttonAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonAddActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_buttonAddActionPerformed

    private void comboDosenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_comboDosenActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_comboDosenActionPerformed
    //metode dan listener UI
   private void populateComboBoxes() {
        comboDosen.removeAllItems();
        comboMhs.removeAllItems();
        comboMk.removeAllItems();
        dosenMap.clear();
        mahasiswaMap.clear();
        mataKuliahMap.clear();

        comboDosen.addItem("-- Pilih Dosen --");
        comboMhs.addItem("-- Pilih Mahasiswa --");
        comboMk.addItem("-- Pilih Mata Kuliah --");

        List<Dosen> dosenList = dosenDAO.getAllDosen();
        for (Dosen d : dosenList) {
            comboDosen.addItem(d.getNama());
            dosenMap.put(d.getNama(), d.getId());
        }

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
    }

    private void loadAbsensiData() {
        tableModel.setRowCount(0);
        List<Absensi> absensiList = absensiDAO.getAllAbsensi();
        for (Absensi absensi : absensiList) {
            String dosenNama = (absensi.getDosen() != null) ? absensi.getDosen().getNama() : "N/A";
            String mhsNama = (absensi.getMahasiswa() != null) ? absensi.getMahasiswa().getNama() + " (" + absensi.getMahasiswa().getNim() + ")" : "N/A";
            String mkNama = (absensi.getMataKuliah() != null) ? absensi.getMataKuliah().getMatkul() : "N/A";

            Object[] rowData = {
                absensi.getId(),
                absensi.getTanggalAbsensi(),
                absensi.getStatus(),
                dosenNama,
                mhsNama,
                mkNama
            };
            tableModel.addRow(rowData);
        }
    }

    private void clearForm() {
        teksId.setText("");
        jDateChooser3.setDate(null); 
        comboStatus.setSelectedIndex(0);
        comboDosen.setSelectedIndex(-1);
        comboMhs.setSelectedIndex(-1);
        comboMk.setSelectedIndex(-1);
        tabelAbsensi.clearSelection();
    }

    private void displaySelectedAbsensi() {
        int selectedRow = tabelAbsensi.getSelectedRow();
        if (selectedRow >= 0) {
            teksId.setText(tableModel.getValueAt(selectedRow, 0).toString());
            // Konversi LocalDate dari tabel ke java.util.Date untuk JDateChooser
            LocalDate tanggalDariTabel = (LocalDate) tableModel.getValueAt(selectedRow, 1);
            if (tanggalDariTabel != null) {
                jDateChooser3.setDate(Date.from(tanggalDariTabel.atStartOfDay(ZoneId.systemDefault()).toInstant())); // Menggunakan jDateChooser1
            } else {
                jDateChooser3.setDate(null); 
            }
            comboStatus.setSelectedItem(tableModel.getValueAt(selectedRow, 2).toString());

            String dosenNama = tableModel.getValueAt(selectedRow, 3).toString();
            String mhsNama = tableModel.getValueAt(selectedRow, 4).toString();
            String mkNama = tableModel.getValueAt(selectedRow, 5).toString();

            if (dosenMap.containsKey(dosenNama)) comboDosen.setSelectedItem(dosenNama); else comboDosen.setSelectedIndex(-1);
            if (mahasiswaMap.containsKey(mhsNama)) comboMhs.setSelectedItem(mhsNama); else comboMhs.setSelectedIndex(-1);
            if (mataKuliahMap.containsKey(mkNama)) comboMk.setSelectedItem(mkNama); else comboMk.setSelectedIndex(-1);
        }
    }

    // --- INNER CLASSES UNTUK EVENT LISTENERS ---
    private class AddButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                // MENGGUNAKAN JDateChooser
                Date utilDate = jDateChooser3.getDate(); // Menggunakan jDateChooser1
                if (utilDate == null) {
                    JOptionPane.showMessageDialog(AbsensiGUIFrame.this, "Tanggal Absensi wajib diisi.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                LocalDate tanggalAbsensi = utilDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

                String status = (String) comboStatus.getSelectedItem();

                String selectedDosenName = (String) comboDosen.getSelectedItem();
                String selectedMhsName = (String) comboMhs.getSelectedItem();
                String selectedMkName = (String) comboMk.getSelectedItem();

                if (status == null || selectedDosenName == null || selectedMhsName == null || selectedMkName == null) {
                    JOptionPane.showMessageDialog(AbsensiGUIFrame.this, "Semua field wajib diisi (kecuali ID).", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int idDosen = dosenMap.get(selectedDosenName);
                int idMahasiswa = mahasiswaMap.get(selectedMhsName);
                int idMk = mataKuliahMap.get(selectedMkName);

                Absensi absensi = new Absensi(idDosen, idMahasiswa, idMk, status, tanggalAbsensi);
                absensiDAO.addAbsensi(absensi);
                loadAbsensiData();
                clearForm();
                JOptionPane.showMessageDialog(AbsensiGUIFrame.this, "Absensi berhasil ditambahkan!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(AbsensiGUIFrame.this, "Error saat menambah absensi: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private class UpdateButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                if (teksId.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(AbsensiGUIFrame.this, "Pilih absensi yang akan diubah dari tabel.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int id = Integer.parseInt(teksId.getText());
                // Menggunakan JDateChooser
                Date utilDate = jDateChooser3.getDate(); // Menggunakan jDateChooser1
                if (utilDate == null) {
                    JOptionPane.showMessageDialog(AbsensiGUIFrame.this, "Tanggal Absensi wajib diisi.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                LocalDate tanggalAbsensi = utilDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

                String status = (String) comboStatus.getSelectedItem();

                String selectedDosenName = (String) comboDosen.getSelectedItem();
                String selectedMhsName = (String) comboMhs.getSelectedItem();
                String selectedMkName = (String) comboMk.getSelectedItem();

                if (status == null || selectedDosenName == null || selectedMhsName == null || selectedMkName == null) {
                    JOptionPane.showMessageDialog(AbsensiGUIFrame.this, "Semua field wajib diisi (kecuali ID).", "Input Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int idDosen = dosenMap.get(selectedDosenName);
                int idMahasiswa = mahasiswaMap.get(selectedMhsName);
                int idMk = mataKuliahMap.get(selectedMkName);

                Absensi absensi = new Absensi(id, idDosen, idMahasiswa, idMk, status, tanggalAbsensi);
                absensiDAO.updateAbsensi(absensi);
                loadAbsensiData();
                clearForm();
                JOptionPane.showMessageDialog(AbsensiGUIFrame.this, "Absensi berhasil diperbarui!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(AbsensiGUIFrame.this, "ID Absensi tidak valid.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(AbsensiGUIFrame.this, "Error saat memperbarui absensi: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }

    private class DeleteButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            try {
                if (teksId.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(AbsensiGUIFrame.this, "Pilih absensi yang akan dihapus dari tabel.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(AbsensiGUIFrame.this, "Yakin ingin menghapus absensi ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    int id = Integer.parseInt(teksId.getText());
                    absensiDAO.deleteAbsensi(id);
                    loadAbsensiData();
                    clearForm();
                    JOptionPane.showMessageDialog(AbsensiGUIFrame.this, "Absensi berhasil dihapus!");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(AbsensiGUIFrame.this, "ID Absensi tidak valid.", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(AbsensiGUIFrame.this, "Error saat menghapus absensi: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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
    private javax.swing.JComboBox<String> comboMhs;
    private javax.swing.JComboBox<String> comboMk;
    private javax.swing.JComboBox<String> comboStatus;
    private javax.swing.JPanel inputPanel;
    private com.toedter.calendar.JDateChooser jDateChooser2;
    private com.toedter.calendar.JDateChooser jDateChooser3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel mainContentPanel;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JTable tabelAbsensi;
    private javax.swing.JTextField teksId;
    // End of variables declaration//GEN-END:variables
}
