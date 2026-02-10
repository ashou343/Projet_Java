package service.impl;

import Model.User;
import repository.UserRepository;
import service.UserService;

import java.util.List;

//e Service est la couche entre le Controller et le Repository.Il contient la logique métier,Il appelle le repository,Le controller ne parle jamais directement au repository

public class UserServiceImpl implements UserService {

    private UserRepository userRepository;

    //injection par constructeur
    public UserServiceImpl (UserRepository userRepository) {
        this.userRepository =userRepository;
    }

    @Override
    public void addUser(User user) { //implémentation de la méthode définie dans l’interface
        userRepository.save(user); //Le service ne sauvegarde pas lui-même,Il délègue au repository
    }
    
    //Le repository retourne un Optional<User>,S’il existe → retourne le user,Sinon → retourne null
    @Override
    public User getUser(Long id) {
        return userRepository.findById(id).orElse(null);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll(); //le service demande la liste au repository
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.delete(id);
    }
}
