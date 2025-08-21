class Animal
{
String type;
public void voice()
{
System.out.println("There are some wild animals and some Pet animals");
}
}
public class Cat extends Animal
{
public void work()
{
System.out.println("Cat is a pet animal");
}
public static void main(String args[])
{
Cat c=new Cat();
c.work();
c.voice();
c.type="Wild Animal";
System.out.println("Tiger is a"+c.type);
}
}