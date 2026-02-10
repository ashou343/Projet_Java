import controller.UserController;
import repository.UserRepository;
import repository.impl.UserRepositoryImpl;
import service.UserService;
import service.impl.UserServiceImpl;
public class Main {
    public static void main(String[] args) {

        // Création du repository
        UserRepository userRepository = new UserRepositoryImpl();

        // Création du service
        UserService userService = new UserServiceImpl(userRepository);

        // Création du controller
        UserController userController = new UserController(userService);

        // Tests
        userController.addUser(1L, "Alice", "alice@mail.com");
        userController.addUser(2L, "Bob", "bob@mail.com");

        userController.getUser(1L);
        userController.getAllUsers();

        userController.deleteUser(1L);
        userController.getAllUsers();

        userController.addUser(1L, "Ashley", "ashley@email.com");
        userController.addUser(2L, "Alex", "alex@email.com");

    }
}
