package com.simako.dao;

import com.simako.config.DatabaseConnection;
import com.simako.model.Divisi;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DivisiDAO implements DAO<Divisi> {

    Connection connection;

    public DivisiDAO() {
        connection = DatabaseConnection.getInstance().getConnection();
    }

    @Override
    public void insert(Divisi divisi) {
        String query = "INSERT INTO divisi (nama_divisi) VALUES (?)";
        try (PreparedStatement pst = connection.prepareStatement(query)) {
            pst.setString(1, divisi.getNamaDivisi());
            pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(Divisi divisi) {
        String query = "UPDATE divisi SET nama_divisi=? WHERE id=?";
        try (PreparedStatement pst = connection.prepareStatement(query)) {
            pst.setString(1, divisi.getNamaDivisi());
            pst.setInt(2, divisi.getId());
            pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        String query = "DELETE FROM divisi WHERE id=?";
        try (PreparedStatement pst = connection.prepareStatement(query)) {
            pst.setInt(1, id);
            pst.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Divisi getById(int id) {
        Divisi divisi = null;
        String query = "SELECT * FROM divisi WHERE id=?";
        try (PreparedStatement pst = connection.prepareStatement(query)) {
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                divisi = new Divisi(rs.getInt("id"), rs.getString("nama_divisi"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return divisi;
    }

    @Override
    public List<Divisi> getAll() {
        List<Divisi> list = new ArrayList<>();
        String query = "SELECT * FROM divisi";
        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(query)) {
            while (rs.next()) {
                list.add(new Divisi(rs.getInt("id"), rs.getString("nama_divisi")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}
