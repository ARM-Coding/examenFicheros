package services;

import controllers.Start;

/**
 * This class is used for showing the main menu to the user and letting them select
 * one of the options presented within it
 * @author ARM
 */
public class MainMenuImplementation implements MenuInterface {

	@Override
	public void showMenu() {
		
		System.out.println("< Menú Principal >");
		System.out.println("1. Menú Gerencia.");
		System.out.println("2. Menú Empleados.");
		System.out.println("3. Cerrar aplicación.");
		
	}

	@Override
	public byte selectMenuOption() {
		
		System.out.println("Selección: ");
		
		byte userOption = Start.sc.nextByte();
		
		return userOption;
	}

}
