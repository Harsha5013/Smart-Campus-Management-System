public class Faculty extends User{

    Faculty(int id,String name){
        super(id,name,"Faculty");

    }

    @Override
    public void showMenu() {
        System.out.println("1.Assign Grades\n2.Publish Notice\n3.Exit");
    }
}
