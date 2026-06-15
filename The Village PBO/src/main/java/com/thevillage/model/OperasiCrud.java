package com.thevillage.model;

import java.util.ArrayList;

public interface OperasiCrud<T> {
    void tambah(T data) throws Exception;
    void ubah(T data) throws Exception;
    void hapus(int id) throws Exception;
    ArrayList<T> tampil() throws Exception;
}
