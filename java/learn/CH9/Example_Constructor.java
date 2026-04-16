package CH9;
import java.util.Scanner;
class Employee
{
    String name;int id;int salary;
    public Employee(){name="CWH";}
    public Employee(String myname){name=myname;}
    public Employee(String myName,int myId){name=myName;id=myId;}
    public Employee(String myNAme,int myID,int mySAlary){name=myNAme;id=myID;salary=mySAlary;}
}
public class Example_Constructor
    {
        public static void main(String[] args)
        {
            Employee harry=new Employee();
            Employee ron=new Employee("CodeWH");
            Employee hermione=new Employee("CodeWithH",12);
            Employee snape=new Employee("CodeWithHarry",14,125000);
            System.out.println(harry.name);
            System.out.println(ron.name);
            System.out.println(hermione.name+" "+hermione.id);
            System.out.println(snape.name+" "+snape.id+" "+snape.salary);

        }
    }

