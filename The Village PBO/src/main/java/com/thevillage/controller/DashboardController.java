package com.thevillage.controller;

import com.thevillage.model.User;
import com.thevillage.view.AdminDashboardFrame;
import com.thevillage.view.LoginFrame;

public class DashboardController {

    private AdminDashboardFrame view;
    private User user;

    public DashboardController(AdminDashboardFrame view, User user) {
        this.view = view;
        this.user = user;
        new OverviewController(view.getOverviewPanel());
        new EventController(view.getEventPanel());
        new TiketController(view.getTiketPanel());
        new ProdukController(view.getProdukPanel());
        new PengelolaController(view.getPengelolaPanel());
        new TransaksiController(view.getTransaksiPanel());
        new TransactionHistoryController(view.getHistoryPanel());
        new VerifikasiController(view.getVerifikasiPanel(), view.getEventPanel());
        new LaporanController(view.getLaporanPanel());
        this.view.setAdminMode(user.getNamaRole().equals("ADMIN_BG") || user.getNamaRole().equals("ADMIN_SYSTEM"));
        pasangListener();
    }

    private void pasangListener() {
        view.addMenuOverviewListener(e -> view.showPage("overview"));
        view.addMenuEventListener(e -> view.showPage("event"));
        view.addMenuTiketListener(e -> view.showPage("tiket"));
        view.addMenuProdukListener(e -> view.showPage("produk"));
        view.addMenuPengelolaListener(e -> view.showPage("pengelola"));
        view.addMenuPaymentListener(e -> view.showPage("payment"));
        view.addMenuHistoryListener(e -> view.showPage("history"));
        view.addMenuVerifikasiListener(e -> view.showPage("verifikasi"));
        view.addMenuLaporanListener(e -> view.showPage("laporan"));
        view.addLogoutListener(e -> logout());
    }

    private void logout() {
        LoginFrame login = new LoginFrame();
        new LoginController(login);
        login.setVisible(true);
        view.dispose();
    }
}
