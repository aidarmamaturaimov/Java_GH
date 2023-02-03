
public class Ex4 {

	public static void main(String[] args) {
		var a = 126;
		
		if ( (a%2==0) && (a%3==0) ) {
			System.out.println("Number divisible by 2 and 3");
		}
		if ( (a%7==0) || (a%9==0)) {
			System.out.println("Number divisible by 7 or 9");
		}
		if ((a%2==0) && (a%3==0) && (a%5!=0)) {
			System.out.println("Number divisible by 2 and 3 but not to 5");
		}
		
		
	}

}
