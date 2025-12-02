package Loggers1;

import java.util.logging.*;


public class MainLoggerBasic {

	public static void main(String[] args) {
		
		//Crear el logger directamente aquí
		Logger logger = Logger.getLogger(MainLoggerBasic.class.getName());
		
		//Evitar la duplicacion quitando el useParent
		logger.setUseParentHandlers(false);
		
		//Crear ConsoleHander y 
		ConsoleHandler consoleHandler = new ConsoleHandler();
		logger.addHandler(consoleHandler);
		
		//Seteamos el nivel del handler y del logger
		consoleHandler.setLevel(Level.INFO);
		logger.setLevel(Level.INFO);
		
	}

}
