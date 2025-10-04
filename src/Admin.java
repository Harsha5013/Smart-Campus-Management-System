public class Admin extends User {
    Admin(int id,String name){
        super(id,name,"Admin");
    }

    @Override
    public void showMenu() {
        System.out.println("1.Add course\n2.Manage User\n3.Exit");
    }
}
