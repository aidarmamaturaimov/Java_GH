import java.lang.Math;

public class Exercise3 {

	public static void main(String[] args) {
		int a = 100;
		double b = 2.3;
		double c = -52.2;
		boolean d = true;
		String e = "I am";
		String f = " a student";
		int g = 0;
		char h = '!';
		
		final double pi = 3.142;
		final String name = "<your name>";
		long x;
		double y;
		String z;
		
		y=a+b;
		System.out.println(y);
		
		//y=a+d; int + boolean
		z=e+f;
		System.out.println(z);
		
		y=b*c;
		//pi=22/7  pi it is constant 
		//z=name/g cant divide string to number, also divide to 0
		//z=c/g cant divide to 0
		//x = 10;
		//x = Math.pow(x, 3); we  cant input double to long
		//System.out.println(x);
		//z=name + "is"+f +h;
		//y=(name+10)/(name+h);
		y=100.3;
		y=(y/(a+b))-c;
		//x= Math.sqrt(Math.pow(y, 2) + Math.pow(z, 2)); long+double+String
		//name= "Is" + f-h;
		y=((pi+1)/(pi+2))/(pi+3);
		System.out.println(y);
		y= -2;
		y= Math.cbrt(Math.sqrt(y*y)/b); 
		y=b/g;
		z=y+name;
		z=name;
		//z=b/g+z;
		y= -2.3;
		y=a*Math.pow(y, 2)+b*y+c;
		//y=y-Math.pow((a-b), Math.pow ((b-c), (c-d))); d is boolean
		
		

		

		

	}

}
