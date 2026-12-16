import java.util.*;
class Main 
{
  public static void main(String args[])
  {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter 2 no.");
    int A = sc.nextInt();
    int B = sc.nextInt();
    System.out.println("Enter operator");
    String C = sc.next();

    switch(C)
    {
      case"+":
      {
        System.out.print(A+B);
        break;
      }
      case"-":
      {
        System.out.print(A-B);
        break;
      }
      case"*":
      {
        System.out.print(A*B);
        break;
      }
      case"/":
      {
        System.out.print(A/B);
        break;
      }
      case "%":
      {
        System.out.print(A%B);
        break;
      }
      default:{
        System.out.print("INVALID");
      }
    }
  }
}
