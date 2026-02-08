

import java.util.ArrayList;
import java.util.Scanner;

public class UniversityInventorySystem {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		InventoryManager manager = new InventoryManager();
		ArrayList<StaffMember>staffList = new ArrayList<>();
		boolean running = true;
		
		while (running) {
			System.out.println("\n--- University Inventory System ---");
			System.out.println("1. Add equipment");
			System.out.println("2. Register staff");
			System.out.println("3. Assign equipment");
			System.out.println("4. Return equipment");
			System.out.println("5. Generate Reports");
			System.out.println("5. Exit");
			System.out.println("Choose option");
			
			int choice = sc.nextInt();
			sc.nextLine();
			
			try {
				switch(choice) {
				case 1: Equipment eq = new Equipment("ID1", "Laptop", true, "DELL", "A001", 12);
				manager.addItem(eq);
				System.out.println("Equipment added. ");
				break;
				
				case 2: StaffMember staff = new StaffMember(1, "Samrina", "samrina@gmail.com");
				staffList.add(staff);
				System.out.println("Staff registered. ");
				break;
				
				case 3: manager.returnEquipment(staffList.get(0), "A001");
				System.out.println("Equipment returned. ");
				break;
				
				case 6: running = false;
				System.out.println("System exited.");
				break;
				
				default;
				System.out.println("Invalid choice.");
				}
				
				catch (InventoryException e) {
					System.out.println("Error: " + e.getMessage());
				}
			}
			sc.close();
			
			
		}
		}

}
