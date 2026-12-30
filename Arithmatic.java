import java.util.Scanner;
class Arithmatic
{
 public static void main (String args[])
 {
  Scanner sc=new Scanner(System.in);
  int a,b,ch; 
  System.out.println("Enter two number=");
  a=sc.nextInt();
  b=sc.nextInt();
  System.out.println("*****CALCULATION****");
  System.out.println("1.ADDITION");
  System.out.println("2.SUBTRACTION");
  System.out.println("3.MULTIPLICATION");
  System.out.println("4.DIVISON");

  System.out.println("ENTER your choice=");
  ch=sc.nextInt();

  if(ch==1)
  {
   System.out.println("ADDITIoN="+(a+b));
  }
  else if(ch==2)
  {
   System.out.println("SUBTRACTION="+(a-b));
  }
  else if(ch==3)
  {
   System.out.println("MULTIPLICATION"+(a*b));
  }
  else if(ch==4)
  {
   System.out.println("DIVISON="+(a/b));
  }
  else
  {
   System.out.println("Invalid choice");
  }
 }
}