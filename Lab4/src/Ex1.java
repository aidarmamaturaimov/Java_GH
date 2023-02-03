
public class Ex1 {

	public static void main(String[] args) {
		
		double[] heights= {8.5, 6, 6.8, 8.1, 5.9, 7, 8, 9, 7.3, 7.9};
		//System.out.println(heights.length);
		
		/*for(int i=0 ; i<heights.length ; i++)
		{
			System.out.println(heights[i]);

		}*/
		
        /*double sum = 0;
		for(int i=0 ; i<heights.length ; i++)
		{
	        
	        sum += heights[i];
		}
		
        double average = sum / heights.length;
		System.out.println(average);*/
		
        double min = heights[0];
        double max = heights[0];

        
		for(int i=0 ; i<heights.length ; i++)
		{
	        
	        double x= heights[i]; 
	        if ( x< min )
	        	min = x;
	        
	        if (x > max)
	        	max = x;
		}
		System.out.println(min);
		System.out.println(max);

		
	}

}
