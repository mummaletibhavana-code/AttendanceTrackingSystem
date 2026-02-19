package com.codegnan.web.dao;

import java.sql.*;
import java.util.*;

import com.codegnan.web.connection.DbConnection;
import com.codegnan.web.model.Attend;

public class AttendDaoImpl implements AttendDao {

    // SAVE
    @Override
    public void save(Attend attend) {

        String sql = "INSERT INTO mystudent(name, attendance) VALUES (?, ?)";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, attend.getName());
            ps.setInt(2, attend.getAttendance());

            ps.executeUpdate();

            System.out.println("Saved: " + attend.getName());

        } catch (Exception e) {
            System.out.println("Save Error: " + e.getMessage());
        }
    }

    // FETCH ALL
    @Override
    public List<Attend> findAll() {

        List<Attend> list = new ArrayList<>();

        String sql = "SELECT * FROM mystudent";

        try (Connection con = DbConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                list.add(new Attend(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("attendance")
                ));
            }

        } catch (Exception e) {
            System.out.println("Fetch Error: " + e.getMessage());
        }

        return list;
    }

    // FIND BY ID
    @Override
    public Attend findById(int id) {

        String sql = "SELECT * FROM mystudent WHERE id=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new Attend(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getInt("attendance")
                );
            }

        } catch (Exception e) {
            System.out.println("Find Error: " + e.getMessage());
        }

        return null;
    }

    // UPDATE
    @Override
    public void update(Attend attend) {

        String sql = "UPDATE mystudent SET name=?, attendance=? WHERE id=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, attend.getName());
            ps.setInt(2, attend.getAttendance());
            ps.setInt(3, attend.getId());

            ps.executeUpdate();

            System.out.println("Updated: " + attend.getName());

        } catch (Exception e) {
            System.out.println("Update Error: " + e.getMessage());
        }
    }

    // DELETE
    @Override
    public void deleteById(int id) {

        String sql = "DELETE FROM mystudent WHERE id=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Deleted ID: " + id);

        } catch (Exception e) {
            System.out.println("Delete Error: " + e.getMessage());
        }
    }
}
