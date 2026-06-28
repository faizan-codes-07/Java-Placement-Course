           import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {

		System.out.println("Hello student");
		Scanner input = new Scanner (System.in);
		
		System.out.println("find teachar age  ");
		System.out.println();
		
		System.out.println("please give me a name of chamistry sir");
		String namesr = input.nextLine();
		
		System.out.println("please give me a name of physics sir");
		String namesp = input.nextLine();
		
		System.out.println("please give me a name of maths sir"); 
		String nameup = input.nextLine();
		
		
		
		System.out.println("your chamistry teachar name "+ namesr +" and age : 55");

                                    System.out.println("your physics teachar name  " + namesp + " and age : 44");

                                    System.out.println("your maths teachar name " + nameup + " and age:75");
        
                                    System.out.println("==tyhanx youplese visit come again=====================");
        
        
        input.close(); 
    }
}
		