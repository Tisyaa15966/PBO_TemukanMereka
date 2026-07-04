package view;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

// --- 5. MAIN WINDOW JFRAME (Presentasi Visual Layar UI) ---
public class AplikasiBanjirView extends JFrame {

    // ===== Palet Warna Minimalis (netral + satu aksen) =====
    private static final Color BG_APP       = new Color(0xF8FAFC); // slate-50 (background lembut)
    private static final Color BG_CARD      = Color.WHITE;
    private static final Color BG_HEADER    = Color.WHITE;
    private static final Color BG_FIELD     = new Color(0xF8FAFC);
    private static final Color BG_ICON_BOX  = new Color(0x1E293B); // slate-800, netral gelap

    private static final Color ACCENT       = new Color(0x10B981); // emerald-500 (satu-satunya aksen warna)
    private static final Color ACCENT_HOVER = new Color(0x059669);

    private static final Color TEXT_DARK    = new Color(0x0F172A); // slate-900
    private static final Color TEXT_MUTED   = new Color(0x94A3B8); // slate-400
    private static final Color TEXT_LABEL   = new Color(0x475569); // slate-600

    private static final Color BORDER_LIGHT = new Color(0xE2E8F0); // slate-200
    private static final Color BORDER_FOCUS = new Color(0xCBD5E1); // slate-300

    private static final Font FONT_TITLE   = new Font("Segoe UI", Font.BOLD, 24);
    private static final Font FONT_HEADER  = new Font("Segoe UI", Font.BOLD, 15);
    private static final Font FONT_LABEL   = new Font("Segoe UI", Font.PLAIN, 13);
    private static final Font FONT_LABEL_B = new Font("Segoe UI", Font.BOLD, 12);
    private static final Font FONT_BUTTON  = new Font("Segoe UI", Font.BOLD, 13);
    private static final Font FONT_FIELD   = new Font("Segoe UI", Font.PLAIN, 14);

    public JPanel mainPanel;
    public CardLayout cardLayout;

    // Komponen Login
    public JTextField txtUser;
    public JPasswordField txtPass;
    public JButton btnLogin;

    // Komponen Home Dashboard
    public JTable tabelOrangHilang, tabelPengungsi;
    public DefaultTableModel modelHilang, modelPengungsi;
    public JTextField txtNamaHilang, txtUrlHilang, txtNamaPengungsi, txtUrlPengungsi;
    public JButton btnTambahHilang, btnTambahPengungsi, btnJalankanAI, btnLogout;

    public AplikasiBanjirView() {
        setTitle("Temukan Mereka - Sistem Penyelamatan Banjir (MVC)");
        setSize(1000, 640);
        setMinimumSize(new Dimension(900, 560));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(buatHalamanLogin(), "LAYAR_LOGIN");
        mainPanel.add(buatHalamanHome(), "LAYAR_HOME");

        add(mainPanel);
        cardLayout.show(mainPanel, "LAYAR_LOGIN");
    }

    // ============================================================
    //  HALAMAN LOGIN
    // ============================================================
    private JPanel buatHalamanLogin() {
        // Panel luar flat, satu warna netral saja (tanpa gradient)
        JPanel outerBg = new JPanel(new GridBagLayout());
        outerBg.setBackground(BG_APP);

        // Kartu login putih dengan border tipis (bukan shadow/gradient berwarna)
        RoundedPanel card = new RoundedPanel(16, BG_CARD, BORDER_LIGHT);
        card.setLayout(new GridBagLayout());
        card.setPreferredSize(new Dimension(420, 460));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 40, 8, 40);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridx = 0;

        // Kotak ikon netral (bukan emoji berwarna-warni)
        JLabel lblIcon = new JLabel("~", JLabel.CENTER) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(BG_ICON_BOX);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
                g2.setColor(Color.WHITE);
                g2.setStroke(new BasicStroke(2.4f));
                int w = getWidth(), h = getHeight();
                g2.drawLine(w / 2 - 12, h / 2 + 4, w / 2 - 4, h / 2 - 4);
                g2.drawLine(w / 2 - 4, h / 2 - 4, w / 2 + 4, h / 2 + 4);
                g2.drawLine(w / 2 + 4, h / 2 + 4, w / 2 + 12, h / 2 - 4);
                g2.dispose();
            }
        };
        lblIcon.setPreferredSize(new Dimension(52, 52));
        JPanel iconWrap = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        iconWrap.setOpaque(false);
        lblIcon.setMaximumSize(new Dimension(52, 52));
        iconWrap.add(lblIcon);
        c.gridy = 0; c.insets = new Insets(40, 40, 0, 40);
        card.add(iconWrap, c);

        JLabel lblTitle = new JLabel("TEMUKAN MEREKA", JLabel.CENTER);
        lblTitle.setFont(FONT_TITLE);
        lblTitle.setForeground(TEXT_DARK);
        c.gridy = 1; c.insets = new Insets(20, 40, 0, 40);
        card.add(lblTitle, c);

        JLabel lblSubtitle = new JLabel("Sistem Penyelamatan Banjir", JLabel.CENTER);
        lblSubtitle.setFont(FONT_LABEL);
        lblSubtitle.setForeground(TEXT_MUTED);
        c.gridy = 2; c.insets = new Insets(4, 40, 28, 40);
        card.add(lblSubtitle, c);

        JLabel lblUser = new JLabel("Username");
        lblUser.setFont(FONT_LABEL_B);
        lblUser.setForeground(TEXT_LABEL);
        c.gridy = 3; c.insets = new Insets(4, 40, 0, 40);
        card.add(lblUser, c);

        txtUser = new JTextField(18);
        styleTextField(txtUser);
        c.gridy = 4; c.insets = new Insets(6, 40, 0, 40);
        card.add(txtUser, c);

        JLabel lblPass = new JLabel("Password");
        lblPass.setFont(FONT_LABEL_B);
        lblPass.setForeground(TEXT_LABEL);
        c.gridy = 5; c.insets = new Insets(16, 40, 0, 40);
        card.add(lblPass, c);

        txtPass = new JPasswordField(18);
        styleTextField(txtPass);
        c.gridy = 6; c.insets = new Insets(6, 40, 0, 40);
        card.add(txtPass, c);

        btnLogin = new ModernButton("Masuk ke Sistem", ACCENT, ACCENT_HOVER, Color.WHITE);
        btnLogin.setFont(FONT_BUTTON);
        btnLogin.setPreferredSize(new Dimension(0, 44));
        c.gridy = 7; c.insets = new Insets(28, 40, 40, 40);
        card.add(btnLogin, c);

        GridBagConstraints wrap = new GridBagConstraints();
        outerBg.add(card, wrap);

        JPanel outer = new JPanel(new BorderLayout());
        outer.setBackground(BG_APP);
        outer.add(outerBg, BorderLayout.CENTER);
        return outer;
    }

    // ============================================================
    //  HALAMAN HOME / DASHBOARD
    // ============================================================
    private JPanel buatHalamanHome() {
        JPanel panel = new JPanel(new BorderLayout(0, 0));
        panel.setBackground(BG_APP);

        // ---- HEADER ----
        JPanel pnlHeader = new JPanel(new BorderLayout());
        pnlHeader.setBackground(BG_HEADER);
        pnlHeader.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_LIGHT),
                BorderFactory.createEmptyBorder(18, 24, 18, 24)
        ));

        JPanel titleBox = new JPanel();
        titleBox.setOpaque(false);
        titleBox.setLayout(new BoxLayout(titleBox, BoxLayout.Y_AXIS));
        JLabel lblWelcome = new JLabel("Dashboard Penanggulangan Banjir");
        lblWelcome.setForeground(TEXT_DARK);
        lblWelcome.setFont(FONT_HEADER);
        JLabel lblStatus = new JLabel("Live AI Monitoring");
        lblStatus.setForeground(TEXT_MUTED);
        lblStatus.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        titleBox.add(lblWelcome);
        titleBox.add(Box.createVerticalStrut(3));
        titleBox.add(lblStatus);
        pnlHeader.add(titleBox, BorderLayout.WEST);

        btnLogout = new ModernButton("Logout", BG_APP, BORDER_LIGHT, TEXT_LABEL);
        btnLogout.setFont(FONT_BUTTON);
        btnLogout.setPreferredSize(new Dimension(96, 36));
        JPanel logoutWrap = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        logoutWrap.setOpaque(false);
        logoutWrap.add(btnLogout);
        pnlHeader.add(logoutWrap, BorderLayout.EAST);
        panel.add(pnlHeader, BorderLayout.NORTH);

        // ---- CONTENT ----
        JPanel pnlContent = new JPanel(new GridLayout(1, 2, 16, 16));
        pnlContent.setOpaque(false);
        pnlContent.setBorder(BorderFactory.createEmptyBorder(20, 20, 12, 20));

        // ---- KOLOM KIRI: LAPORAN WARGA ----
        RoundedPanel pnlKiri = new RoundedPanel(12, BG_CARD, BORDER_LIGHT);
        pnlKiri.setLayout(new BorderLayout(8, 8));
        pnlKiri.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JLabel lblKiriTitle = sectionTitle("1. Laporan Keluarga (Orang Hilang)");
        pnlKiri.add(lblKiriTitle, BorderLayout.NORTH);

        JPanel formKiri = new JPanel(new GridLayout(2, 2, 8, 8));
        formKiri.setOpaque(false);
        formKiri.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        formKiri.add(fieldLabel("Nama Korban:"));
        txtNamaHilang = new JTextField(); styleTextField(txtNamaHilang);
        formKiri.add(txtNamaHilang);
        formKiri.add(fieldLabel("URL Foto Online:"));
        txtUrlHilang = new JTextField(); styleTextField(txtUrlHilang);
        formKiri.add(txtUrlHilang);

        JPanel pnlKiriTop = new JPanel(new BorderLayout());
        pnlKiriTop.setOpaque(false);
        pnlKiriTop.add(lblKiriTitle, BorderLayout.NORTH);
        pnlKiriTop.add(formKiri, BorderLayout.CENTER);
        pnlKiri.add(pnlKiriTop, BorderLayout.NORTH);

        modelHilang = new DefaultTableModel(new String[]{"Nama Korban", "URL Foto"}, 0);
        tabelOrangHilang = new JTable(modelHilang);
        styleTable(tabelOrangHilang);
        JScrollPane spHilang = new JScrollPane(tabelOrangHilang);
        styleScrollPane(spHilang);
        pnlKiri.add(spHilang, BorderLayout.CENTER);

        btnTambahHilang = new ModernButton("+ Tambah Laporan", TEXT_DARK, Color.BLACK, Color.WHITE);
        btnTambahHilang.setFont(FONT_BUTTON);
        btnTambahHilang.setPreferredSize(new Dimension(0, 40));
        JPanel wrapBtnKiri = new JPanel(new BorderLayout());
        wrapBtnKiri.setOpaque(false);
        wrapBtnKiri.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        wrapBtnKiri.add(btnTambahHilang, BorderLayout.CENTER);
        pnlKiri.add(wrapBtnKiri, BorderLayout.SOUTH);
        pnlContent.add(pnlKiri);

        // ---- KOLOM KANAN: DATA PETUGAS ----
        RoundedPanel pnlKanan = new RoundedPanel(12, BG_CARD, BORDER_LIGHT);
        pnlKanan.setLayout(new BorderLayout(8, 8));
        pnlKanan.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JLabel lblKananTitle = sectionTitle("2. Data Petugas Posko (Pengungsi)");

        JPanel formKanan = new JPanel(new GridLayout(2, 2, 8, 8));
        formKanan.setOpaque(false);
        formKanan.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        formKanan.add(fieldLabel("Nama Pengungsi:"));
        txtNamaPengungsi = new JTextField(); styleTextField(txtNamaPengungsi);
        formKanan.add(txtNamaPengungsi);
        formKanan.add(fieldLabel("URL Foto Posko:"));
        txtUrlPengungsi = new JTextField(); styleTextField(txtUrlPengungsi);
        formKanan.add(txtUrlPengungsi);

        JPanel pnlKananTop = new JPanel(new BorderLayout());
        pnlKananTop.setOpaque(false);
        pnlKananTop.add(lblKananTitle, BorderLayout.NORTH);
        pnlKananTop.add(formKanan, BorderLayout.CENTER);
        pnlKanan.add(pnlKananTop, BorderLayout.NORTH);

        modelPengungsi = new DefaultTableModel(new String[]{"Nama Pengungsi", "URL Foto"}, 0);
        tabelPengungsi = new JTable(modelPengungsi);
        styleTable(tabelPengungsi);
        JScrollPane spPengungsi = new JScrollPane(tabelPengungsi);
        styleScrollPane(spPengungsi);
        pnlKanan.add(spPengungsi, BorderLayout.CENTER);

        btnTambahPengungsi = new ModernButton("+ Tambah Pengungsi", TEXT_DARK, Color.BLACK, Color.WHITE);
        btnTambahPengungsi.setFont(FONT_BUTTON);
        btnTambahPengungsi.setPreferredSize(new Dimension(0, 40));
        JPanel wrapBtnKanan = new JPanel(new BorderLayout());
        wrapBtnKanan.setOpaque(false);
        wrapBtnKanan.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        wrapBtnKanan.add(btnTambahPengungsi, BorderLayout.CENTER);
        pnlKanan.add(wrapBtnKanan, BorderLayout.SOUTH);
        pnlContent.add(pnlKanan);

        panel.add(pnlContent, BorderLayout.CENTER);

        // ---- FOOTER: TOMBOL AI ----
        btnJalankanAI = new ModernButton("Cocokkan Wajah dengan Face++ AI", ACCENT, ACCENT_HOVER, Color.WHITE);
        btnJalankanAI.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnJalankanAI.setPreferredSize(new Dimension(0, 52));
        JPanel footerWrap = new JPanel(new BorderLayout());
        footerWrap.setOpaque(false);
        footerWrap.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));
        footerWrap.add(btnJalankanAI, BorderLayout.CENTER);
        panel.add(footerWrap, BorderLayout.SOUTH);

        return panel;
    }

    // ============================================================
    //  HELPER STYLING METHODS
    // ============================================================
    private JLabel sectionTitle(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(FONT_HEADER);
        lbl.setForeground(TEXT_DARK);
        lbl.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));
        return lbl;
    }

    private JLabel fieldLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(FONT_LABEL_B);
        lbl.setForeground(TEXT_MUTED);
        return lbl;
    }

    private void styleTextField(JTextField field) {
        field.setFont(FONT_FIELD);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_LIGHT, 1, true),
                BorderFactory.createEmptyBorder(9, 12, 9, 12)
        ));
        field.setBackground(BG_FIELD);
        field.setForeground(TEXT_DARK);
        field.setCaretColor(TEXT_DARK);
    }

    private void styleTable(JTable table) {
        table.setFont(FONT_LABEL);
        table.setForeground(TEXT_DARK);
        table.setRowHeight(32);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setSelectionBackground(BG_FIELD);
        table.setSelectionForeground(TEXT_DARK);
        table.setFillsViewportHeight(true);
        table.setBackground(Color.WHITE);

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 11));
        header.setBackground(Color.WHITE);
        header.setForeground(TEXT_MUTED);
        header.setPreferredSize(new Dimension(0, 32));
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER_LIGHT));
    }

    private void styleScrollPane(JScrollPane sp) {
        sp.setBorder(BorderFactory.createLineBorder(BORDER_LIGHT, 1, true));
        sp.getViewport().setBackground(Color.WHITE);
    }

    // ============================================================
    //  KOMPONEN KUSTOM: ROUNDED PANEL & MODERN BUTTON
    // ============================================================
    private static class RoundedPanel extends JPanel {
        private final int radius;
        private final Color bg;
        private final Color border;

        RoundedPanel(int radius, Color bg) {
            this(radius, bg, null);
        }

        RoundedPanel(int radius, Color bg, Color border) {
            this.radius = radius;
            this.bg = bg;
            this.border = border;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(bg);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
            if (border != null) {
                g2.setColor(border);
                g2.setStroke(new BasicStroke(1f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
            }
            g2.dispose();
            super.paintComponent(g);
        }
    }

    /**
     * Tombol flat minimalis. Untuk tombol solid (aksen), baseColor = warna aksen.
     * Untuk tombol outline netral (mis. Logout), baseColor = warna latar (mis. abu muda)
     * dan borderColor menampilkan garis tepi tipis alih-alih blok warna.
     */
    private static class ModernButton extends JButton {
        private final Color baseColor;
        private final Color hoverColor;
        private Color currentColor;

        ModernButton(String text, Color baseColor, Color fg) {
            this(text, baseColor, baseColor.darker(), fg);
        }

        ModernButton(String text, Color baseColor, Color hoverColor, Color fg) {
            super(text);
            this.baseColor = baseColor;
            this.hoverColor = hoverColor;
            this.currentColor = baseColor;
            setForeground(fg);
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
            setOpaque(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    currentColor = hoverColor;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    currentColor = baseColor;
                    repaint();
                }

                @Override
                public void mousePressed(MouseEvent e) {
                    currentColor = hoverColor.darker();
                    repaint();
                }

                @Override
                public void mouseReleased(MouseEvent e) {
                    currentColor = hoverColor;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(currentColor);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
            g2.setColor(BORDER_LIGHT);
            g2.setStroke(new BasicStroke(1f));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 8, 8);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // Registrasi Event Listener yang dikontrol oleh objek Controller
    public void pasangActionListener(ActionListener listener) {
        btnLogin.addActionListener(listener);
        btnTambahHilang.addActionListener(listener);
        btnTambahPengungsi.addActionListener(listener);
        btnJalankanAI.addActionListener(listener);
        btnLogout.addActionListener(listener);
    }
}
