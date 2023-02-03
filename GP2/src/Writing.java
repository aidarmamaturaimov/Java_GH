import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;


public class Writing {

	public static void main(String[] args) throws IOException{
		
		ArrayList <ArrayList <String>> data = new ArrayList<ArrayList <String>>();

		ArrayList <String> passenger1 = new ArrayList<String>();
		
		passenger1.add("Zear");
		passenger1.add("Ibrahim");
		passenger1.add("University");
		passenger1.add("NC1600");

		ArrayList <String> passenger2 = new ArrayList<String>();
		
		passenger2.add("Asma");
		passenger2.add("Mubarak");
		passenger2.add("University");
		passenger2.add("NC1602");
		
		ArrayList <String> passenger3 = new ArrayList<String>();
		
		passenger3.add("Alaa");
		passenger3.add("Marshan");
		passenger3.add("University");
		passenger3.add("NC1601");

		data.add(passenger1);
		data.add(passenger2);
		data.add(passenger3);
		
		File csv = new File("Output.csv");
		
		FileWriter writer = new FileWriter(csv);
		
		for  (int i =0; i<data.size(); i++) {
			
			//System.out.println(data.get(i).toString());
			//writer.write(data.get(i).toString());
			//writer.write("\n");
			
			for  (int j =0; j<data.get(i).size(); j++) {
				
				writer.write(data.get(i).get(j) + ",");

			}
			writer.write("\n");


		}
		
		System.out.println("Done!");
		
		writer.close();
	}

}
