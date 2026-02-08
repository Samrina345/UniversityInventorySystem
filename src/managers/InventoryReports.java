//task 5
package managers;
import java.util.ArrayList;

import models.InventoryItem;

public class InventoryReports {
	
	private ArrayList<InventoryItem> inventory;
	public InventoryReports(ArrayList<InventoryItem>inventory) {
		this.inventory = inventory;
	}
	//for loop
	public void generateInventoryReport() {
		for(int i = 0; i< inventory.size(); i++) {
			System.out.println(inventory.get(i));
		}
	}
	
	//while loop
	public void FindExpiredWarranties() {
		int i = 0;
		while(i <inventory.size()) {
			InventoryItem item = inventory.get(i);
			if(item instanceof Equipment) {
				Equipment eq = (Equipment) item;
				if(eq.getWarrantyMonths() == 0) {
					System.out.println("Expired: " + eq);
				}
			}
			i++;
		}
	}
	
	//enhanced for loop
	public void displayAssignmentByDepartment(ArrayList<StaffMember> staffList) {
		for(StaffMember staff : staffList) {
			System.out.println("Staff: " = staff.getNamr());
			for(Equipment eq : staff.getAssignedEquipment()) {
				if(eq != null) {
					System.out.println(" - " + eq.getName());
				}
			}
		}
	}
	
	//nested loop
	public void calculateUtilisationRate(ArrayList<StaffMember> staffList) {
		int total = 0;
		int used = o;
		
		for(InventoryItem item : inventory) {
			if(item instanceof Equipment) {
				total++;
			}
		}
		for(StaffMember staff : staffList) {
			for(Equipment eq : staff.getAssignedEquipment()) {
				if(eq != null) {
					used++;
				}
			}
		}
		System.out.println("Utilisation Rate: " + (used * 100 / total) + "%");
	}
	
	//dowhile loop
	public void generateMaintainanceSchedule() {
		int month = 1;
		do {
			System.out.println("Maintainance scheduled for month " + month);
			month++;
		} while(month <= 12);
	}

}
