package com.thevillage.controller;

import com.thevillage.view.LoginFrame;
import com.thevillage.view.RegisterFrame;
import com.thevillage.view.RoleChoiceFrame;

public class RoleChoiceController {

    private RoleChoiceFrame view;

    public RoleChoiceController(RoleChoiceFrame view) {
        this.view = view;
        this.view.addOrganizerListener(e -> bukaRegister(2));
        this.view.addPesertaListener(e -> bukaRegister(1));
        this.view.addBackListener(e -> kembaliLogin());
    }

    private void bukaRegister(int roleId) {
        RegisterFrame register = new RegisterFrame(roleId);
        new RegisterController(register);
        register.setVisible(true);
        view.dispose();
    }

    private void kembaliLogin() {
        LoginFrame login = new LoginFrame();
        new LoginController(login);
        login.setVisible(true);
        view.dispose();
    }
}
