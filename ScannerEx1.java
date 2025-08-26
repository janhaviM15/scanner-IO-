package IO;

import java.util.Scanner;

public class ScannerEx1 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter name:  ");
		String name = sc.nextLine();
		System.out.println("Entred name is: "+name);
		sc.close();
	}

}
