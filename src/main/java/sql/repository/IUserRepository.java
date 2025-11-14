package sql.repository;

import sql.entites.IUser;
import sql.entites.User;

public interface IUserRepository {

    public IUser saveInDB(IUser user);

}
