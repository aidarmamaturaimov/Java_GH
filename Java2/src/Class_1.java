
public class Class_1 {

	public static void main(String[] args) {
		String fN = new String ("Aidar");
		String lN = new String ("Mamaturaimov");
		
		int zfN = fN.length();
		int zlN = lN.length();
		System.out.println("First name = " + zfN);
		System.out.println("Second name = " +zlN);
		System.out.println("sum = " + (zfN+zlN));
		
		int index = lN.indexOf("m");
		System.out.println("The index of letter in string " + index);
		
		String str = new String ("Welcome to Java class");
		str=str.replaceAll("Java", "Math");
		System.out.println(str);
		
		System.out.println(fN.toUpperCase());
		
		char r = fN.charAt(0);
		System.out.println(r);


	}

}
