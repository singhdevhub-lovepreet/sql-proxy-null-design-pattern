package sql.repository;

import sql.entites.IUser;
import sql.entites.User;

public class SQLUserRepository implements IUserRepository{

    @Override
    public IUser saveInDB(IUser user) {
        System.out.println("User has been saved to DB: " + user.getName() + " with role "+ user.getRole());
        return user;
    }
}
