package heirarchicalInheritnce;

public class Daughter extends Father {
	
	public void daughterMethod(String str) {
		System.out.println("This is daughter method"+ "" +str);
	}

	public static void main(String[] args) {
		Daughter daughter=new Daughter();
		daughter.fatherMethod();
		daughter.daughterMethod("shahala");
		

	}

}
