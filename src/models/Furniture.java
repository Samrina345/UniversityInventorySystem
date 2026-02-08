package models;

public class Furniture extends InventoryItem  {
	private String roomNumber;
	private String material;
	
	//Constructor
	public Furniture(String id, String name, boolean isAvailable, String roomNumber, String material) {
		super(id, name, isAvailable);
		this.roomNumber = roomnumber;
		this.material = material;
	}
	
	//Implement abstract method
	@Override
	public String getItemType() {
		return "Furniture";
	}
	
	// Getters and setters
	public String getroomNumber() {
		return roomNumber;
	}
	public void setRoomNumber(String roomNumber) {
		this.roomNumber = roomNumber;
	}
	
	public String getMaterail() {
		return material;
	}
	public void setMaterail(String material) {
		this.materail = material;
	}
	
	//Override toString
	public String toString() {
		return super.toString() + ", room Num ber: " + roomNumber +", material: " + material;
	}
	}
