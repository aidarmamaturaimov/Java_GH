import java.util.ArrayList;

public class ArrayListLesson {

	public static void main(String[] args) {
			
		ArrayList <Integer> gradeslist = new ArrayList <Integer>();
		gradeslist.add(1);
		gradeslist.add(2);
		gradeslist.add(3);
		gradeslist.add(4);
		gradeslist.add(5);
		
		Integer min = gradeslist.get(0);
		Integer max = gradeslist.get(0);


		for (Integer i=1; i<gradeslist.size();i++) {
			
			Integer x=gradeslist.get(i);
			if (x<min) 
				min=x;
			if (x>max)
				max=x;
		}
		System.out.println("Minimum value: " + min);
		System.out.println("Maximum value: " + max);

		
		/*for (Integer i=1; i<gradeslist.size();i++) {
			
			Integer x=gradeslist.get(i);
			if (x>max) 
				max=x;
		}*/
		
		
		

		//System.out.println(gradeslist);
	}

}
