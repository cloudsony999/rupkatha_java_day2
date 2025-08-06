import java.util.Scanner;

class Test4
{
	public static void main(String abc[])
	{
		System.out.println("I want to know Java");
		//primitive data type
		//reference data type

		// byte short int float char double long boolean (8)

		// class interface array enum record

		//local variable= the variable defined within the scope of any method
		// local variable must be initialized before use
		// local variable may not to be initialised if u don't use
		//instance variable
		//static variable

		int x=10;
		x+=1;
		System.out.println("x is "+x);
		x=x+1;
		x++;
		System.out.println("x is "+x);

		int y=12+(2-1)*4-2;

		System.out.println("y is "+y);

		byte b=127;

		char c='a';
		System.out.println("c is "+c);
		c++;
		System.out.println("c is "+c);
		c=122+25;
		System.out.println("c is "+c);

		char t='$';
		int g='(';
		System.out.println("g is "+g);

		char c1='(';
		if (c1>78)
		System.out.println(c1);
		else
		System.out.println("sorry");

		double sal=2300.23;
		System.out.println(sal);

		float cs=12.34F;
		float ft=(float)23.56;

		char r1='r';
		char r2='u';
		char r3='p';


		int z1=r1;
		int z2=r2;
		int z3=r3;
		
		System.out.println(r1+" "+z1+" \n"+r2+" \n"+z2+" \n"+r3+" \n\t\t\t"+z3);


		boolean b1=12>2;
		System.out.println(b1+" "+(21<12));

		test();

		int value=callMe();

			System.out.println(value);

			System.out.println("sum is "+callMe2(11,22));

			System.out.println(callMe3('A'));

			System.out.println(callMe4(12));

			System.out.println(callMe5(100,200));

			Scanner sc=new Scanner(System.in);
			System.out.println("enter 1st no ..........");
			int h1=sc.nextInt();
			System.out.println("enter 2nd no ..........");
			int h2=sc.nextInt();

			System.out.println(callMe6(h1,h2));

			
		
}
static void test()
{
	System.out.println("how are U?");
}

static int callMe()
{
	return 100+89;

}

static int callMe2(int a,int b)
{
	return a+b;

}

static int callMe3(char c)
{
	return ++c;

}

static double callMe4(int r)
{
	return 12;

}
static boolean callMe5(int r1,int r2)
{
	if((r1+r2)>100)
	return true;
	else
	return false;

}

static String callMe6(int r1,int r2)
{
	if((r1+r2)==100)
	return "=100";
	else if((r1+r2)==150)
	return "=150";
	else if((r1+r2)==200)
	return "=200";
	else if((r1+r2)==300)
	return "=300";

	else
	return "SORRY!!!!";
	


}






}


