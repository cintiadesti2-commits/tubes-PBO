package com.thevillage.view;

import java.awt.event.ActionListener;

public class RoleChoiceFrame extends javax.swing.JFrame {
    public RoleChoiceFrame() {
        initComponents();
        initCustomLogic();
        setLocationRelativeTo(null);
    }

    public void addOrganizerListener(ActionListener l) { btnOrganizer.addActionListener(l); }
    public void addPesertaListener(ActionListener l) { btnPeserta.addActionListener(l); }
    public void addBackListener(ActionListener l) { btnBack.addActionListener(l); }


private void initCustomLogic() {
    TheVillageStyle.applyAuthFrame(this, "The Village PBO - Pilih Peran");
    TheVillageStyle.styleTitle(lblTitle, 28);
    TheVillageStyle.styleSubtitle(lblSub);
    TheVillageStyle.styleCard(panelOrganizer);
    TheVillageStyle.styleCard(panelPeserta);
    TheVillageStyle.styleTitle(lblOrgTitle, 15);
    TheVillageStyle.styleTitle(lblPesertaTitle, 15);
    TheVillageStyle.styleMuted(lblOrgDesc);
    TheVillageStyle.styleMuted(lblPesertaDesc);
    TheVillageStyle.styleAccentButton(btnOrganizer);
    TheVillageStyle.styleAccentButton(btnPeserta);
    TheVillageStyle.styleSecondaryButton(btnBack);
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        lblTitle = new javax.swing.JLabel();
        lblSub = new javax.swing.JLabel();
        panelOrganizer = new javax.swing.JPanel();
        lblOrgTitle = new javax.swing.JLabel();
        lblOrgDesc = new javax.swing.JLabel();
        btnOrganizer = new javax.swing.JButton();
        panelPeserta = new javax.swing.JPanel();
        lblPesertaTitle = new javax.swing.JLabel();
        lblPesertaDesc = new javax.swing.JLabel();
        btnPeserta = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Pilih Peran");
        getContentPane().setLayout(null);
        getContentPane().setBackground(new java.awt.Color(249, 239, 221));

        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("Pilih Peran Anda");
        lblTitle.setFont(new java.awt.Font("Dialog", 1, 28));
        getContentPane().add(lblTitle); lblTitle.setBounds(0,70,760,40);
        lblSub.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSub.setText("Bergabung sebagai penyelenggara atau peserta kegiatan desa");
        getContentPane().add(lblSub); lblSub.setBounds(0,110,760,25);

        panelOrganizer.setLayout(null); panelOrganizer.setBackground(new java.awt.Color(255,248,235)); panelOrganizer.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(186,124,63))); getContentPane().add(panelOrganizer); panelOrganizer.setBounds(170,180,200,240);
        lblOrgTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER); lblOrgTitle.setText("Jadi Penyelenggara"); lblOrgTitle.setFont(new java.awt.Font("Dialog",1,15)); panelOrganizer.add(lblOrgTitle); lblOrgTitle.setBounds(10,45,180,25);
        lblOrgDesc.setHorizontalAlignment(javax.swing.SwingConstants.CENTER); lblOrgDesc.setText("Buat dan kelola event desa"); panelOrganizer.add(lblOrgDesc); lblOrgDesc.setBounds(10,90,180,25);
        btnOrganizer.setText("Mulai"); btnOrganizer.setBackground(new java.awt.Color(160,93,45)); btnOrganizer.setForeground(java.awt.Color.WHITE); panelOrganizer.add(btnOrganizer); btnOrganizer.setBounds(55,165,90,35);

        panelPeserta.setLayout(null); panelPeserta.setBackground(new java.awt.Color(255,248,235)); panelPeserta.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(186,124,63))); getContentPane().add(panelPeserta); panelPeserta.setBounds(390,180,200,240);
        lblPesertaTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER); lblPesertaTitle.setText("Jadi Peserta"); lblPesertaTitle.setFont(new java.awt.Font("Dialog",1,15)); panelPeserta.add(lblPesertaTitle); lblPesertaTitle.setBounds(10,45,180,25);
        lblPesertaDesc.setHorizontalAlignment(javax.swing.SwingConstants.CENTER); lblPesertaDesc.setText("Ikuti event desa favoritmu"); panelPeserta.add(lblPesertaDesc); lblPesertaDesc.setBounds(10,90,180,25);
        btnPeserta.setText("Mulai"); btnPeserta.setBackground(new java.awt.Color(160,93,45)); btnPeserta.setForeground(java.awt.Color.WHITE); panelPeserta.add(btnPeserta); btnPeserta.setBounds(55,165,90,35);

        btnBack.setText("Kembali ke Login"); getContentPane().add(btnBack); btnBack.setBounds(300,450,160,30);
        setSize(new java.awt.Dimension(760, 540));
    }// </editor-fold>//GEN-END:initComponents


    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new RoleChoiceFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnOrganizer;
    private javax.swing.JButton btnPeserta;
    private javax.swing.JLabel lblOrgDesc;
    private javax.swing.JLabel lblOrgTitle;
    private javax.swing.JLabel lblPesertaDesc;
    private javax.swing.JLabel lblPesertaTitle;
    private javax.swing.JLabel lblSub;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JPanel panelOrganizer;
    private javax.swing.JPanel panelPeserta;
    // End of variables declaration//GEN-END:variables
}
