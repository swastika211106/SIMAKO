package com.simako.dao;

import com.simako.config.DatabaseConnection;
import com.simako.model.Anggota;
import com.simako.model.Divisi;
import com.simako.model.Jabatan;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AnggotaDAO implements DAO<Anggota> {

    Connection connection;

    public AnggotaDAO() {
        connection = DatabaseConnection.getInstance().getConnection();
    }

    @Override
    public void insert(Anggota anggota) {
        String query = "INSERT INTO anggota (nama, nim, program_studi, angkatan, divisi_id, jabatan_id, jenis_kelamin, no_hp, email, alamat, status_keanggotaan, foto) " +
                       "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pst = connection.prepareStatement(query)) {
            pst.setString(1, anggota.getNama());
            pst.setString(2, anggota.getNim());
            pst.setString(3, anggota.getProgramStudi());
            pst.setString(4, anggota.getAngkatan());
            if(anggota.getDivisiId() == 0) pst.setNull(5, Types.INTEGER); else pst.setInt(5, anggota.getDivisiId());
            if(anggota.getJabatanId() == 0) pst.setNull(6, Types.INTEGER); else pst.setInt(6, anggota.getJabatanId());
            pst.setString(7, anggota.getJenisKelamin());
            pst.setString(8, anggota.getNoHp());
            pst.setString(9, anggota.getEmail());
            pst.setString(10, anggota.getAlamat());
            pst.setString(11, anggota.getStatusKeanggotaan());
            pst.setString(12, anggota.getFoto());
            pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(Anggota anggota) {
        String query = "UPDATE anggota SET nama=?, nim=?, program_studi=?, angkatan=?, divisi_id=?, jabatan_id=?, jenis_kelamin=?, no_hp=?, email=?, alamat=?, status_keanggotaan=?, foto=? WHERE id=?";
        try (PreparedStatement pst = connection.prepareStatement(query)) {
            pst.setString(1, anggota.getNama());
            pst.setString(2, anggota.getNim());
            pst.setString(3, anggota.getProgramStudi());
            pst.setString(4, anggota.getAngkatan());
            if(anggota.getDivisiId() == 0) pst.setNull(5, Types.INTEGER); else pst.setInt(5, anggota.getDivisiId());
            if(anggota.getJabatanId() == 0) pst.setNull(6, Types.INTEGER); else pst.setInt(6, anggota.getJabatanId());
            pst.setString(7, anggota.getJenisKelamin());
            pst.setString(8, anggota.getNoHp());
            pst.setString(9, anggota.getEmail());
            pst.setString(10, anggota.getAlamat());
            pst.setString(11, anggota.getStatusKeanggotaan());
            pst.setString(12, anggota.getFoto());
            pst.setInt(13, anggota.getId());
            pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        String query = "DELETE FROM anggota WHERE id=?";
        try (PreparedStatement pst = connection.prepareStatement(query)) {
            pst.setInt(1, id);
            pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Anggota getById(int id) {
        Anggota anggota = null;
        String query = "SELECT a.*, d.nama_divisi, j.nama_jabatan " +
                       "FROM anggota a " +
                       "LEFT JOIN divisi d ON a.divisi_id = d.id " +
                       "LEFT JOIN jabatan j ON a.jabatan_id = j.id " +
                       "WHERE a.id=?";
        try (PreparedStatement pst = connection.prepareStatement(query)) {
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                anggota = mapResultSetToAnggota(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return anggota;
    }

    @Override
    public List<Anggota> getAll() {
        List<Anggota> list = new ArrayList<>();
        String query = "SELECT a.*, d.nama_divisi, j.nama_jabatan " +
                       "FROM anggota a " +
                       "LEFT JOIN divisi d ON a.divisi_id = d.id " +
                       "LEFT JOIN jabatan j ON a.jabatan_id = j.id";
        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(query)) {
            while (rs.next()) {
                list.add(mapResultSetToAnggota(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    private Anggota mapResultSetToAnggota(ResultSet rs) throws SQLException {
        Anggota a = new Anggota();
        a.setId(rs.getInt("id"));
        a.setNama(rs.getString("nama"));
        a.setNim(rs.getString("nim"));
        a.setProgramStudi(rs.getString("program_studi"));
        a.setAngkatan(rs.getString("angkatan"));
        a.setDivisiId(rs.getInt("divisi_id"));
        a.setJabatanId(rs.getInt("jabatan_id"));
        a.setJenisKelamin(rs.getString("jenis_kelamin"));
        a.setNoHp(rs.getString("no_hp"));
        a.setEmail(rs.getString("email"));
        a.setAlamat(rs.getString("alamat"));
        a.setStatusKeanggotaan(rs.getString("status_keanggotaan"));
        a.setFoto(rs.getString("foto"));

        if (a.getDivisiId() != 0) {
            a.setDivisi(new Divisi(a.getDivisiId(), rs.getString("nama_divisi")));
        }
        if (a.getJabatanId() != 0) {
            a.setJabatan(new Jabatan(a.getJabatanId(), rs.getString("nama_jabatan")));
        }
        return a;
    }
}
