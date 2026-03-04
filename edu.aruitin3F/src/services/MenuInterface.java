package services;

/**
 * @author ARM
 */
public interface MenuInterface {
	
	/**
	 * This method shows a menu with options on screen 
	 * @author ARM
	 */
	public void showMenu();
	
	/**
	 * This method allows the user to choose an option from a given menu
	 * @return a byte value, the option selected by the user
	 * @author ARM
	 */
	public byte selectMenuOption();
	
}
