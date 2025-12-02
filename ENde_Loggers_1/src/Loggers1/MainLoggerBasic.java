package Loggers1;

import java.io.IOException;
import java.util.logging.*;


public class MainLoggerBasic {

	public static void main(String[] args) throws IOException {
		/*
		 * Para hacer que aparezca en consola
		 */
//		//Crear el logger directamente aquí
//		Logger logger = Logger.getLogger(MainLoggerBasic.class.getName());
//		
//		//Evitar la duplicacion quitando el useParent
//		logger.setUseParentHandlers(false);
//		
//		//Crear ConsoleHander y 
//		ConsoleHandler consoleHandler = new ConsoleHandler();
//		logger.addHandler(consoleHandler);
//		
//		//Seteamos el nivel del handler y del logger
//		consoleHandler.setLevel(Level.INFO);
//		logger.setLevel(Level.INFO);
//		
//		logger.info("Inicio del programa básico");
//		Calculator calc = new Calculator();
//		
//		//Usar loggers antes y despues de cada operación
//		logger.info("Se calculan los números 3 y 4, suma");
//		double r1 = calc.add(3, 4);
//		logger.info("Se ha calculado la suma y es: " + r1);
//		
//		logger.info("Se van a calcular 5 menos 2");
//		double r2 = calc.sub(5, 2);
//		logger.info("Se han calculado y es de: " + r2);
//		
//		logger.info("Se van a calcular la munltiplicacion de 3 por 3");
//		double r3 = calc.mul(3, 3);
//		logger.info("Se han calculado y el resultado es de: " + r3);
//		
//		logger.info("Se van a calular la division de " + r3 + " y " + r2);
//		try {
//			double r4 = calc.div(r3, r2);
//			logger.info("El resultado es de: " + r4);
//		} catch (ArithmeticException e) {
//			logger.severe("Error de division: " + e.getMessage());
//		}
//		logger.info("Fin del programa");
		/*
		 * Para hacer que aparezca en fichero
		 */
		
		Logger logger = Logger.getLogger(MainLoggerBasic.class.getName());
		logger.setUseParentHandlers(false);
		FileHandler fHandler = new FileHandler("./ficheroLog.log");
		logger.addHandler(fHandler);
		
		fHandler.setLevel(Level.INFO);
		logger.setLevel(Level.INFO);
		logger.config("Configuracion concluida");
		
		Calculator calc = new Calculator();
		
		//Usar loggers antes y despues de cada operación
		logger.info("Se calculan los números 3 y 4, suma");
		double r1 = calc.add(3, 4);
		logger.info("Se ha calculado la suma y es: " + r1);
		
		logger.info("Se van a calcular 5 menos 2");
		double r2 = calc.sub(5, 2);
		logger.info("Se han calculado y es de: " + r2);
		
		logger.info("Se van a calcular la munltiplicacion de 3 por 3");
		double r3 = calc.mul(3, 3);
		logger.info("Se han calculado y el resultado es de: " + r3);
		
		logger.info("Se van a calular la division de " + r3 + " y " + r2);
		try {
			double r4 = calc.div(r3, r2);
			logger.info("El resultado es de: " + r4);
		} catch (ArithmeticException e) {
			logger.severe("Error de division: " + e.getMessage());
		}
		logger.info("Fin del programa");
		
	}

}
