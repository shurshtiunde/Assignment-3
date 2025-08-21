class Employee
{
int salary=15000;
void name()
{
System.out.println("Unde Shrushti");
}
}
public class Programmer extends Employee
{
int bonus=6000;

void display()
{
System.out.println("Diwali bonus");
}
public static void main(String[] args)
{
Programmer p=new Programmer();
int total=p.salary+p.bonus;
p.name();
p.display();
System.out.println("Gross salary of programmer is: "+total);
}
}

