package repository.impl;

import Model.User;
import repository.UserRepository;

import java.util.*;
import java.sql.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.List;
import java.util.ArrayList;
import java.util.Optional;

import Model.User;


public class UserRepositoryImpl implements UserRepository {

    /*private Map<Long, User> users = new HashMap<>();
//HashMap pour simuler une base de données en mémoire
//Ajoute ou remplace un utilisateur,Simule un INSERT ou UPDATE
    @Override
    public void save(User user) {
        users.put(user.getId(), user);
    }

    //Si l’id n’existe pas → null,Optional.ofNullable évite les erreurs
    @Override
    public Optional<User> findById(Long id) {
        return Optional.ofNullable(users.get(id));
    }

    //On retourne une copie,Pas la Map originale
    @Override
    public List<User> findAll() {
        return new ArrayList<>(users.values());
    }

    //Supprime par clé
    @Override
    public void delete(Long id) {
        users.remove(id);
    }*/

    private Connection connection;

    public UserRepositoryImpl() {
        try {
            connection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/user_db",
                "root",
                ""
            );
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void save(User user) {
        String sql = "INSERT INTO users (name, email) VALUES (?, ?)";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, user.getName());
            stmt.setString(2, user.getEmail());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Optional<User> findById(Long id) {
        String sql = "SELECT * FROM users WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                User user = new User(
                    rs.getString("name"),
                    rs.getString("email")
                );

                return Optional.of(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return Optional.empty();
    }

    @Override
    public List<User> findAll() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users";

        try (Statement stmt = connection.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                users.add(new User(
                    rs.getString("name"),
                    rs.getString("email")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return users;
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM users WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
