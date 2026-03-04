package controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import entities.Orders;
import entities.Sales;
import services.EmployeeMenuImplementation;
import services.MainMenuImplementation;
import services.ManagerMenuImplementation;

/**
 * This is the Start class, this is where program starts its runtime
 * @author ARM
 */
public class Start {
	
	public static Scanner sc = new Scanner(System.in);
	public static List<Sales> salesList = new ArrayList<>();
	public static List<Orders> ordersList = new ArrayList<>();

	/**
	 * From here we control what functionalities have to be called at what moment and at what point
	 * of the runtime we're at in any given moment
	 * @param args
	 * @author ARM
	 */
	public static void main(String[] args) {
		
		MainMenuImplementation mmi = new MainMenuImplementation();
		EmployeeMenuImplementation emi = new EmployeeMenuImplementation();
		ManagerMenuImplementation mmi2 = new ManagerMenuImplementation();
		
		boolean isMenuClosed = false;
		
		do {
			
			mmi.showMenu();
			
			byte startUserOption = mmi.selectMenuOption();
			
			switch (startUserOption) {
			case 1:
				mmi2.managerUserMenu();
				break;
			case 2:
				emi.employeeUserMenu();
				break;
			case 3:
				System.out.println("Cerrando la aplicación...");
				isMenuClosed = true;
				break;
			default:
				System.out.println("La opción no es válida, por favor, escoja una opción válida.");
				break;
			}
			
		} while (!isMenuClosed);
		
		sc.close();

	}

}
