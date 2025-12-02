package repositories.jdbc;

import models.ExhibitParticipation;
import repositories.RepositoryInterface;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ExhibitParticipationRepositoryJDBC implements RepositoryInterface<ExhibitParticipation> {

    @Override
    public ExhibitParticipation getById(Integer id) {
        String sql = "SELECT * FROM exhibit_participation WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new ExhibitParticipation(
                        rs.getInt("id"),
                        rs.getInt("exhibit_id"),
                        rs.getInt("exhibition_id")
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении участия экспоната по id: " + id, e);
        }
        return null;
    }

    @Override
    public ArrayList<ExhibitParticipation> getAll() {
        ArrayList<ExhibitParticipation> participations = new ArrayList<>();
        String sql = "SELECT * FROM exhibit_participation";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                participations.add(new ExhibitParticipation(
                        rs.getInt("id"),
                        rs.getInt("exhibit_id"),
                        rs.getInt("exhibition_id")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении всех участий экспонатов", e);
        }
        return participations;
    }

    @Override
    public void create(ExhibitParticipation participation) {
        String sql = "INSERT INTO exhibit_participation (id, exhibit_id, exhibition_id) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, participation.getId());
            ps.setInt(2, participation.getExhibitId());
            ps.setInt(3, participation.getExhibitionId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    @Override
    public void update(ExhibitParticipation participation) {
        String sql = "UPDATE exhibit_participation SET exhibit_id = ?, exhibition_id = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, participation.getExhibitId());
            ps.setInt(2, participation.getExhibitionId());
            ps.setInt(3, participation.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    @Override
    public void delete(Integer id) {
        String sql = "DELETE FROM exhibit_participation WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }
}


