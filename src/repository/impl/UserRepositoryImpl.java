package repository.impl;

import Model.User;
import repository.UserRepository;

import java.util.*;

public class UserRepositoryImpl implements UserRepository {

    private Map<Long, User> users = new HashMap<>();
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
    }
}
