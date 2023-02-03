
public class Ex8 {

	public static void main(String[] args) {
		
		int[][]myarray= {{25, 50, 75, 100, 125, 150, 175, 200, 225, 250}, 
					{25, 50, 75, 100, 125, 150, 175, 200, 225, 250},
					{5000, 5000, 5000, 5000 ,5000, 5000, 5000, 5000, 5000, 5000}};
		
		PrintArray(myarray);
		
	}
	
	private static void PrintArray(int[][] array) 
	{
		for(int i=0;i<array.length;++i)
		{
			for(int j=0;j<array[i].length;++j)
			{
				System.out.print(array[i][j] + " ");
			}
			System.out.println();
		}
	}


}
