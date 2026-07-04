package com.simako.dao;

import com.simako.config.DatabaseConnection;
import com.simako.model.Jabatan;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JabatanDAO implements DAO<Jabatan> {

    Connection connection;

    public JabatanDAO() {
        connection = DatabaseConnection.getInstance().getConnection();
    }

    @Override
    public void insert(Jabatan jabatan) {
        String query = "INSERT INTO jabatan (nama_jabatan) VALUES (?)";
        try (PreparedStatement pst = connection.prepareStatement(query)) {
            pst.setString(1, jabatan.getNamaJabatan());
            pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(Jabatan jabatan) {
        String query = "UPDATE jabatan SET nama_jabatan=? WHERE id=?";
        try (PreparedStatement pst = connection.prepareStatement(query)) {
            pst.setString(1, jabatan.getNamaJabatan());
            pst.setInt(2, jabatan.getId());
            pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        String query = "DELETE FROM jabatan WHERE id=?";
        try (PreparedStatement pst = connection.prepareStatement(query)) {
            pst.setInt(1, id);
            pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Jabatan getById(int id) {
        Jabatan jabatan = null;
        String query = "SELECT * FROM jabatan WHERE id=?";
        try (PreparedStatement pst = connection.prepareStatement(query)) {
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                jabatan = new Jabatan(rs.getInt("id"), rs.getString("nama_jabatan"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return jabatan;
    }

    @Override
    public List<Jabatan> getAll() {
        List<Jabatan> list = new ArrayList<>();
        String query = "SELECT * FROM jabatan";
        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(query)) {
            while (rs.next()) {
                list.add(new Jabatan(rs.getInt("id"), rs.getString("nama_jabatan")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
