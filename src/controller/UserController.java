/*Rôle du Controller
C’est le point d’entrée de l’application
Il reçoit les actions de l’utilisateur
Il appelle le Service
Il affiche les résultats (console ici)
*/

package controller;

import Model.User;
import service.UserService;

public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    public void addUser(Long id, String name, String email) {
        User user = new User(id, name, email);
        userService.addUser(user);
        System.out.println("Utilisateur ajouté : " + user);
    }

    public void getUser(Long id) {
        User user = userService.getUser(id);
        if (user != null) {
            System.out.println("Utilisateur trouvé : " + user);
        } else {
            System.out.println("Utilisateur introuvable");
        }
    }

    public void getAllUsers() {
        System.out.println("Liste des utilisateurs :");
        userService.getAllUsers().forEach(System.out::println);
    }

    public void deleteUser(Long id) {
        userService.deleteUser(id);
        System.out.println("Utilisateur supprimé (id = " + id + ")");
    }
}
