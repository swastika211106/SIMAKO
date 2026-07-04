package com.simako.model;

public class Anggota {
    private int id;
    private String nama;
    private String nim;
    private String programStudi;
    private String angkatan;
    private int divisiId;
    private int jabatanId;
    private String jenisKelamin;
    private String noHp;
    private String email;
    private String alamat;
    private String statusKeanggotaan;
    private String foto;

    // Relasi untuk kemudahan tampilan GUI (opsional, tapi disarankan)
    private Divisi divisi;
    private Jabatan jabatan;

    public Anggota() {}

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public String getNim() { return nim; }
    public void setNim(String nim) { this.nim = nim; }

    public String getProgramStudi() { return programStudi; }
    public void setProgramStudi(String programStudi) { this.programStudi = programStudi; }

    public String getAngkatan() { return angkatan; }
    public void setAngkatan(String angkatan) { this.angkatan = angkatan; }

    public int getDivisiId() { return divisiId; }
    public void setDivisiId(int divisiId) { this.divisiId = divisiId; }

    public int getJabatanId() { return jabatanId; }
    public void setJabatanId(int jabatanId) { this.jabatanId = jabatanId; }

    public String getJenisKelamin() { return jenisKelamin; }
    public void setJenisKelamin(String jenisKelamin) { this.jenisKelamin = jenisKelamin; }

    public String getNoHp() { return noHp; }
    public void setNoHp(String noHp) { this.noHp = noHp; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }

    public String getStatusKeanggotaan() { return statusKeanggotaan; }
    public void setStatusKeanggotaan(String statusKeanggotaan) { this.statusKeanggotaan = statusKeanggotaan; }

    public String getFoto() { return foto; }
    public void setFoto(String foto) { this.foto = foto; }

    public Divisi getDivisi() { return divisi; }
    public void setDivisi(Divisi divisi) { this.divisi = divisi; }

    public Jabatan getJabatan() { return jabatan; }
    public void setJabatan(Jabatan jabatan) { this.jabatan = jabatan; }
}
