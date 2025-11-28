import java.util.ArrayList;

public class ClosedGroup extends Group{
	public int count = 0;

	
	
	
	public ClosedGroup(String name, String description) {
		super(name, description);
		
	}


	public void addMember(User u) {
		if(count == 0) {
			super.addMember(u);
			count++;
			return;
		} else {
			for(User member: this.getMembers()) {
				if(member.isFriend(u)) {
					super.addMember(u);
					count++;
					return;
				}
			}
		}
		System.out.println("FAILED: " + u.getName() + " cannot be enrolled in group " + super.getName());
	}	
}

