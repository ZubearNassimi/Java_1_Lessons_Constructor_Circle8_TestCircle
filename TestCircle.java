package Lessons.Constructor.Circle8;

public class TestCircle
{
    public static void main(String[]args)
    {
        Circle myCircle = new Circle(); //here we a calling default constructor
        Circle yourCircle = new Circle(100,"red");

        System.out.println(myCircle.equals(yourCircle));
        System.out.println(myCircle);
    }
}
