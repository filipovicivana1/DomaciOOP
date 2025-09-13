import java.util.Scanner;

public class oop 
{
	public static void Main(String[]args) 
	{
		int broj1 = 24;
		int broj2 = 12;
		java.util.Scanner scanner = new Scanner(System.in);
		System.out.print("unesite operaciju:");
		char operation = scanner.next().charAt(0);
			
		if (operation == '+')
		{int rez = broj1 + broj2;
			System.out.print(rez);
		}
		else if (operation == '-')
		{int rez = broj1-broj2;
			System.out.print(rez);
		}
		else if (operation == '*')
		{int rez = broj1 * broj2;
			System.out.print(rez);
		}
		else if (operation == '/')
		{
			int rez = broj1 / broj2;
			System.out.print(rez);
		}
		else System.out.print("greska");
		scanner.close();
	}
}