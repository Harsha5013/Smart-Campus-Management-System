import java.util.ArrayList;
import java.util.List;

class Student extends User{
    private List<String> enrolledcourses = new ArrayList<>();

    public Student(int id,String name){
        super(id,name,"student");
    }
    public void enrollCourse(String course){
        enrolledcourses.add(course);
        System.out.println(name+"enrolled in "+course);
    }
    public void showMenu(){
        System.out.println("1. Enroll Course\n2. View Courses\n3. Pay Fees\n4. Exit");
    }

}