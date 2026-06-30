package basic.Java.Project;

public class LocalAndGlobalWithSameName {
	static int a=10;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=100;
		System.out.println("Local variable :"+a);
		System.out.println("Global variable :"+LocalAndGlobalWithSameName.a);

	}

}
