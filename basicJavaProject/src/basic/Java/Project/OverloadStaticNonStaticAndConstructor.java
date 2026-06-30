package basic.Java.Project;

public class OverloadStaticNonStaticAndConstructor {

	void addition(int a,int b)//nonstatic
	{
		System.out.println(a+b);
	}
	static void addition(double a,double b)//static
	{
		System.out.println(a+b);
	}
	OverloadStaticNonStaticAndConstructor (String name)//constructor
	{
		System.out.println(name);

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		OverloadStaticNonStaticAndConstructor obj=new OverloadStaticNonStaticAndConstructor("meghana");
		obj.addition(10, 5);
		addition(3.3,3.3);
	}

}
