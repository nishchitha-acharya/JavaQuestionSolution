package NewPackage;

import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		
		
		for(int i =0 ;i<5; i++)
		{
			
		if(i==3)
		{
			continue;
		}
		System.out.println(i);
		}
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter name ");
		String name = sc.nextLine();
		System.out.println("enter age ");
		int age = sc.nextInt();
		System.out.println("enter monthly salary ");
		double salary = sc.nextDouble();
		System.out.println("her name "+name);
		System.out.println("her age "+age);
		System.out.println("her salary "+salary);
		

	}

}
