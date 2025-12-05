package Kampus;

import Kampus.View.AbsensiGUIFrame; 
import Kampus.view.DosenGUIFrame;
import Kampus.View.JadwalGUIFrame;
import Kampus.View.KelasGUIFrame;
import Kampus.View.MahasiswaAmbilMatkulGUIFrame;
import Kampus.View.MahasiswaGUIFrame;
import Kampus.View.MataKuliahGUIFrame;
import Kampus.View.NilaiGUIFrame;
import Kampus.View.ProdiGUIFrame;
import Kampus.View.SemesterGUIFrame;
import Kampus.View.SemesterMatkulGUIFrame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainApp extends JFrame {

    public MainApp() {
        setTitle("Sistem Informasi Akademik Universitas");
        setSize(400, 700); // Ukuran jendela utama
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Posisi di tengah layar

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridLayout(0, 1, 10, 10)); // Layout vertikal untuk tombol

        // Buat tombol untuk setiap manajemen
        JButton btnOpenDosen = new JButton("Manajemen Dosen");
        btnOpenDosen.addActionListener(e -> new DosenGUIFrame().setVisible(true));
        mainPanel.add(btnOpenDosen);

        JButton btnOpenMahasiswa = new JButton("Manajemen Mahasiswa");
        btnOpenMahasiswa.addActionListener(e -> new MahasiswaGUIFrame().setVisible(true));
        mainPanel.add(btnOpenMahasiswa);

        JButton btnOpenMataKuliah = new JButton("Manajemen Mata Kuliah");
        btnOpenMataKuliah.addActionListener(e -> new MataKuliahGUIFrame().setVisible(true));
        mainPanel.add(btnOpenMataKuliah);

        JButton btnOpenKelas = new JButton("Manajemen Kelas");
        btnOpenKelas.addActionListener(e -> new KelasGUIFrame().setVisible(true));
        mainPanel.add(btnOpenKelas);

        JButton btnOpenProdi = new JButton("Manajemen Prodi");
        btnOpenProdi.addActionListener(e -> new ProdiGUIFrame().setVisible(true));
        mainPanel.add(btnOpenProdi);

        JButton btnOpenSemester = new JButton("Manajemen Semester");
        btnOpenSemester.addActionListener(e -> new SemesterGUIFrame().setVisible(true));
        mainPanel.add(btnOpenSemester);

        JButton btnOpenJadwal = new JButton("Manajemen Jadwal");
        btnOpenJadwal.addActionListener(e -> new JadwalGUIFrame().setVisible(true));
        mainPanel.add(btnOpenJadwal);

        JButton btnOpenNilai = new JButton("Manajemen Nilai");
        btnOpenNilai.addActionListener(e -> new NilaiGUIFrame().setVisible(true));
        mainPanel.add(btnOpenNilai);

        JButton btnOpenAbsensi = new JButton("Manajemen Absensi");
        btnOpenAbsensi.addActionListener(e -> new AbsensiGUIFrame().setVisible(true));
        mainPanel.add(btnOpenAbsensi);

        JButton btnOpenMahasiswaAmbilMatkul = new JButton("Mahasiswa Ambil Matkul");
        btnOpenMahasiswaAmbilMatkul.addActionListener(e -> new MahasiswaAmbilMatkulGUIFrame().setVisible(true));
        mainPanel.add(btnOpenMahasiswaAmbilMatkul);

        JButton btnOpenSemesterMatkul = new JButton("Semester Matkul");
        btnOpenSemesterMatkul.addActionListener(e -> new SemesterMatkulGUIFrame().setVisible(true));
        mainPanel.add(btnOpenSemesterMatkul);

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        add(scrollPane, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MainApp().setVisible(true);
        });
    }
}