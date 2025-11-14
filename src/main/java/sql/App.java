package sql;

import sql.entites.IUser;
import sql.entites.User;
import sql.repository.IUserRepository;
import sql.repository.SQLUserRepository;
import sql.repository.SQLUserRepositoryProxy;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        IUserRepository userRepository = new SQLUserRepositoryProxy(new SQLUserRepository());

        User user = new User();
        user.setRole("guest");
        user.setName("samyak");

        IUser savedUser = userRepository.saveInDB(user);
        System.out.println("User saved name is " + savedUser.getName());
    }
}
