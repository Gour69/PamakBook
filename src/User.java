import java.util.ArrayList;

public class User {
	private String name;
	private String email;
	private ArrayList<User> friendList = new ArrayList<>();
	private ArrayList<Group> groupList = new ArrayList<>();
	
	public User(String name, String email) {
		this.name = name;
		this.email = email;
	}
	public String getName() {
		return name;
	}
	
	public ArrayList<Group> getGroupList(){
		return groupList;
	}
	//Elegxos an einai o idios user 
	//Elegxos an einai hdh filoi
	public void addFriend(User u) {
		if((this != u) && !isFriend(u)) {
			friendList.add(u);
			u.friendList.add(this);
			System.out.println(name + " and " + u.name + " are now friends!");
		}
	}
	
	//Elegxos an enas xrhsths einai sthn lista filwn toy alloy xrhsth
	public boolean isFriend(User u) {
		if(friendList.contains(u)) return true;
		return false;
	}
	
	public void mutualFriends(User u) {
		ArrayList<User> mutuals = new ArrayList<>();
		for(User friend: this.friendList) {
			if(u.friendList.contains(friend)) mutuals.add(friend);
		}
		System.out.println("********************");
		System.out.println("Common friends of " + name + " and " + u.name);
		for(int i=0; i<mutuals.size(); i++) {
			int index = i+1;
			System.out.println(index + ":" + mutuals.get(i).getName());
		}
		System.out.println("*********************");
	}
	 public void printFriends() {
		 System.out.println("==============");
		 System.out.println("Friends of " + name);
		 for(int i=0; i<friendList.size(); i++) {
			 int index = i+1;
			 System.out.println(index + ": " + friendList.get(i).getName());
		 }
	 }
	 
	 public void printGroups() {
		 System.out.println("Groups that " + name + " has been enrolled in");
		 System.out.println("=================");
		 for(int i =0; i<groupList.size(); i++) {
			 int index = i+1;
			 System.out.println(index + ": " + groupList.get(i).getName());
		 }
	 }
	 
	 public void infection() {
		 System.out.println(this.name + " has been infected. The following "
		 		+ "users have to be tested:");
		 ArrayList<User> infected = new ArrayList<>();
		 for(User friend: this.friendList) {
			 infected.add(friend);
			 System.out.println(friend.getName());
		 }
		 
		 
	 }
}
