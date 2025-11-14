package sql.repository;

import sql.entites.DefaultUser;
import sql.entites.IUser;
import sql.entites.User;

import java.util.List;

public class SQLUserRepositoryProxy implements IUserRepository{

    private final IUserRepository sqlUserRepository;
    private final List<String> writeRoles = List.of("admin", "auth");

    public SQLUserRepositoryProxy(IUserRepository sqlUserRepository) {
        this.sqlUserRepository = sqlUserRepository;
    }

    @Override
    public IUser saveInDB(IUser user) {
        if(writeRoles.contains(user.getRole().toLowerCase())){
            return sqlUserRepository.saveInDB(user);
        }
        return new DefaultUser();
    }
}
