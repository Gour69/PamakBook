
public class Main {

	public static void main(String[] args) {
		User u1 = new User("Makis", "iis2598@uom.edu.gr");
		User u2 = new User("Petros", "ics2524@uom.edu.gr");
		User u3 = new User("Maria", "iis2512@uom.edu.gr");
		User u4 = new User("Gianna", "iis25133@uom.edu.gr");
		User u5 = new User("Nikos", "dai1758@uom.edu.gr");
		User u6 = new User("Babis", "ics25104@uom.edu.gr");
		User u7 = new User("Stella", "dai1827@uom.edu.gr");
		User u8 = new User("Eleni", "ics2586@gmail.com");
		
		Group g1 = new Group("WebGurus", "A group for web passionates!");
		ClosedGroup g2 = new ClosedGroup("ExamSolutions", "Solutions to common exam"
										+ "questions");
		
		System.out.println("GITHUB TESTING");
		u1.addFriend(u2);
		u1.addFriend(u5);
		u5.addFriend(u6);
		u3.addFriend(u4);
		u3.addFriend(u2);
		u4.addFriend(u6);
		u5.addFriend(u3);
		u1.addFriend(u6);
		u5.addFriend(u2);
		u7.addFriend(u1);
		
		u5.mutualFriends(u4);
		u1.mutualFriends(u5);
		
		u1.printFriends();
		u3.printFriends();
		
		g1.addMember(u4);
		g1.addMember(u3);
		g1.addMember(u2);
		g2.addMember(u4);
		g2.addMember(u5);
		g2.addMember(u6);
		g2.addMember(u5);
		
		u4.printGroups();
		
		g1.printMembers();
		g2.printMembers();
		
		u4.infection();
	}

}
