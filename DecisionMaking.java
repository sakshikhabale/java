
public class DecisionMaking{
    public static void main(String[] args)
{
 System.out.printf("\n****IF ELSE Statement*** ");
int Age=15;
if(Age>18)
{
System.out.printf("\nEligible for voting");
}
else{
System.out.printf("\n Not Eligible ");
}
System.out.printf("\n****EVEN OR ODD Statement*** ");
int num=8;
if(num %2==0)
{
System.out.printf("\n EVEN");
}
else
{
System.out.printf("\nODD");
}
System.out.printf("\n****GRADE Statement*** ");

int Marks=105;
if(Marks<0||Marks>100)
{
System.out.printf("\n Invalide Marks");
}
 else if(Marks>=90)
{
System.out.printf("\n Grade A+");
}
 else if(Marks>=80)
{
System.out.printf("\n Grade B+");
}
 else if(Marks>=70)
{
System.out.printf("\n Grade C+");
}
 else if(Marks>=60)
{
System.out.printf("\n Grade D+");
}
 else if(Marks>=35)
{
System.out.printf("\n Grade E+");
}
 else{
System.out.printf("\n FAIL ");
}
}
}