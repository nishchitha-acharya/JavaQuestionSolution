package NewPackage;

public class ParameterizedConstructor {
   int a ;
   int b;
   ParameterizedConstructor(int a, int b)
   {
	  this.a=a;
	  this.b=b;
   }
   
   
	public  void addition()
	{
		System.out.println(this.a+this.b);
	}
	public void display()
	{
		System.out.println("displaying value");
	}
	public void show()
	
	{
	     display();
		//System.out.println("showing value");
	}
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ParameterizedConstructor pc = new ParameterizedConstructor (2, 3);
		pc.addition();
		pc.show();
		//pc.show();
		

	}
	//this also used to call one method in another method
	

}
