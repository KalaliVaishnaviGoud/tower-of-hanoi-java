import pack.Addition;
import pack.Subtraction;
class MyPackage
{
public static void main(String args[])
{
Addition a = new Addition(10,15.5);
a.sum();
Subtraction s = new Subtraction(10,15.5);
s.sub();
}
}