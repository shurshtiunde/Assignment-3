class Parent
{
String surname="Unde";
int roll=54;
public void display()
{
System.out.println("Surname: "+surname+" Roll_No "+roll);
}
}
public class Child extends Parent
{
public static void main(String args[])
{
Child c=new Child();
c.display();
}

}