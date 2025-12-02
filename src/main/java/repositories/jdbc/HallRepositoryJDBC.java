package repositories.jdbc;

import models.Hall;
import repositories.RepositoryInterface;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class HallRepositoryJDBC implements RepositoryInterface<Hall> {

    @Override
    public Hall getById(Integer id) {
        String sql = "SELECT * FROM hall WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Hall(
                        rs.getInt("id"),
                        rs.getString("number"),
                        rs.getString("name"),
                        rs.getString("type"),
                        rs.getString("description")
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении зала по id: " + id, e);
        }
        return null;
    }

    @Override
    public ArrayList<Hall> getAll() {
        ArrayList<Hall> halls = new ArrayList<>();
        String sql = "SELECT * FROM hall";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                halls.add(new Hall(
                        rs.getInt("id"),
                        rs.getString("number"),
                        rs.getString("name"),
                        rs.getString("type"),
                        rs.getString("description")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении всех залов", e);
        }
        return halls;
    }

    @Override
    public void create(Hall hall) {
        String sql = "INSERT INTO hall (id, number, name, type, description) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, hall.getId());
            ps.setString(2, hall.getNumber());
            ps.setString(3, hall.getName());
            ps.setString(4, hall.getType());
            ps.setString(5, hall.getDescription());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    @Override
    public void update(Hall hall) {
        String sql = "UPDATE hall SET number = ?, name = ?, type = ?, description = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, hall.getNumber());
            ps.setString(2, hall.getName());
            ps.setString(3, hall.getType());
            ps.setString(4, hall.getDescription());
            ps.setInt(5, hall.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    @Override
    public void delete(Integer id) {
        String sql = "DELETE FROM hall WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }
}


