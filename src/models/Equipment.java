package models;

public class Equipment {
	
	private String assetId;
	private String name;
	private String brand;
	private boolean isAvailable;
	private String category;
	
	// Constructor
	public Equipment(String assetId, String name, String brand, boolean isAvailable, String category) {
		this.assetId= assetId;
		this.name = name;
		this.brand = brand;
		this.isAvailable = isAvailable;
		this.category = category;
		}
	
	//Getters and Setters
	public String getassetId() {
		return assetId;
	}
	public void setAssetId(String assetId) {
		this.assetId = assetId;
	}
	
	public String getName() {
	return name;	
	}
	public void setName(String name) {
		this.name = name;
	}
	
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	
	public boolean isAvailable() {
		return isAvailable;
	}
	public void setAvailable(boolean available) {
		isAvailable = available;
	}
	
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	
	// toString method
	@Override
	public String toString() {
		return "Equipment{" + "assetId='" + assetId + '\'' + ", name='" + name + '\'' + ",brand='" + brand + '\'' + ", isAvailable=" + isAvailable + ", category='" + category + '\'' + '}';
		}
	
	//equal method(compare by assetId)
	@Override
	public boolean equals(Object obj) {
		if(this == obj) 
			return true;
		
		if(obj == null || getClass() != obj.getClass())
			return false;
		
		Equipment other = (Equipment) obj;
		return assetId.equals(other.assetId);
	}
}

// task 2 Extended 
public class Equipment extends InventoryItem {
	private String brand;
	private String assetId;
	private int warrantyMonths;
	
	//Constructor
	public Equipment(String id, String name, boolean isAvailable, String brand, String assetId, int warrantyMonths) {
		super(id, name, isAvailable);
		this.brand = brand;
		thid.assetId = assetId;
		this.warrantyMonths = warrantyMonths;
	}
	
	// Implement abstract method
	@Override
	public String getItemType() {
		return "Equipment";
	}
	
	// Getters and Setters
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	
	public String getAssetId() {
		return assetId;
	}
	public void setAssetId(String assetId) {
		this.assetId = assetId;
	}
	
	public int getWarrantyMonths() {
		return warrantyMonths;
	}
	public void setWarrantyMonths(int warrantyMonths) {
		this.warrantyMonths = warrantyMonths;
	}
	
	// override toString
	@Override
	public String toString() {
		return super.toString() + ", Brand: " + brand + ",AssetId: " + assetId + ", warranty (months): " + warrantyMonths;
	}
}
