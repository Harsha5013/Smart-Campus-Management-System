import java.util.HashMap;
import java.util.Map;

public class CourseCatalog {
    private Map<String,String> courses = new HashMap<>();

    public void addCourse(String code ,String name){
        courses.put(code,name);
        System.out.println("Course added"+code+" - "+name);
    }
    public void showCourse(){
        System.out.println("Course Available");
        courses.forEach((code, name) -> System.out.println(code + ": " + name));
    }
}
