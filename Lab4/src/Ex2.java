import java.util.ArrayList;


public class Ex2 {

	public static void main(String[] args) {
		
		ArrayList <Double> heightsList = new ArrayList <Double>();

		heightsList.add(180.0);
		heightsList.add(178.0);
		heightsList.add(165.0);
		heightsList.add(150.0);
		heightsList.add(189.0);
		heightsList.add(195.0);
		heightsList.add(172.0);
		heightsList.add(191.0);
		heightsList.add(165.0);
		heightsList.add(185.0);
		
		heightsList.add(170.0);
		heightsList.remove(3);
		
		heightsList.add(173.0);
		heightsList.add(171.0);
		heightsList.add(163.0);
		heightsList.add(178.0);
		heightsList.add(186.0);
		
		//System.out.println(heightsList);
		

		for (int i = 0; i < heightsList.size(); i++) {
			
            for (int j = heightsList.size() - 1; j > i; j--) {
            	
                if (heightsList.get(i) > heightsList.get(j)) {
                	
                    double tmp = heightsList.get(i);
                    heightsList.set(i,heightsList.get(j));
                    heightsList.set(j,tmp);
                }
            }
        }
            System.out.println(heightsList);
            
            Double min = heightsList.get(0);
            Double max = heightsList.get(0);


    		for (Integer i=1; i<heightsList.size();i++) {
    			
    			Double x=heightsList.get(i);
    			if (x<min) 
    				min=x;
    			if (x>max)
    				max=x;
    		}
    		System.out.println("Minimum value: " + min);
    		System.out.println("Maximum value: " + max);

	}

}
