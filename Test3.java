import java.util.Scanner;
class Test3
{
	public static void main(String abc[])
	{
		System.out.println("I want to know Java");
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter name");
		String name=sc.nextLine();
		System.out.println("enter title");
		String title=sc.next();
		
		printAnyPersonName(name,title);
		//printAnyPersonName();
		
	}
	//print any name
	static void printAnyPersonName(String name,String title)
	{
		System.out.println("Hi, Mr/Ms. "+name+" "+title+ " how are U?");
	}
}

