package models;

public class StaffMember {
	
	private int staffId;
	private String name;
	private String email;
	private Equipment[] assignedEquipment;
	private int equipmentCount;
	
	//Constructor
	public StaffMember(int staffId, String name, String email) {
		this.staffId = staffId;
		this.name = name;
		this.email = email;
		this.assignedEquipment = new Equipment[5]; // max 5 equipment
		this.equipmentCount = 0;
	}

	//getters and Setters
	public int getStaffId() {
		return staffId;
	}
	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	public Equipment[] getAssignedEquipment(Equipment e quipment) {
		if(equipmentCount < assignedEquipment.length) {
			assignedEquipment[equipmentCount] = equipment;
			equipmentCount++;
			return true;
		}
		return false; //array full
	}
	
	//Remove equipment by assetId
	public boolean removeAssignedEquipment(String assetId) {
		for(int i = 0; i < equipmentCount; i++) {
			if(assignedEquipment[i].getAssetId().equals(assetId)) {
				
				//Shift elements left
				for(int j = i; j < equipmentCount - 1; j++) {
					assignedEquipment[j] = assignedEquipment[j + 1];
				}
				 assignedEquipment[equipmentCount - 1] = null;
				 equipmentCount--;
				 return true;
			}
		}
		return false; // not found
	}
	
	// Get count of assigned equipment
	public int getAssignedEquipmentCount() {
		return equipmentCount;
	}
}

//Task 3 Exception usage
public boolean addAssignedEquipment(Equipment equipment)
throws AssignmentLimitExceededException, EquipmentNotAvailableException {
	
	if(!equipment.isAvailable()) {
		throw new EquipmentNotAvailableException("Equipment is not available for assignment.");
	}
	
	if(getAssignedEquipmentCount() >=5) {
		throw new AssignmentLimitExceededException("Assignmentlimit of 5 equipment exceeded.");

	}
	
	assignedEquipment[equipmentCount] = equipment;
	equipmentCount++;
	equipment.setAvailable(false);
	return true;
}
