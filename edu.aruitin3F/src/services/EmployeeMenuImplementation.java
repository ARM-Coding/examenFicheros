package services;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import controllers.Start;
import entities.Sales;

/**
 * From this class we show the employee menu and read the option the user selected
 * @author ARM
 */
public class EmployeeMenuImplementation implements MenuInterface {

	@Override
	public void showMenu() {
		
		System.out.println("< Menú Empleados >");
		System.out.println("1. Cálculo Total de Ventas Diario.");
		System.out.println("2. Añadir Venta.");
		
	}

	@Override
	public byte selectMenuOption() {
		
		System.out.println("Selección: ");
		
		byte userOption = Start.sc.nextByte();
		
		return userOption;
	}
	
	/**
	 * This method controls the logic of the employee's menu,
	 * redirecting them to the correct functionality they chose
	 * @author ARM
	 */
	public void employeeUserMenu() {
				
		showMenu();
		byte employeeUserOption = selectMenuOption();
		
		switch (employeeUserOption) {
		case 1:
			calculateDailySales();
			break;
		case 2:
			addSale();
			break;
		default:
			System.out.println("La opción no es válida, volviendo al menú principal.");
			break;
		}
		
	}
	
	/**
	 * This method creates a new sale, filling all the necessary properties of a sale
	 * @author ARM
	 */
	public void addSale() {
		
		Sales sl = new Sales();
		
		System.out.println("Introduzca el importe de la venta realizada: ");
		sl.setImportValue(Start.sc.nextInt());
		
		// We generate the id for the sale
		saleIdGenerator(sl);
		
		// Once finished, we add the sale to the list of sales
		Start.salesList.add(sl);
		
	}
	
	/**
	 * This methods assigns a specific ID to a given sale depending on
	 * if the list of sales is empty or not
	 * @author ARM
	 */
	public void saleIdGenerator(Sales sl) {
		
		if (Start.salesList.isEmpty()) { // If empty, we give a generic first ID (1)
			sl.setId(1);
		} else {
			int newId = (Start.salesList.getLast().getId() + 1); // Otherwise, we get the last ID on the list, and add 1 to that ID to get the new one
			sl.setId(newId);
		}
		
	}
	
	/**
	 * This method does all the calculations in order to gather all the sales
	 * done in a specific day specified by the user, add up all the profits
	 * and get the time that passed between the first sale that day and the last one
	 * @author ARM
	 */
	public void calculateDailySales() {
		
		System.out.println("Introduzca una fecha en el formato 'dd-MM-yyyy': ");
		String userDate = Start.sc.next();
		
		String dateParts[] = userDate.split("-");
		
		userDate = dateParts[2].concat("-")
				.concat(dateParts[1].concat("-")
				.concat(dateParts[0]));
		
		LocalDate parsedDate = LocalDate.parse(userDate);
		
		// Tracking data
		int totalAmountGained = 0;
		List<Sales> salesOfThatDay = new ArrayList<>();
		boolean salesExist = false;
		
		for (Sales sl : Start.salesList) {
			
			LocalDate saleDate = sl.getDateOfSale().toLocalDate();
			
			if (saleDate.equals(parsedDate)) {
				totalAmountGained += sl.getImportValue();
				salesOfThatDay.add(sl);
				salesExist = true;
			}
			
		}
		
		if (salesExist) {
		
			LocalTime firstSaleOfDay = salesOfThatDay.getFirst().getDateOfSale().toLocalTime();
			int firstHours = firstSaleOfDay.getHour();
			int firstMinutes = firstSaleOfDay.getMinute();
			int firstSeconds = firstSaleOfDay.getSecond();
			
			LocalTime lastSaleOfDay = salesOfThatDay.getLast().getDateOfSale().toLocalTime();
			int lastHours = lastSaleOfDay.getHour();
			int lastMinutes = lastSaleOfDay.getMinute();
			int lastSeconds = lastSaleOfDay.getSecond();
			
			int timeBetweenHours = lastHours - firstHours;
			int timeBetweenMinutes = lastMinutes - firstMinutes;
			int timeBetweenSeconds = lastSeconds - firstSeconds;
			
			System.out.println("Total ventas: " + totalAmountGained + " euros\n"
					+ "Tiempo transcurrido: " + timeBetweenHours + " horas "
					+ timeBetweenMinutes + " minutos "
					+ timeBetweenSeconds + " segundos");
		
		} else {
			System.out.println("No existen ventas ese día.");
		}
		
		// We clear all the necessary variables and data used for tracking
		salesOfThatDay.clear();
		totalAmountGained = 0;
		salesExist = false;
		
	}

}
