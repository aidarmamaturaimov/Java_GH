
public class Ex9 {

	public static void main(String[] args) {
		/*int a = 10;
		int b = -10;
		int c = 3;
		String answer;
		
		switch(((a>b) && (b>c)) ? 1: ((a>c) && (c>b)) ? 2: ((b>a) && (a>c)) ? 3: ((b>c) && (c>a)) ? 4: ((c>b) && (b>a)) ? 5: ((c>a) && (a>b)) ? 6: 7) 
		{
			case 1:
			{
				System.out.println("c<b<a");
				break;
			}
			
			case 2:
			{
				System.out.println("b<c<a");
				break;
			}
			
			case 3:
			{
				System.out.println("c<a<b");
				break;
			}
			
			case 4:
			{
				System.out.println("a<c<b");
				break;
			}
			
			case 5: {
				System.out.println("a<b<c");
				break;
			}
			
			case 6:{
				System.out.println("b<a<c");
				break;
			}
			
			default:
			{
				System.out.println("Error");
				break;
			}
		}*/
		
		
		
		
		
		var a = 12;
		switch(((a%2==0) && (a%3==0)) ? 1: ((a%7==0) && (a%9==0)) ? 2: ((a%2==0) && (a%3==0) || (a%5!=0)) ? 3:4) 
		{
			case 1:
			{
				System.out.println("Number divisible to 2 and 3");
				break;
			}
			
			case 2:
			{
				System.out.println("Divisible to 7 and 9");
				break;
			}
			
			case 3:
			{
				System.out.println("Divisible to 2 and 3 but no to 5");
				break;
			}
			
			default:
			{
				System.out.println(":(");
				break;
			}
		}
		
		
		
		
		/*int a = 10;
		int b = -10;
		int c = 3;
		String answer;
		
		answer = ((a>b) && (b>c) ? "a>b>c": (a>c) && (c>b) ? "a>c>b": (b>a) && (a>c)? "b>a>c": (b>c) && (c>a) ? "b>c>a":(c>a) && (a>b)? "c>a>b": (c>b) && (b>a) ? "c>b>a":"");
		System.out.println(answer);
		
		

		
		
		
		
		var a = 12;
		
		String num;
		
		num = ((a%2==0) && (a%3==0) ? "Num div 2 and 3": (a%7==0) || (a%9==0) ? "Num div to 7 or 9": (a%2==0) && (a%3==0) && (a%5!=0)? "Num div to 2 and but not to 5": "Not included num");
		System.out.println(num);*/

	}

}
