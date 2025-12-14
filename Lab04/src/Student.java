import org.w3c.dom.ls.LSOutput;

public class Student
{
    //attributes
    private String name;
    private int age;
    private float grade;
    private static int counter;
    Student ()
    {
        counter++;
        System.out.println("Student created");
    }

    Student(String name, int age, float grade)
    {
        counter++;
        this.name = name;
        this.age = age;
        this.grade = grade;
    }
    void Study()
    {
        System.out.println("Student is studying");

    }


    void setName(String name)
    {
        this.name = name;
    }

    void getname()
    {
        System.out.println("Student name is " + name);
    }

    void setAge(int age)
    {
        this.age = age;
    }

    void getage()
    {
        System.out.println("Student age is " + age);

    }

    static void getcounter()
    {
        System.out.println("Number of students in the class is " + counter);
    }


}
