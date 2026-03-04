package services;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;



import controllers.Start;
import entities.Orders;
import entities.Sales;

/**
 * From this class we show the manager menu and read the option the user selected
 * @author ARM
 */
public class ManagerMenuImplementation implements MenuInterface {

	@Override
	public void showMenu() {
		
		System.out.println("< Menú Gerencia >");
		System.out.println("1. Escribir en Fichero todas las ventas del día.");
		System.out.println("2. Crear nuevo pedido para Proveedores.");
		
	}

	@Override
	public byte selectMenuOption() {
		
		System.out.println("Selección: ");
		
		byte userOption = Start.sc.nextByte();
		
		return userOption;
	}
	
	/**
	 * This method controls the logic of the manager's menu,
	 * redirecting them to the correct functionality they chose
	 * @author ARM
	 */
	public void managerUserMenu() {
		
		showMenu();
		byte managerUserOption = selectMenuOption();
		
		switch (managerUserOption) {
		case 1:
			showSalesOfADay();
			break;
		case 2:
			createSuppliersOrders();
			break;
		default:
			System.out.println("La opción no es válida, volviendo al menú principal.");
			break;
			
		}
		
	}
	
	/**
	 * This methods both prints to the console and stores all the different sales
	 * that happened in a specific day (specified by the user) in a log file
	 * @author ARM
	 */
	public void showSalesOfADay() {
		
		System.out.println("Introduzca una fecha en el formato 'dd-MM-yyyy': ");
		String userDate = Start.sc.next();
		
		String dateParts[] = userDate.split("-");
		
		userDate = dateParts[2].concat("-")
				.concat(dateParts[1].concat("-")
				.concat(dateParts[0]));
		
		LocalDate parsedDate = LocalDate.parse(userDate);
		
		Path logFile = Path.of(dateParts[0] + dateParts[1] + dateParts[2] + ".txt");
		
		try {
			Files.deleteIfExists(logFile);
		} catch (IOException ee) {
			System.err.println("Se ha intentado borrar el archivo log, pero no existía. " + ee.getMessage());
		}
		
		// Tracking data
		List<Sales> salesOfThatDay = new ArrayList<>();
		boolean salesExist = false;
		
		for (Sales sl : Start.salesList) {
			
			LocalDate saleDate = sl.getDateOfSale().toLocalDate();
			
			if (saleDate.equals(parsedDate)) {
				salesOfThatDay.add(sl);
				salesExist = true;
			}
			
		}
		
		if (salesExist) {
		
			for (Sales sl2 : salesOfThatDay) {
				
				int saleDay = sl2.getDateOfSale().getDayOfMonth();
				int saleMonth = sl2.getDateOfSale().getMonthValue();
				int saleYear = sl2.getDateOfSale().getYear();
				int saleHour = sl2.getDateOfSale().getHour();
				int saleMinute = sl2.getDateOfSale().getMinute();
				int saleSecond = sl2.getDateOfSale().getSecond();
				
				System.out.println("..........\n"
						+ "Venta número: " + sl2.getId() + "\n"
						+ "Euros: " + sl2.getImportValue() + " euros\n"
						+ "Instante de compra: " + saleDay + "-"
						+ saleMonth + "-" + saleYear + " " + saleHour
						+ ":" + saleMinute + ":" + saleSecond);
				
				try {
					
					Files.writeString(logFile, "..........\n"
							+ "Venta número: " + sl2.getId() + "\n"
							+ "Euros: " + sl2.getImportValue() + " euros\n"
							+ "Instante de compra: " + saleDay + "-"
							+ saleMonth + "-" + saleYear + " " + saleHour
							+ ":" + saleMinute + ":" + saleSecond + "\n", 
							StandardOpenOption.CREATE, StandardOpenOption.APPEND);
					
				} catch (IOException e) {
					System.err.println("Ha habido un error con el archivo: " + e.getMessage());
				}
				
			}
			
		} else {
			System.out.println("No existen ventas ese día.");
		}
		
	}
	
	/**
	 * 
	 * @author ARM
	 */
	public void createSuppliersOrders() {
		
		Orders or = new Orders();
		List<String> newProduct = new ArrayList<>();
		
		if (Start.ordersList.isEmpty()) {
			System.out.println("Id -> 1 (el programador se ha quedado sin tiempo, pero el programa no peta :S)");
		} else {
			System.out.println("La id sería la id del último producto en el último pedido + 1 (nunca deberías de poder leer esto en ejecución)");
		}
		
//		System.out.println("Introduzca el nombre del producto: ");
		
		
	}
	
}
