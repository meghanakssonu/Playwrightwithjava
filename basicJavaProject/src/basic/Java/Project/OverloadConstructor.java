package basic.Java.Project;

public class OverloadConstructor {
	
	OverloadConstructor(int a,int b)
	{
		System.out.println(a+b);
	}
	OverloadConstructor(int a)
	{
		System.out.println(a);
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		OverloadConstructor obj=new OverloadConstructor(5,5);
		OverloadConstructor obj1=new OverloadConstructor(10);


	}

}
