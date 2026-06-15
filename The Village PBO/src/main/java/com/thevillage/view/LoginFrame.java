package com.thevillage.view;

import java.awt.event.ActionListener;

public class LoginFrame extends javax.swing.JFrame {
    public LoginFrame() {
        initComponents();
        initCustomLogic();
        setLocationRelativeTo(null);
    }

    public String getEmail() { return txtEmail.getText(); }
    public String getPassword() { return new String(txtPassword.getPassword()); }
    public void addLoginListener(ActionListener listener) { btnLogin.addActionListener(listener); }
    public void addRegisterListener(ActionListener listener) { btnRegister.addActionListener(listener); }
    public void addRoleChoiceListener(ActionListener listener) { btnRole.addActionListener(listener); }


private void initCustomLogic() {
    TheVillageStyle.applyAuthFrame(this, "The Village PBO - Login");
    TheVillageStyle.styleTitle(lblTitle, 32);
    TheVillageStyle.styleTitle(lblLogo, 54);
    TheVillageStyle.styleSubtitle(lblSub);
    TheVillageStyle.styleCard(cardPanel);
    TheVillageStyle.styleField(txtEmail);
    TheVillageStyle.styleField(txtPassword);
    TheVillageStyle.stylePrimaryButton(btnLogin);
    TheVillageStyle.styleSecondaryButton(btnRegister);
    TheVillageStyle.styleSecondaryButton(btnRole);
    chkRemember.setBackground(TheVillageStyle.COLOR_CARD);
    lblEmail.setFont(TheVillageStyle.FONT_BODY_BOLD);
    lblPassword.setFont(TheVillageStyle.FONT_BODY_BOLD);
    lblBelum.setFont(TheVillageStyle.FONT_BODY);
    lblBelum.setForeground(TheVillageStyle.COLOR_MUTED);
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lblLogo = new javax.swing.JLabel();
        lblTitle = new javax.swing.JLabel();
        lblSub = new javax.swing.JLabel();
        cardPanel = new javax.swing.JPanel();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        chkRemember = new javax.swing.JCheckBox();
        btnLogin = new javax.swing.JButton();
        lblBelum = new javax.swing.JLabel();
        btnRegister = new javax.swing.JButton();
        btnRole = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("LoginPage");
        getContentPane().setLayout(null);
        getContentPane().setBackground(new java.awt.Color(249, 239, 221));

        lblLogo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblLogo.setText("⌂");
        lblLogo.setFont(new java.awt.Font("Dialog", 1, 54));
        lblLogo.setForeground(new java.awt.Color(96, 57, 29));
        getContentPane().add(lblLogo);
        lblLogo.setBounds(0, 20, 900, 60);

        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("The Village");
        lblTitle.setFont(new java.awt.Font("Dialog", 1, 32));
        lblTitle.setForeground(new java.awt.Color(96, 57, 29));
        getContentPane().add(lblTitle);
        lblTitle.setBounds(0, 78, 900, 40);

        lblSub.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSub.setText("Selamat datang kembali");
        lblSub.setFont(new java.awt.Font("Dialog", 1, 22));
        getContentPane().add(lblSub);
        lblSub.setBounds(0, 120, 900, 30);

        cardPanel.setLayout(null);
        cardPanel.setBackground(new java.awt.Color(255, 252, 247));
        cardPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 199, 165)));
        getContentPane().add(cardPanel);
        cardPanel.setBounds(300, 170, 300, 300);

        lblEmail.setText("Email");
        cardPanel.add(lblEmail);
        lblEmail.setBounds(25, 20, 100, 20);

        txtEmail.setText("admin@village.test");
        cardPanel.add(txtEmail);
        txtEmail.setBounds(25, 45, 250, 30);

        lblPassword.setText("Password");
        cardPanel.add(lblPassword);
        lblPassword.setBounds(25, 85, 100, 20);

        txtPassword.setText("12345");
        cardPanel.add(txtPassword);
        txtPassword.setBounds(25, 110, 250, 30);

        chkRemember.setText("Ingat Saya");
        chkRemember.setBackground(new java.awt.Color(255, 252, 247));
        cardPanel.add(chkRemember);
        chkRemember.setBounds(25, 150, 120, 25);

        btnLogin.setText("Masuk");
        btnLogin.setBackground(new java.awt.Color(160, 93, 45));
        btnLogin.setForeground(java.awt.Color.WHITE);
        cardPanel.add(btnLogin);
        btnLogin.setBounds(25, 185, 250, 35);

        lblBelum.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblBelum.setText("Belum punya akun?");
        cardPanel.add(lblBelum);
        lblBelum.setBounds(25, 230, 250, 20);

        btnRegister.setText("Daftar sekarang");
        cardPanel.add(btnRegister);
        btnRegister.setBounds(25, 255, 120, 30);

        btnRole.setText("Pilih peran");
        cardPanel.add(btnRole);
        btnRole.setBounds(155, 255, 120, 30);

        setSize(new java.awt.Dimension(900, 560));
    }// </editor-fold>//GEN-END:initComponents


    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LoginFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogin;
    private javax.swing.JButton btnRegister;
    private javax.swing.JButton btnRole;
    private javax.swing.JPanel cardPanel;
    private javax.swing.JCheckBox chkRemember;
    private javax.swing.JLabel lblBelum;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblSub;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JPasswordField txtPassword;
    // End of variables declaration//GEN-END:variables
}
