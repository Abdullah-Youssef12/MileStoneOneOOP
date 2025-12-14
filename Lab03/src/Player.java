public class Player
{
    private String name;
    private int age;
    private float speed;
    private int score;
    public static int counter;
    Player()
    {

    }
    Player(int age,String name,int score,float speed)
    {
        this.name=name;
        this.age=age;
        this.speed=speed;
        this.score=score;
        counter++;


    }

    public  String getName()
    {
        return name;
    }
    public void setName(String name)
    {}






}
