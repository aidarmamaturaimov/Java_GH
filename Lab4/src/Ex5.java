import java.util.ArrayList;
public class Ex5 {

	public static void main(String[] args) {
		ArrayList<Member> memberList = new ArrayList<Member>();
		
		Member member1 = new Member("Leonardo",21);
		Member member2 = new Member("Michelangelo",43);
		Member member3 = new Member("Rafaelo",37);
		Member member4 = new Member("Donatelo",58);


		memberList.add(member1);
		memberList.add(member2);
		memberList.add(member3);
		memberList.add(1,member4);

		printMemberData(memberList);

		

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
