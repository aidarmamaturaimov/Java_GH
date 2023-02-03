
public class Ex1 {

	public static void main(String[] args) {
		
		for (int i=1; i<=100; i++) {
			
			if ( (i%2==0) && (i%3==0) ) {
				System.out.println(i+ " Number divisible by 2 and 3");
			}
			if ( (i%7==0) || (i%9==0)) {
				System.out.println(i+ " Number divisible by 7 or 9");
			}
			if ((i%2==0) && (i%3==0) && (i%5!=0)) {
				System.out.println(i+ " Number divisible by 2 and 3 but not to 5");
			}
		}
	}

}
