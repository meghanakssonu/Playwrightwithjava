package basic.Java.Project;

public class OverloadStaticMethods {
	
	static void addition(int a,int b)
	{
		System.out.println(a+b);
	}
	static void addition(double a,double b)
	{
		System.out.println(a+b);
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		addition(10,20);
		addition(10.01,5.25);

	}

}
