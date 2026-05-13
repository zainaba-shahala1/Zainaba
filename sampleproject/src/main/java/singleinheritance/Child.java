package singleinheritance;

public class Child extends parent {
	public void childMethod() {
		System.out.println("This is child method");
	}

	public static void main(String[] args) {
		Child c = new Child();
		c.childMethod();
		c.parentMethod();

	}

}
