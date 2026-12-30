  public class Operators{
      public static void main(String[] arg){

System.out.printf("***Arithmetic operators***");
 int a=10;
 int b=20;
 int c=a+b; 
  System.out.printf("addition="+ c);
int s=a-b;
  System.out.printf("\n Substraction="+s);
int m=a*b;
 System.out.printf("\n Multiplication="+m);
int D=b/a;
 System.out.printf("\n Division="+D);
int mod=a%b;
 System.out.printf("\n modulus ="+ mod );

System.out.printf("***\nRelational operators***");
System.out.printf(" \nEqual to="+(a==b));
System.out.printf(" \n Not Equal="+(a!=b));
System.out.printf(" \n Greater ="+(a>b));
System.out.printf(" \n Less ="+(a<b));
System.out.printf(" \n greater equal="+(a>=b));
System.out.printf(" \n Less equal="+(a<=b));
System.out.printf("***\nLogical operators***");
System.out.printf("\n AND ="+ (a<b && b>a));
System.out.printf("\n OR ="+ (a>b||b>a));
System.out.printf(" \n NOR="+(!(a<b)));

System.out.printf("***\nIncrement & Decrement operators***");

System.out.printf("**\nPost :**");
a++; 
System.out.printf("\nIncrement=" + (a));
a--;
 System.out.printf("\nDecrement=" + (a));
b++;
System.out.printf("\nIncrement=" + (b));
b--;
 System.out.printf("\nDecrement=" + (b));
System.out.printf("\n**Pre:**");
++a; 
System.out.printf("\nIncrement=" + (a));
--a;
 System.out.printf("\nDecrement=" + (a));
++b;
System.out.printf("\nIncrement=" + (b));
--b;
 System.out.printf("\nDecrement=" + (b));

}
}