package mvcExample.database;

import java.sql.*;
import java.util.*;

import mvcExample.model.*;

public class SqlRepository implements Repository {

    private final Connection connection;

    public SqlRepository(Connection connection) {
        this.connection = connection;
    }

    @Override
    public Ticket create(Ticket ticket) {
        String sql = "INSERT INTO tickets (description, state) VALUES (?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, ticket.getTexte());
            statement.setString(2, ticket.getState().name().toUpperCase(Locale.ROOT));
            statement.executeUpdate();

            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    return new Ticket(keys.getInt(1), ticket.getTexte(), ticket.getState());
                }
            }

            throw new SQLException("Identifiant du ticket non retourne.");

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la creation du ticket.", e);
        }
    }

    @Override
    public List<Ticket> findAll() {
        List<Ticket> tickets = new ArrayList<>();
        String sql = "SELECT id, description, state FROM tickets ORDER BY id";

        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                tickets.add(readTicket(result));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la lecture des tickets.", e);
        }

        return tickets;
    }

    @Override
    public Optional<Ticket> findById(int id) {
        String sql = "SELECT id, description, state FROM tickets WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);

            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return Optional.of(readTicket(result));
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche du ticket.", e);
        }

        return Optional.empty();
    }

    @Override
    public void update(Ticket ticket) {
        String sql = "UPDATE tickets SET description = ?, state = ? WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, ticket.getTexte());
            statement.setString(2, ticket.getState().name().toUpperCase(Locale.ROOT));
            statement.setInt(3, ticket.getId());
            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la mise a jour du ticket.", e);
        }
    }

    private Ticket readTicket(ResultSet result) throws SQLException {
        int id = result.getInt("id");
        String description = result.getString("description");
        String stateCode = result.getString("state");
        TicketState state;

        if (stateCode.equals("SUBMITTED")) {
            state = new SubmittedState();
        } else if (stateCode.equals("PROCESSED")) {
            state = new ProcessedState();
        } else if (stateCode.equals("ARCHIVED")) {
            state = new ArchivedState();
        } else {
            throw new SQLException("Etat inconnu : " + stateCode);
        }

        return new Ticket(id, description, state);
    }
}
