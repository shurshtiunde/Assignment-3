class Student
{
int Physics;
int Graphics;
int Python;
 void Add()
{
Physics=46;
Graphics=24;
Python=18;
int sum;
double average;
sum=Physics+Graphics+Python;
average=sum/3;
System.out.println("Average is: "+average);
}
}
public class Sem2 extends Student
{
public static void main(String[] args)
{
Sem2 s=new Sem2();
s.Add();
}
}

