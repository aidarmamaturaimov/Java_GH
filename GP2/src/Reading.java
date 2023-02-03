import java.io.File;
import java.util.Scanner;
import java.io.FileNotFoundException;

public class Reading {

	public static void main(String[] args) throws FileNotFoundException{
		
		File csv = new File("Flights.csv");
		
		Scanner reader = new Scanner(csv);
		
		while (reader.hasNext()) {
			
			String row = reader.nextLine();
			System.out.println(row);
		}
	}

}

