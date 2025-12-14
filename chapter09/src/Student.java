public class Student {
    private static int id;
    private String name;
    private java.util.Date dateCreated;

    public Student(int id, String name)
    {
        id = id;
        this.name = name;
        this.dateCreated = new java.util.Date();
    }
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
    public java.util.Date getDateCreated() {
        return dateCreated;
    }


}
