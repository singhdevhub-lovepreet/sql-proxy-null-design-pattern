package sql.entites;

public class DefaultUser implements IUser{

    @Override
    public String getName(){
        return "alice";
    }

    @Override
    public String getRole(){
        return "guest";
    }

}
