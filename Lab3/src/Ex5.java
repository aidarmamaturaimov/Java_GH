
public class Ex5 {

	public static void main(String[] args) {
		int num1 = 88;
		int num2 = 26;
		int hcf=0;

		while (num1 != num2)
	    {
	        if (num1 > num2)
	            num1 -= num2;
	        else
	            num2 -= num1;
	    }


	    System.out.println("The HCF: "+ num1);
	}

}
