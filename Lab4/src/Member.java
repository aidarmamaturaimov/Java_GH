public class Member
{
	private String name;
	private int age;
	
	public Member(String n,int a)
	{
		name = n;
		age = a;
	}
	public String getName()
	{
		return name;
	}
	public void setName(String newname)
	{
		name = newname;
	}
	public int getAge()
	{
		return age;
	}
	public void setAge(int newage)
	{
		age = newage;
	}
	public void printInfo()
	{
		System.out.println("Name: "+ getName());
		System.out.println("Age: "+ getAge());
		System.out.println("*******************");
	}	
}

