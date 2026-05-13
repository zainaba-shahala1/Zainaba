package MultilevelInheritance;

public class Son extends Father {
	public void SonMethod(String st) {
		System.out.println(st);
	}

	public static void main(String[] args) {
		Son s=new Son();
		s.GrandFatherMethod("This is grandfather method");
		s.FatherMethod("This is father method");
		s.SonMethod("This is son method");

	}

}
