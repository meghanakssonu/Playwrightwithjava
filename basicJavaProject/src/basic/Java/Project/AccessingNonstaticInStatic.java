package basic.Java.Project;

public class AccessingNonstaticInStatic {
	
	void add() {
		int a=10;
		int b=10;
		System.out.println(a+b);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		AccessingNonstaticInStatic obj=new AccessingNonstaticInStatic();
		obj.add();
		

	}

}
