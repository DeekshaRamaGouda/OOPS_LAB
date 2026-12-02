import java.util.Scanner;
enum Result
{
PASS,FAIL,ABSENT
}
class Student
{
String usn,name;
int marks;
Result status;
void accept(){
Scanner sc=new Scanner(System.in);
System.out.println("enter your usn:");
usn=sc.nextLine();
System.out.println("enter your name:");
name=sc.nextLine();
System.out.println("enter your marks:");
marks=sc.nextInt();
if(marks==-1)
   status=Result.ABSENT;
else if(marks>=40)
   status=Result.PASS;
else
   status=Result.FAIL;
}
void display()
{
System.out.println("STUDENT DETAILS");
System.out.println("Student name:"+name);
System.out.println("Student usn:"+usn);
System.out.println("Student marks:"+marks);
System.out.println("Student Result:"+status);
}
}
public class onlineExamination{
public static void main(String[] args){
Student s=new Student();
s.accept();
s.display();
}
}





