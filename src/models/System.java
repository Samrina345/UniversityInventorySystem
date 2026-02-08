package models;

public class System {
	
		public static void main(String[] args ) {
			try {
				StaffMember staff = new StaffMember(101, "Samrina", "samrina@email.com");
				
				Equipment laptop = new Equipment("EQ01", "Laptop", true, "Dell", "A100", 24);
				
				staff.addAssignedEquipment(laptop);
				System.out.println("Equipment assigned successfully.");
				
			}
			catch(EquipmentNotAvailableException e) {
				System.out.println("Error: " + e.getMessage());
				}
			catch(AssignmentLimitExceededException e) {
				System.out.println("Error: " +e.getMessage());
			}
			catch(Exception e) {
				System.out.println("Unexpected error: " + e.getMessage());
			}
			
		}

	}
