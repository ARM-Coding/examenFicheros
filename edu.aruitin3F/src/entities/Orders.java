package entities;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 * This is our Orders entity, which stores
 * @author ARM
 */
public class Orders {
	
	// Properties
	private ArrayList<String> product; // Stores both an ID and the name of the product
	private int quantity;
	LocalDate plannedDelivery;
	
	public ArrayList<String> getProduct() {
		return product;
	}
	public void setProduct(ArrayList<String> product) {
		this.product = product;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public LocalDate getPlannedDelivery() {
		return plannedDelivery;
	}
	public void setPlannedDelivery(LocalDate plannedDelivery) {
		this.plannedDelivery = plannedDelivery;
	}
	
}
