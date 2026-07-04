package controller;

import model.KorbanBanjir;
import model.FacePlusPlusService;
import model.DataKosongException;
import view.AplikasiBanjirView;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

// --- INTERFACE OPERASI DATA DIINTEGRASIKAN KE LOGIKA CONTROLLER ---
interface OperasiData {
    void tambahData(String nama, String urlFoto);
}

// --- OTAK SISTEM: PENGENDALI ALUR DATA & AKSI TOMBOL ---
public class AplikasiBanjirController implements ActionListener, OperasiData {
    
    private AplikasiBanjirView view;
    private FacePlusPlusService aiService;
    
    // In-Memory Database (ArrayList) disimpan di dalam Controller
    private List<KorbanBanjir> dbOrangHilang = new ArrayList<>();
    private List<KorbanBanjir> dbPengungsi = new ArrayList<>();

    public AplikasiBanjirController(AplikasiBanjirView view, FacePlusPlusService aiService) {
        this.view = view;
        this.aiService = aiService;
        this.view.pasangActionListener(this); // Mengikat aksi view ke kelas ini
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object sumberAksi = e.getSource();

        // 1. Aksi Handler Login
        if (sumberAksi == view.btnLogin) {
            if (!view.txtUser.getText().isEmpty()) {
                view.cardLayout.show(view.mainPanel, "LAYAR_HOME");
            } else {
                JOptionPane.showMessageDialog(view, "Username tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            }
        }
        // 2. Aksi Tambah Laporan Orang Hilang
        else if (sumberAksi == view.btnTambahHilang) {
            tambahData(view.txtNamaHilang.getText(), view.txtUrlHilang.getText());
            view.txtNamaHilang.setText(""); view.txtUrlHilang.setText("");
        }
        // 3. Aksi Tambah Data Pengungsi
        else if (sumberAksi == view.btnTambahPengungsi) {
            dbPengungsi.add(new KorbanBanjir(view.txtNamaPengungsi.getText(), view.txtUrlPengungsi.getText()));
            refreshTable();
            view.txtNamaPengungsi.setText(""); view.txtUrlPengungsi.setText("");
        }
        // 4. Aksi Pemicu AI Face++ Cloud
        else if (sumberAksi == view.btnJalankanAI) {
            eksekusiPencocokanAI();
        }
        // 5. Aksi Kembali ke Layar Login (Logout)
        else if (sumberAksi == view.btnLogout) {
            view.cardLayout.show(view.mainPanel, "LAYAR_LOGIN");
        }
    }

    @Override
    public void tambahData(String nama, String urlFoto) {
        dbOrangHilang.add(new KorbanBanjir(nama, urlFoto));
        refreshTable();
    }

    private void refreshTable() {
        view.modelHilang.setRowCount(0);
        for (KorbanBanjir k : dbOrangHilang) {
            view.modelHilang.addRow(new Object[]{k.getNama(), k.getUrlFoto()});
        }
        view.modelPengungsi.setRowCount(0);
        for (KorbanBanjir p : dbPengungsi) {
            view.modelPengungsi.addRow(new Object[]{p.getNama(), p.getUrlFoto()});
        }
    }

    private void eksekusiPencocokanAI() {
        try {
            if (dbOrangHilang.isEmpty() || dbPengungsi.isEmpty()) {
                throw new DataKosongException("Data antrean pemindaian masih ada yang kosong!");
            }

            KorbanBanjir target = dbOrangHilang.get(dbOrangHilang.size() - 1);
            KorbanBanjir pengungsi = dbPengungsi.get(dbPengungsi.size() - 1);

            view.btnJalankanAI.setText("⏳ Sedang Menghubungi Cloud Server Face++...");
            view.btnJalankanAI.setEnabled(false);

            // Menjalankan koneksi internet di Thread terpisah agar GUI JFrame tidak membeku
            new Thread(() -> {
                try {
                    double skor = aiService.hitungKemiripan(target.getUrlFoto(), pengungsi.getUrlFoto());

                    SwingUtilities.invokeLater(() -> {
                        if (skor >= 80.0) {
                            JOptionPane.showMessageDialog(view, 
                                "🚨 WAJAH KORBAN VALID & COCOK (>80%)!\n\n" +
                                "Kemiripan Wajah: " + skor + "%\n" +
                                "Status: Berhasil Teridentifikasi!", 
                                "Face++ API Live Success", JOptionPane.INFORMATION_MESSAGE);
                            dbOrangHilang.remove(target);
                            refreshTable();
                        } else {
                            JOptionPane.showMessageDialog(view, 
                                "Wajah Tidak Cocok.\nTingkat Kemiripan: " + skor + "%", 
                                "Face++ API Live Success", JOptionPane.WARNING_MESSAGE);
                        }
                    });
                } catch (Exception ex) {
                    SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(view, 
                            "Gagal API: " + ex.getMessage(), "Koneksi Error", JOptionPane.ERROR_MESSAGE));
                } finally {
                    SwingUtilities.invokeLater(() -> {
                        view.btnJalankanAI.setText("🤖 COCOKKAN WAJAH BERSAMA FACE++ AI (LIVE)");
                        view.btnJalankanAI.setEnabled(true);
                    });
                }
            }).start();

        } catch (DataKosongException ex) {
            JOptionPane.showMessageDialog(view, ex.getMessage(), "Peringatan", JOptionPane.WARNING_MESSAGE);
        }
    }
}