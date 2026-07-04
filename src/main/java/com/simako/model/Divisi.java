package com.simako.model;

public class Divisi {
    private int id;
    private String namaDivisi;

    public Divisi() {}

    public Divisi(int id, String namaDivisi) {
        this.id = id;
        this.namaDivisi = namaDivisi;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNamaDivisi() { return namaDivisi; }
    public void setNamaDivisi(String namaDivisi) { this.namaDivisi = namaDivisi; }

    @Override
    public String toString() {
        return namaDivisi;
    }
}
