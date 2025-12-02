package repositories.jdbc;

import models.Exhibition;
import repositories.RepositoryInterface;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ExhibitionRepositoryJDBC implements RepositoryInterface<Exhibition> {

    @Override
    public Exhibition getById(Integer id) {
        String sql = "SELECT * FROM exhibition WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                java.sql.Date startDateSql = rs.getDate("start_date");
                java.sql.Date endDateSql = rs.getDate("end_date");
                java.util.Date startDate = startDateSql != null ? new java.util.Date(startDateSql.getTime()) : null;
                java.util.Date endDate = endDateSql != null ? new java.util.Date(endDateSql.getTime()) : null;
                return new Exhibition(
                        rs.getInt("id"),
                        rs.getString("name"),
                        startDate,
                        endDate,
                        rs.getString("country"),
                        rs.getString("city"),
                        rs.getString("venue"),
                        rs.getString("responsible_person")
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении выставки по id: " + id, e);
        }
        return null;
    }

    @Override
    public ArrayList<Exhibition> getAll() {
        ArrayList<Exhibition> exhibitions = new ArrayList<>();
        String sql = "SELECT * FROM exhibition";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                java.sql.Date startDateSql = rs.getDate("start_date");
                java.sql.Date endDateSql = rs.getDate("end_date");
                java.util.Date startDate = startDateSql != null ? new java.util.Date(startDateSql.getTime()) : null;
                java.util.Date endDate = endDateSql != null ? new java.util.Date(endDateSql.getTime()) : null;
                exhibitions.add(new Exhibition(
                        rs.getInt("id"),
                        rs.getString("name"),
                        startDate,
                        endDate,
                        rs.getString("country"),
                        rs.getString("city"),
                        rs.getString("venue"),
                        rs.getString("responsible_person")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении всех выставок", e);
        }
        return exhibitions;
    }

    @Override
    public void create(Exhibition exhibition) {
        String sql = "INSERT INTO exhibition (id, name, start_date, end_date, country, city, venue, responsible_person) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, exhibition.getId());
            ps.setString(2, exhibition.getName());
            if (exhibition.getStartDate() != null) {
                ps.setDate(3, new Date(exhibition.getStartDate().getTime()));
            } else {
                ps.setNull(3, java.sql.Types.DATE);
            }
            if (exhibition.getEndDate() != null) {
                ps.setDate(4, new Date(exhibition.getEndDate().getTime()));
            } else {
                ps.setNull(4, java.sql.Types.DATE);
            }
            ps.setString(5, exhibition.getCountry());
            ps.setString(6, exhibition.getCity());
            ps.setString(7, exhibition.getVenue());
            ps.setString(8, exhibition.getResponsible());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    @Override
    public void update(Exhibition exhibition) {
        String sql = "UPDATE exhibition SET name = ?, start_date = ?, end_date = ?, country = ?, city = ?, venue = ?, responsible_person = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, exhibition.getName());
            if (exhibition.getStartDate() != null) {
                ps.setDate(2, new Date(exhibition.getStartDate().getTime()));
            } else {
                ps.setNull(2, java.sql.Types.DATE);
            }
            if (exhibition.getEndDate() != null) {
                ps.setDate(3, new Date(exhibition.getEndDate().getTime()));
            } else {
                ps.setNull(3, java.sql.Types.DATE);
            }
            ps.setString(4, exhibition.getCountry());
            ps.setString(5, exhibition.getCity());
            ps.setString(6, exhibition.getVenue());
            ps.setString(7, exhibition.getResponsible());
            ps.setInt(8, exhibition.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    @Override
    public void delete(Integer id) {
        String checkSql = "SELECT COUNT(*) FROM exhibit_participation WHERE exhibition_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement checkPs = conn.prepareStatement(checkSql)) {
            checkPs.setInt(1, id);
            ResultSet rs = checkPs.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                throw new IllegalStateException("Нельзя удалить выставку: к ней привязаны участия экспонатов");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при проверке связей выставки", e);
        }
        String deleteSql = "DELETE FROM exhibition WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(deleteSql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при удалении выставки", e);
        }
    }
}

