import java.util.Random;

public class RanNum {

	public static void main(String[] args) {
		
		Random myRandomGen = new Random();
		
		//int x = myRandomGen.nextInt();
		//System.out.println(myRandomGen.nextInt());
		
		//for (int i=0;i<5;i++) {
		//	System.out.println(myRandomGen.nextInt());
		//}
		
		int min = 1;
		int max = 1000;
		
		int value = myRandomGen.nextInt(max+min) +min;
		
		System.out.println(value);
		
		
	}

}
