package models;

public class LabEquipment extends InventoryItem {
	
	private String labName;
	private String calibrationDate;
	
	//Constructor
	public LabEquipment(String id, String name, boolean isAvailable, String labName, String calibrationDate) {
		super(id, name, isAvailable);
		this.labName = labName;
		this.calibrationDate = calibrationDate;
	}
	
	//Implement abstract method
	@Override
	public String getItemType() {
		return "LabEquipment";
	}
	
	//Geeters and Setters
	public String getLabName() {
		return labName;
	}
	public void setLabName(String labName) {
		this.labName = labName;
	}
	
	public String getCalibrationDate() {
		return calibrationDate;
	}
	public void setCalibrationdate(String calibrationDate) {
		this.calibrationDate = calibrationDate;
	}

	//Override toString
	@Override
	public String toString() {
		return super.toString() + ", Lab Name: " + labName + ", Calibration Date: " + calibrationDate;
	}
}
