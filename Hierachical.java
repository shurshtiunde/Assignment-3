class Employee
{
int salary=30000;
void pf()
{

System.out.println("PF Facility");
}
}
class Programmer extends Employee
{
int bonus=8000;
void hi()
{
System.out.println("Health Insurance facility");
}
}
class Tester extends Employee
{
int bonus=2000;
void ti()
{
System.out.println("Term Insurance");
}
}
public class Hierachical
{
public static void main(String[] agrs)
{
Programmer p=new Programmer();
Tester t=new Tester();
int psalary=p.salary+p.bonus;
int tsalary=t.salary+t.bonus;
System.out.println("Gross salary of Programmer is: "+psalary);
System.out.println("Gross salary of Tester is: "+tsalary);
p.hi();
p.ti();
}
}





