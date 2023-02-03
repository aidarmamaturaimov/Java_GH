import java.util.Scanner;
public class Ex6 {

	public static void main(String[] args) {
		int leg_num = 0;
		String animal = "";
		int animal_order=1;
		
		switch (animal_order) {
		
			case 1:
			{
				animal = "Llama";
				leg_num = 4;
				break;
			}
			case 2:
			{
				animal = "Goat";
				leg_num = 4;
				break;
			}			
			case 3:
			{
				animal = "Cobra";
				leg_num=0;
				break;
			}
			case 4:
			{
				animal = "Baboon";
				leg_num=2;
				break;
			}
			case 5:
			{
				animal = "Centipede";
				leg_num=40;
				break;
			}
			case 6:
			{
				animal = "Ocelot";
				leg_num=4;
				break;
			}
			case 7:
			{
				animal = "Cod";
				leg_num=0;
				break;
			}
			case 8:
			{
				animal = "Human";
				leg_num=2;
				break;
			}
			case 9:
			{
				animal = "Tarantula";
				leg_num=8;
				break;
			}
			case 10:
			{
				animal = "Balck Scorpion";
				leg_num=4;
				break;
			}
			case 11:
			{
				animal = "Octopus";
				leg_num=8;
				break;
			}
			case 12:
			{
				animal = "Minke Whale";
				leg_num=0;
				break;
			}
			case 13:
			{
				animal = "Klingon";
				leg_num=4;
				break;
			}
			case 14:
			{
				animal = "Dog";
				leg_num=4;
				break;
			}
			case 15:
			{
				animal = "Cat";
				leg_num=4;
				break;
			}
			default: 
			{
				animal = "";
				break;
			}
			
		}
		System.out.println("a(n)" + animal + " has " + leg_num + " legs");
		

		/*int animal = 4;
		int animal_leg=1;
		
		switch (animal_leg)
		{
		case 1: case 2: case 6: case 10: case 13: case 14: case 15:
		animal_leg = 4;
		break;
		case 4: case 8:
		animal_leg = 2; 
		break;  
		case 5:
		animal_leg = 40;
		break; 
		case 9: case 11:
		animal_leg = 8;
		break; 
		case 3: case 7: case 12:
		animal_leg = 0;
		break;    
		default: 
		animal_leg = -1;
		break;
		}
		System.out.println("a(n)" + animal + " has " + animal_leg + " legs");*/
	}

}
