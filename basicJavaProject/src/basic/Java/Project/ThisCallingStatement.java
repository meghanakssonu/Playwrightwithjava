package basic.Java.Project;

public class ThisCallingStatement {
	
	ThisCallingStatement()
	{
		this("meghana");
		System.out.println("1st constructor");
	}
	ThisCallingStatement(int a)
	{
		this(23.3,"ska");
		System.out.println("2nd constructor");
	}
	ThisCallingStatement(String a)
	{
		this(10);
		System.out.println("3rd constructor");
	}
	ThisCallingStatement(double a,String b)
	{
		System.out.println("4th constructor");
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new ThisCallingStatement();

	}

}
