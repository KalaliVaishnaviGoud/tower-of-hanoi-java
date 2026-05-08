import java.io.*;
class Fibonacci
{
public static void main(String args[]) throws IOException
{
int f1 = 0, f2 = 1, f3;
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
System.out.println("Enter any value for n :");
int n = Integer.parseInt(br.readLine());
System.out.print(f1+" "+f2);
do
{
f3 = f1 + f2;
if(f3 <= n)
System.out.print(" "+f3);
f1 = f2;
f2 = f3;
}while(f3 <= n);
}
}
