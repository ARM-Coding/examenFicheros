package entities;

import java.time.LocalDateTime;


/**
 * This is our Sales entity, that stores an id, the value of the sale,
 * and the exact time the transaction happened
 * @author ARM
 */
public class Sales {
	
	// Properties
	private int id;
	private int importValue;
	private LocalDateTime dateOfSale = LocalDateTime.now();
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getImportValue() {
		return importValue;
	}
	public void setImportValue(int importValue) {
		this.importValue = importValue;
	}
	public LocalDateTime getDateOfSale() {
		return dateOfSale;
	}
	
	
	
}
