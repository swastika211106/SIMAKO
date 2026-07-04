package com.simako.model;

public class Jabatan {
    private int id;
    private String namaJabatan;

    public Jabatan() {}

    public Jabatan(int id, String namaJabatan) {
        this.id = id;
        this.namaJabatan = namaJabatan;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getNamaJabatan() { return namaJabatan; }
    public void setNamaJabatan(String namaJabatan) { this.namaJabatan = namaJabatan; }

    @Override
    public String toString() {
        return namaJabatan;
    }
}
