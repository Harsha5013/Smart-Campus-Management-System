import java.util.ArrayList;
import java.util.List;

abstract  class User {
    protected int id;
    protected String name;
    protected String role;

    public User(int id,String name,String role){
        this.id = id;
        this.name = name;
        this.role = role;
    }
    public abstract void showMenu();

}



