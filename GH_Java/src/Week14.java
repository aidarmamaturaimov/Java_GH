import java.util.Scanner;

public class Week14 {
	//Convert data to hex or binary

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        while (true) {

	            System.out.print("\nEnter a binary or hex number (or type 'stop'): ");
	            String n = sc.nextLine().toUpperCase();

	            if (n.equals("STOP")) {
	                System.out.println("Program stopped.");
	                break;
	            }


	            boolean isBinary = true;

	            for (int i = 0; i < n.length(); i++) {
	                if (n.charAt(i) != '0' && n.charAt(i) != '1') {
	                    isBinary = false;
	                    break;
	                }
	            }

	            if (isBinary) {
	                int decimal = Integer.parseInt(n, 2);
	                String hex = Integer.toHexString(decimal).toUpperCase();

	                System.out.println("This is Binary");
	                System.out.println("Hex = " + hex);

	            } else {
	                int decimal = Integer.parseInt(n, 16);
	                String binary = Integer.toBinaryString(decimal);

	                System.out.println("This is Hexadecimal");
	                System.out.println("Binary = " + binary);
	            }
	        }
	    }
	}
