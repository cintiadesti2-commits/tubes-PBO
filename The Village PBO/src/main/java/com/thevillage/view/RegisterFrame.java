package com.thevillage.view;

import java.awt.event.ActionListener;

public class RegisterFrame extends javax.swing.JFrame {
    public RegisterFrame() {
        initComponents();
        initCustomLogic();
        setLocationRelativeTo(null);
    }

    public RegisterFrame(int roleId) {
        initComponents();
        initCustomLogic();
        setLocationRelativeTo(null);
        if (roleId == 2) cbRole.setSelectedItem("PENYELENGGARA");
        else cbRole.setSelectedItem("PESERTA");
    }

    public String getUsername() { return txtUsername.getText(); }
    public String getEmail() { return txtEmail.getText(); }
    public String getPassword() { return new String(txtPassword.getPassword()); }
    public String getRePassword() { return new String(txtRePassword.getPassword()); }
    public int getRoleId() { return cbRole.getSelectedItem().toString().equals("PENYELENGGARA") ? 2 : 1; }
    public void addRegisterListener(ActionListener l) { btnRegister.addActionListener(l); }
    public void addLoginListener(ActionListener l) { btnLogin.addActionListener(l); }


private void initCustomLogic() {
    TheVillageStyle.applyAuthFrame(this, "The Village PBO - Register");
    TheVillageStyle.styleTitle(lblTitle, 34);
    TheVillageStyle.styleSubtitle(lblSub);
    TheVillageStyle.styleCard(cardPanel);
    TheVillageStyle.styleField(txtUsername);
    TheVillageStyle.styleField(txtEmail);
    TheVillageStyle.styleField(txtPassword);
    TheVillageStyle.styleField(txtRePassword);
    TheVillageStyle.styleCombo(cbRole);
    TheVillageStyle.styleAccentButton(btnRegister);
    TheVillageStyle.styleSecondaryButton(btnLogin);
    lblUsername.setFont(TheVillageStyle.FONT_BODY_BOLD);
    lblEmail.setFont(TheVillageStyle.FONT_BODY_BOLD);
    lblPassword.setFont(TheVillageStyle.FONT_BODY_BOLD);
    lblRePassword.setFont(TheVillageStyle.FONT_BODY_BOLD);
    lblRole.setFont(TheVillageStyle.FONT_BODY_BOLD);
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lblTitle = new javax.swing.JLabel();
        lblSub = new javax.swing.JLabel();
        cardPanel = new javax.swing.JPanel();
        lblUsername = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        lblRePassword = new javax.swing.JLabel();
        txtRePassword = new javax.swing.JPasswordField();
        lblRole = new javax.swing.JLabel();
        cbRole = new javax.swing.JComboBox<>();
        btnRegister = new javax.swing.JButton();
        btnLogin = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("RegisterPage");
        getContentPane().setLayout(null);
        getContentPane().setBackground(new java.awt.Color(249, 239, 221));

        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("The Village");
        lblTitle.setFont(new java.awt.Font("Dialog", 1, 34));
        lblTitle.setForeground(new java.awt.Color(96, 57, 29));
        getContentPane().add(lblTitle);
        lblTitle.setBounds(0, 35, 900, 45);

        lblSub.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSub.setText("Belum punya akun? Bisa buat disini");
        lblSub.setFont(new java.awt.Font("Dialog", 1, 20));
        getContentPane().add(lblSub);
        lblSub.setBounds(0, 85, 900, 30);

        cardPanel.setLayout(null);
        cardPanel.setBackground(new java.awt.Color(255, 252, 247));
        cardPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 199, 165)));
        getContentPane().add(cardPanel);
        cardPanel.setBounds(280, 130, 340, 410);

        lblUsername.setText("Username"); cardPanel.add(lblUsername); lblUsername.setBounds(25,20,120,20);
        cardPanel.add(txtUsername); txtUsername.setBounds(25,45,290,30);
        lblEmail.setText("Email"); cardPanel.add(lblEmail); lblEmail.setBounds(25,85,120,20);
        cardPanel.add(txtEmail); txtEmail.setBounds(25,110,290,30);
        lblPassword.setText("Password"); cardPanel.add(lblPassword); lblPassword.setBounds(25,150,120,20);
        cardPanel.add(txtPassword); txtPassword.setBounds(25,175,290,30);
        lblRePassword.setText("Re-enter Password"); cardPanel.add(lblRePassword); lblRePassword.setBounds(25,215,160,20);
        cardPanel.add(txtRePassword); txtRePassword.setBounds(25,240,290,30);
        lblRole.setText("Role"); cardPanel.add(lblRole); lblRole.setBounds(25,280,120,20);
        cbRole.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "PESERTA", "PENYELENGGARA" })); cardPanel.add(cbRole); cbRole.setBounds(25,305,290,30);
        btnRegister.setText("Daftar"); btnRegister.setBackground(new java.awt.Color(160, 93, 45)); btnRegister.setForeground(java.awt.Color.WHITE); cardPanel.add(btnRegister); btnRegister.setBounds(25,345,290,35);
        btnLogin.setText("Sudah punya akun? Masuk sekarang"); cardPanel.add(btnLogin); btnLogin.setBounds(25,385,290,25);

        setSize(new java.awt.Dimension(900, 620));
    }// </editor-fold>//GEN-END:initComponents


    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new RegisterFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnLogin;
    private javax.swing.JButton btnRegister;
    private javax.swing.JComboBox<String> cbRole;
    private javax.swing.JPanel cardPanel;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JLabel lblRePassword;
    private javax.swing.JLabel lblRole;
    private javax.swing.JLabel lblSub;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JPasswordField txtRePassword;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}
