import java.util.*;
class High
{
public static void main(String args[])
{
Scanner sc = new Scanner(System.in);
int A = sc.nextInt();
int B = sc.nextInt();
int C = sc.nextInt();

if(A>B && A>C)
{
System.out.print(A+"is biggest");
}
else if(A<B && B>C)
{
System.out.print(B+"is biggest");
}
else
{
System.out.print(C+"is biggest");
}

}
}