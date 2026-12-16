import java.util.*;
class Year
{
public static void main(String args[])
{
Scanner sc = new Scanner(System.in);
int year = sc.nextInt();
if (year%100 == 0)
{
if (year%400 == 0)
{
System.out.print("Leap year");
}
else
{
System.out.print("No leap year");
}
}
else
{
if (year %4 ==0)
{
System.out.print("Leap year");
}
else
{
System.out.print("No leap year");
}
}
}