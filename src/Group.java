import java.util.ArrayList;


public class Group {
	private String name;
	private String description;
	private ArrayList<User> memberList;
	
	
	public Group(String name, String description) {
		this.name = name;
		this.description = description;
		memberList = new ArrayList<>();
	}
	
	public String getName() {
		return name;
	}
	
	public ArrayList<User> getMembers(){
		return memberList;
	}
	
	public boolean isMember(User u) {
		if(memberList.contains(u)) return true;
		return false;
	}
	
	public void addMember(User u) {
		if(!isMember(u)) {
			memberList.add(u);
			u.getGroupList().add(this);
			System.out.println(u.getName() + " has been succesfully added in group " + name);
		}
	}
	
	public void printMembers() {
		System.out.println("==== " + name + "'s MEMBERS: ====");
		for(User member: this.memberList) {
			System.out.println(member.getName());
		}
		System.out.println("=========");
	}
	
}
