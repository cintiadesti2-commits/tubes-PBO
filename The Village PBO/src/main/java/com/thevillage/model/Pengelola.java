package com.thevillage.model;

public class Pengelola {
    private String nama;
    private String email;
    private String roleAdmin;
    private String deskripsiRole;

    public Pengelola(String nama, String email, String roleAdmin, String deskripsiRole) {
        this.nama = nama;
        this.email = email;
        this.roleAdmin = roleAdmin;
        this.deskripsiRole = deskripsiRole;
    }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getRoleAdmin() { return roleAdmin; }
    public void setRoleAdmin(String roleAdmin) { this.roleAdmin = roleAdmin; }
    public String getDeskripsiRole() { return deskripsiRole; }
    public void setDeskripsiRole(String deskripsiRole) { this.deskripsiRole = deskripsiRole; }
}
