
public class Ex2 {

	public static void main(String[] args) {
		int x = 100;
		int y = 204;
		double z = -23.1;
		boolean a = true; 
		boolean b = false; 
		int c = -204;
		
		if (x<y) {
			System.out.println("True");
		}
		else {
			System.out.println("False");
		}
		
		if ((x>z) && (a==b)) {
			System.out.println("True");
		}
		else {
			System.out.println("False");
		}
		
		if (2*c>y) {
			System.out.println("True");
		}
		else {
			System.out.println("False");
		}
		
		/*if (x=b) {
			System.out.println("True");
		}
		else {
			System.out.println("False");
		}*/
		
		if (c!=y || c==y) {
			System.out.println("True");
		}
		else {
			System.out.println("False");
		}
		
		/*if ((z!=y) && (c=a)) {
			System.out.println("True");
		}
		else {
			System.out.println("False");
		}
		
		if ((y>=y) && (a+3!=2)) {
			System.out.println("True");
		}
		else {
			System.out.println("False");
		}*/

	}

}
