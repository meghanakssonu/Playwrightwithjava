package basic.Java.Project;

public class OverloadNonStaticMethods {

	 void addition(int a,int b)
	{
		System.out.println(a+b);
	}
	void addition(double a,double b)
	{
		System.out.println(a+b);
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		OverloadNonStaticMethods obj=new OverloadNonStaticMethods();
		obj.addition(10,20);
		obj.addition(10.01,5.25);

	}
}
