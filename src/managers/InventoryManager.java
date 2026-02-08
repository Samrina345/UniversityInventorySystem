//Task 4
package managers;

import java.util.ArrayList;

import models.InventoryItem;
import models.StaffMember;

public class InventoryManager {
	
	private ArrayList<InventoryItem> inventory;
	
	public InventoryManager() {
		inventory = new ArrayList<>();
	}

	//Add item to inventory
	public void addItem(InventoryItem item) {
		inventory.add(item);
	}
	
	//Assign equipment using if-else
	public void assignEquipment(StaffMember staff, Equipment equipment)
	throws InventoryException {
		
		if(!equipment.isAvailable()) {
			throw new EquipmentNotAvailableException("Equipment is not available.");
		} else if(staff.getAssignedEquipmentCount() >=5) {
			throw new AssignmentLimitExceededException("Staff has reached assignment limit.");
		} else {
			staff.addAssignedEquipment(equipment);
			equipment.setAvailable(false);
		}
		
	}
	
	//return equipment
	public void returnEquipment(StaffMember staff, String assetId) {
		boolean removed = staff.removeAssignedEquipment(assetId);
		
		if(removed) {
			for(InventoryItem item: inventory) {
				if(item instanceof Equipment) {
					Equipment eq = (Equipment) item;
					if(eq.getAssetId().equals(assetId)) {
						eq.setAvailable(true);
					}
				}
			}
		}
	}
	
	//Switch statement for maintainance fee
	public double calculateMaintainanceFee(Equipment equipment, int daysOverdue) {
		double fee = 0;
		
		switch (equipment.getCategory()) {
		case "Laptop":
			fee = daysOverdue * 5;
			break;
		case "Lab":
			fee = daysOverdue * 10;
			break;
		case "Projector":
			fee = daysOverdue * 7;
			break;
		default:
			fee = daysOverdue * 3;
		}
		return fee;
	}
	
	//Overdue search methods
	public void searchEquipment(String name) {
		for(InventoryItem item : inventory) {
			if(item.getName().equalsIgnoreCase(name)) {
				System.out.println(item);
			}
		}
	}
	
	public void searchEquipment(String category, boolean availableOnly) {
		for(InventoryItem item : inventory) {
			if(item instanceof Equipment) {
				Equipment eq = (Equipment) item;
				if(eq.getCategory().equalsIgnoreCase(category) && (!availableOnly || eq.isAvailable())) {
					System.out.println(eq);
				}
			}
			
		}
		
	}
	public void searchEquipment(int minWarranty, int maxWarranty) {
		for(InventoryItem item : inventory) {
			if(item instanceof Equipment) {
				Equipment eq = (Equipment) item;
				if(eq.getWarrantyMonths() <= maxwarranty) {
					System.out.println(eq);
				}
			}
		}
	}
	
	//Nested if else statement
	public boolean validateAssignment(StaffMember staff, Equipment equipment) {
		if(staff != null) {
			if(equipment != null) {
				if(equipment.isAvailable()) {
					return staff.getAssignedEquipmentCount() < 5;
				}
			}
		}
		return false;
	}
	public ArrayList<InventoryItem>getInventory() {
		return inventory;
	}
}
