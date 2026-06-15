package com.thevillage;

import com.thevillage.controller.LoginController;
import com.thevillage.view.LoginFrame;

public class Main {

    public static void main(String[] args) {
        LoginFrame frame = new LoginFrame();
        new LoginController(frame);
        frame.setVisible(true);
    }

}
