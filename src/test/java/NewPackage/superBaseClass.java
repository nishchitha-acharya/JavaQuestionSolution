package NewPackage;

public class superBaseClass extends superParentClass {

	String car = "bmw";
	public void display()
	{
		//display();
		System.out.println("hey!!");
	}
	public void displayBrand()
	{
		super.display(); // calls parent method
		System.out.println(super.car); //calls parent variable
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		superBaseClass sb = new superBaseClass();
		sb.displayBrand();
		

	}

}
