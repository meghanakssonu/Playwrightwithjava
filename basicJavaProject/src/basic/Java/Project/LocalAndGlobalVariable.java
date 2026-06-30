package basic.Java.Project;

public class LocalAndGlobalVariable {
	
	int a=23;//instance variable
	static int b=45;//global variable

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int c=89;//local variable
		LocalAndGlobalVariable obj=new LocalAndGlobalVariable();
		System.out.println("instance variable is:"+obj.a);
		System.out.println("global variable is:"+b);
		System.out.println("local variable is:"+c);

	}

}
