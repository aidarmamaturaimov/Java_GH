import java.util.ArrayList;

public class Ex7 {

	public static void main(String[] args) {
		
		//ArrayList <Integer> mylistA  = new ArrayList <Integer>();
		ArrayList<Member> mylistA = new ArrayList<Member>();
				
		Member member1 = new Member("Leonardo",21);
		Member member2 = new Member("Michelangelo",43);
		Member member3 = new Member("Rafaelo",37);
		
		mylistA.add(member1);
		mylistA.add(member2);
		mylistA.add(member3);
		
		ArrayList <Member> mylistB  = new ArrayList <Member>();

		ArrayList <Member> mylistC  = new ArrayList <Member>();
		ArrayList <Member> mylistD  = new ArrayList <Member>();
		
		mylistC.add(member1);
		mylistC.add(member2);
		mylistC.add(member3);

		/*printMemberData(mylistA);
		System.out.println();
		mylistB = mylistA;
		printMemberData(mylistB);
		System.out.println();
		mylistA.remove(1);
		printMemberData(mylistB);*/
		
		printMemberData(mylistC);
		System.out.println();
		mylistD = (ArrayList<Member>)mylistC.clone();
		mylistC.remove(1);
		printMemberData(mylistC);
		System.out.println();	
		printMemberData(mylistD);
		System.out.println();
		mylistB = mylistA;




	}
	
	private static void printMemberData(ArrayList<Member> mylist) 
	{
		for(int i=0;i<mylist.size();i++)
		{
			Member person=mylist.get(i);
			person.printInfo();
		}
	}

}
