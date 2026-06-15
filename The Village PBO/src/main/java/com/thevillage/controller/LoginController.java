package com.thevillage.controller;

import com.thevillage.model.User;
import com.thevillage.model.UserModel;
import com.thevillage.view.AdminDashboardFrame;
import com.thevillage.view.LoginFrame;
import com.thevillage.view.RegisterFrame;
import com.thevillage.view.RoleChoiceFrame;
import javax.swing.JOptionPane;

public class LoginController {

    private LoginFrame view;
    private UserModel model;

    public LoginController(LoginFrame view) {
        this.view = view;
        this.model = new UserModel();
        this.view.addLoginListener(e -> login());
        this.view.addRegisterListener(e -> bukaRegister());
        this.view.addRoleChoiceListener(e -> bukaRoleChoice());
    }

    private void login() {
        try {
            User user = model.login(view.getEmail(), view.getPassword());
            if (user == null) {
                JOptionPane.showMessageDialog(view, "Email atau password salah");
            } else {
                AdminDashboardFrame dashboard = new AdminDashboardFrame(user);
                new DashboardController(dashboard, user);
                dashboard.setVisible(true);
                view.dispose();
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, e.getMessage());
        }
    }

    private void bukaRegister() {
        RegisterFrame frame = new RegisterFrame();
        new RegisterController(frame);
        frame.setVisible(true);
        view.dispose();
    }

    private void bukaRoleChoice() {
        RoleChoiceFrame frame = new RoleChoiceFrame();
        new RoleChoiceController(frame);
        frame.setVisible(true);
        view.dispose();
    }
}
