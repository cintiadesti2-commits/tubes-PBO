package com.thevillage.controller;

import com.thevillage.model.UserModel;
import com.thevillage.view.LoginFrame;
import com.thevillage.view.RegisterFrame;
import javax.swing.JOptionPane;

public class RegisterController {

    private RegisterFrame view;
    private UserModel model;

    public RegisterController(RegisterFrame view) {
        this.view = view;
        this.model = new UserModel();
        this.view.addRegisterListener(e -> register());
        this.view.addLoginListener(e -> kembaliLogin());
    }

    private void register() {
        try {
            if (view.getUsername().isEmpty() || view.getEmail().isEmpty() || view.getPassword().isEmpty()) {
                JOptionPane.showMessageDialog(view, "Semua data wajib diisi");
                return;
            }
            if (!view.getPassword().equals(view.getRePassword())) {
                JOptionPane.showMessageDialog(view, "Password dan re-enter password tidak sama");
                return;
            }
            model.register(view.getUsername(), view.getEmail(), view.getPassword(), view.getRoleId());
            JOptionPane.showMessageDialog(view, "Registrasi berhasil. Silakan login.");
            kembaliLogin();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, e.getMessage());
        }
    }

    private void kembaliLogin() {
        LoginFrame login = new LoginFrame();
        new LoginController(login);
        login.setVisible(true);
        view.dispose();
    }
}
