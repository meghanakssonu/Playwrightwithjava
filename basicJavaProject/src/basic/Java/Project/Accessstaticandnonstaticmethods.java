package basic.Java.Project;

public class Accessstaticandnonstaticmethods {
	
	static void add11()
	{
		System.out.println("addition");
	}
	
	void sub()
	{
		System.out.println("substraction");

	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		add11();
		Accessstaticandnonstaticmethods obj=new Accessstaticandnonstaticmethods();
		obj.sub();
		}

	
	

}
