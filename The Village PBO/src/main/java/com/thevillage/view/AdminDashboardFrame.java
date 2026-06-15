package com.thevillage.view;

import com.thevillage.model.User;
import java.awt.CardLayout;
import java.awt.event.ActionListener;

public class AdminDashboardFrame extends javax.swing.JFrame {

    private CardLayout cardLayout;
    private OverviewPanel overviewPanel;
    private EventPanel eventPanel;
    private TiketPanel tiketPanel;
    private ProdukPanel produkPanel;
    private PengelolaPanel pengelolaPanel;
    private TransaksiPanel transaksiPanel;
    private TransactionHistoryPanel historyPanel;
    private VerifikasiPanel verifikasiPanel;
    private LaporanPanel laporanPanel;

    public AdminDashboardFrame(User user) {
        initComponents();
        setLocationRelativeTo(null);
        lblNama.setText("The Village");
        lblRole.setText(user.getNamaRole());
        setupPanel();
        initCustomLogic();
    }

    private void setupPanel() {
        cardLayout = new CardLayout();
        panelContent.setLayout(cardLayout);
        overviewPanel = new OverviewPanel();
        eventPanel = new EventPanel();
        tiketPanel = new TiketPanel();
        produkPanel = new ProdukPanel();
        pengelolaPanel = new PengelolaPanel();
        transaksiPanel = new TransaksiPanel();
        historyPanel = new TransactionHistoryPanel();
        verifikasiPanel = new VerifikasiPanel();
        laporanPanel = new LaporanPanel();
        panelContent.add(overviewPanel, "overview");
        panelContent.add(eventPanel, "event");
        panelContent.add(tiketPanel, "tiket");
        panelContent.add(produkPanel, "produk");
        panelContent.add(pengelolaPanel, "pengelola");
        panelContent.add(transaksiPanel, "payment");
        panelContent.add(historyPanel, "history");
        panelContent.add(verifikasiPanel, "verifikasi");
        panelContent.add(laporanPanel, "laporan");
        showPage("overview");
    }

    public void showPage(String page) {
        cardLayout.show(panelContent, page);
    }

    public void setAdminMode(boolean value) {
        btnMenuVerifikasi.setEnabled(value);
    }

    public OverviewPanel getOverviewPanel() {
        return overviewPanel;
    }

    public EventPanel getEventPanel() {
        return eventPanel;
    }

    public TiketPanel getTiketPanel() {
        return tiketPanel;
    }

    public ProdukPanel getProdukPanel() {
        return produkPanel;
    }

    public PengelolaPanel getPengelolaPanel() {
        return pengelolaPanel;
    }

    public TransaksiPanel getTransaksiPanel() {
        return transaksiPanel;
    }

    public TransactionHistoryPanel getHistoryPanel() {
        return historyPanel;
    }

    public VerifikasiPanel getVerifikasiPanel() {
        return verifikasiPanel;
    }

    public LaporanPanel getLaporanPanel() {
        return laporanPanel;
    }

    public void addMenuOverviewListener(ActionListener l) {
        btnMenuOverview.addActionListener(l);
    }

    public void addMenuEventListener(ActionListener l) {
        btnMenuEvent.addActionListener(l);
    }

    public void addMenuTiketListener(ActionListener l) {
        btnMenuTiket.addActionListener(l);
    }

    public void addMenuProdukListener(ActionListener l) {
        btnMenuProduk.addActionListener(l);
    }

    public void addMenuPengelolaListener(ActionListener l) {
        btnMenuPengelola.addActionListener(l);
    }

    public void addMenuPaymentListener(ActionListener l) {
        btnMenuPayment.addActionListener(l);
    }

    public void addMenuHistoryListener(ActionListener l) {
        btnMenuHistory.addActionListener(l);
    }

    public void addMenuVerifikasiListener(ActionListener l) {
        btnMenuVerifikasi.addActionListener(l);
    }

    public void addMenuLaporanListener(ActionListener l) {
        btnMenuLaporan.addActionListener(l);
    }

    public void addLogoutListener(ActionListener l) {
        btnLogout.addActionListener(l);
    }

    private void initCustomLogic() {
        TheVillageStyle.applyFrame(this, "The Village PBO - Dashboard", 1110, 760);
        TheVillageStyle.styleSidePanel(panelSidebar);
        panelContent.setBackground(TheVillageStyle.COLOR_BACKGROUND);
        TheVillageStyle.styleTitle(lblNama, 20);
        lblRole.setFont(TheVillageStyle.FONT_BODY_BOLD);
        lblRole.setForeground(TheVillageStyle.COLOR_ACCENT);
        lblAvatar.setBackground(new java.awt.Color(220, 220, 220));
        TheVillageStyle.stylePrimaryButton(btnAccess);
        TheVillageStyle.styleMenuButton(btnMenuOverview);
        TheVillageStyle.styleMenuButton(btnMenuEvent);
        TheVillageStyle.styleMenuButton(btnMenuTiket);
        TheVillageStyle.styleMenuButton(btnMenuProduk);
        TheVillageStyle.styleMenuButton(btnMenuPengelola);
        TheVillageStyle.styleMenuButton(btnMenuPayment);
        TheVillageStyle.styleMenuButton(btnMenuHistory);
        TheVillageStyle.styleMenuButton(btnMenuVerifikasi);
        TheVillageStyle.styleMenuButton(btnMenuLaporan);
        TheVillageStyle.styleAccentButton(btnLogout);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelSidebar = new javax.swing.JPanel();
        lblAvatar = new javax.swing.JLabel();
        lblNama = new javax.swing.JLabel();
        lblRole = new javax.swing.JLabel();
        btnAccess = new javax.swing.JButton();
        btnMenuOverview = new javax.swing.JButton();
        btnMenuEvent = new javax.swing.JButton();
        btnMenuTiket = new javax.swing.JButton();
        btnMenuProduk = new javax.swing.JButton();
        btnMenuPengelola = new javax.swing.JButton();
        btnMenuPayment = new javax.swing.JButton();
        btnMenuHistory = new javax.swing.JButton();
        btnMenuVerifikasi = new javax.swing.JButton();
        btnMenuLaporan = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        panelContent = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("The Village Dashboard");
        getContentPane().setLayout(null);

        panelSidebar.setBackground(new java.awt.Color(249, 239, 221));
        panelSidebar.setLayout(null);
        panelSidebar.add(lblAvatar);
        lblAvatar.setBounds(30, 60, 48, 48);

        lblNama.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        lblNama.setForeground(new java.awt.Color(72, 42, 22));
        lblNama.setText("The Village");
        panelSidebar.add(lblNama);
        lblNama.setBounds(90, 62, 120, 25);

        lblRole.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        lblRole.setForeground(new java.awt.Color(199, 103, 25));
        lblRole.setText("Admin");
        panelSidebar.add(lblRole);
        lblRole.setBounds(90, 90, 130, 20);

        btnAccess.setBackground(new java.awt.Color(72, 42, 22));
        btnAccess.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnAccess.setForeground(new java.awt.Color(255, 255, 255));
        btnAccess.setText("Akses/role: OWNER");
        panelSidebar.add(btnAccess);
        btnAccess.setBounds(28, 145, 180, 40);

        btnMenuOverview.setText("Overview");
        panelSidebar.add(btnMenuOverview);
        btnMenuOverview.setBounds(28, 225, 180, 35);

        btnMenuEvent.setText("Event");
        panelSidebar.add(btnMenuEvent);
        btnMenuEvent.setBounds(28, 265, 180, 35);

        btnMenuTiket.setText("Tiket");
        panelSidebar.add(btnMenuTiket);
        btnMenuTiket.setBounds(28, 305, 180, 35);

        btnMenuProduk.setText("Produk");
        panelSidebar.add(btnMenuProduk);
        btnMenuProduk.setBounds(28, 345, 180, 35);

        btnMenuPengelola.setText("Tim Pengelola");
        panelSidebar.add(btnMenuPengelola);
        btnMenuPengelola.setBounds(28, 385, 180, 35);

        btnMenuPayment.setText("Payment");
        panelSidebar.add(btnMenuPayment);
        btnMenuPayment.setBounds(28, 425, 180, 35);

        btnMenuHistory.setText("Transaction History");
        panelSidebar.add(btnMenuHistory);
        btnMenuHistory.setBounds(28, 465, 180, 35);

        btnMenuVerifikasi.setText("Verifikasi");
        panelSidebar.add(btnMenuVerifikasi);
        btnMenuVerifikasi.setBounds(28, 505, 180, 35);

        btnMenuLaporan.setText("Laporan");
        panelSidebar.add(btnMenuLaporan);
        btnMenuLaporan.setBounds(28, 545, 180, 35);

        btnLogout.setBackground(new java.awt.Color(199, 103, 25));
        btnLogout.setFont(new java.awt.Font("Dialog", 1, 12)); // NOI18N
        btnLogout.setForeground(new java.awt.Color(255, 255, 255));
        btnLogout.setText("Logout");
        panelSidebar.add(btnLogout);
        btnLogout.setBounds(28, 640, 180, 40);

        getContentPane().add(panelSidebar);
        panelSidebar.setBounds(0, 0, 240, 720);

        panelContent.setLayout(null);
        getContentPane().add(panelContent);
        panelContent.setBounds(240, 0, 870, 720);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                com.thevillage.model.User user = new com.thevillage.model.User();
                user.setNamaAwal("Admin");
                user.setNamaAkhir("Demo");
                user.setNamaRole("OWNER");
                new AdminDashboardFrame(user).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAccess;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnMenuEvent;
    private javax.swing.JButton btnMenuHistory;
    private javax.swing.JButton btnMenuLaporan;
    private javax.swing.JButton btnMenuOverview;
    private javax.swing.JButton btnMenuPayment;
    private javax.swing.JButton btnMenuPengelola;
    private javax.swing.JButton btnMenuProduk;
    private javax.swing.JButton btnMenuTiket;
    private javax.swing.JButton btnMenuVerifikasi;
    private javax.swing.JLabel lblAvatar;
    private javax.swing.JLabel lblNama;
    private javax.swing.JLabel lblRole;
    private javax.swing.JPanel panelContent;
    private javax.swing.JPanel panelSidebar;
    // End of variables declaration//GEN-END:variables
}
