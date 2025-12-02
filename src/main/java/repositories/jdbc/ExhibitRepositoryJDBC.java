package repositories.jdbc;

import models.Exhibit;
import repositories.RepositoryInterface;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ExhibitRepositoryJDBC implements RepositoryInterface<Exhibit> {

    @Override
    public Exhibit getById(Integer id) {
        String sql = "SELECT * FROM exhibit WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Integer hallId = rs.getObject("hall_id") != null ? rs.getInt("hall_id") : null;
                return new Exhibit(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getString("creation_period"),
                        rs.getString("author"),
                        hallId
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении экспоната по id: " + id, e);
        }
        return null;
    }

    @Override
    public ArrayList<Exhibit> getAll() {
        ArrayList<Exhibit> exhibits = new ArrayList<>();
        String sql = "SELECT * FROM exhibit";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Integer hallId = rs.getObject("hall_id") != null ? rs.getInt("hall_id") : null;
                exhibits.add(new Exhibit(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getString("creation_period"),
                        rs.getString("author"),
                        hallId
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении всех экспонатов", e);
        }
        return exhibits;
    }

    @Override
    public void create(Exhibit exhibit) {
        String sql = "INSERT INTO exhibit (id, name, description, creation_period, author, hall_id) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, exhibit.getId());
            ps.setString(2, exhibit.getName());
            ps.setString(3, exhibit.getDescription());
            ps.setString(4, exhibit.getCreationPeriod());
            ps.setString(5, exhibit.getAuthor());
            if (exhibit.getHallId() != null) {
                ps.setInt(6, exhibit.getHallId());
            } else {
                throw new IllegalArgumentException("hall_id является обязательным полем");
            }
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    @Override
    public void update(Exhibit exhibit) {
        String sql = "UPDATE exhibit SET name = ?, description = ?, creation_period = ?, author = ?, hall_id = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, exhibit.getName());
            ps.setString(2, exhibit.getDescription());
            ps.setString(3, exhibit.getCreationPeriod());
            ps.setString(4, exhibit.getAuthor());
            if (exhibit.getHallId() == null) {
                throw new IllegalArgumentException("hall_id является обязательным полем для обновления");
            }
            ps.setInt(5, exhibit.getHallId());
            ps.setInt(6, exhibit.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    @Override
    public void delete(Integer id) {
        String checkSql = "SELECT COUNT(*) FROM exhibit_participation WHERE exhibit_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement checkPs = conn.prepareStatement(checkSql)) {
            checkPs.setInt(1, id);
            ResultSet rs = checkPs.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                throw new IllegalStateException("Нельзя удалить экспонат: он участвует в выставках");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при проверке связей экспоната", e);
        }

        String deleteSql = "DELETE FROM exhibit WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(deleteSql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при удалении экспоната", e);
        }
    }
}

