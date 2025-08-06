class Test2
{
	public static void main(String abc[])
	{
		System.out.println("I want to know Java");
		printAnyPersonName(abc[0],abc[1]);
		//printAnyPersonName();
		
	}
	//print any name
	static void printAnyPersonName(String name,String title)
	{
		System.out.println("Hi, Mr/Ms. "+name+" "+title+ " how are U?");
	}
}

