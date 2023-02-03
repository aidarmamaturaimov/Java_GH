
public class Ex3 {

	public static void main(String[] args) {
		int a = 10;
		int b = -10;
		int c = 3;
		
		if ((a>b) && (b>c)) {
				System.out.println("c<b<a");
		}
		
		else if ((a>c) && (c>b)){
			System.out.println("b<c<a");
		}
		
		else if ((b>a) && (a>c)) {
			System.out.println("c<a<b");
		}
		else if ((b>c) && (c>a)){
			System.out.println("a<c<b");
		}
		else if ((c>a) && (a>b)) {
			System.out.println("b<a<c");
		}
		else if ((c>b) && (b>a)) {
			System.out.println("a<b<c");
		}
		else {
				System.out.println(":(");
		}
	}

}
