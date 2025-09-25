package com.tuempresa.facturacion_armando_leon.run;

import org.openxava.util.*;

/**
 * Ejecuta esta clase para arrancar la aplicación.
 *
 * Con OpenXava Studio/Eclipse: Botón derecho del ratón > Run As > Java Application
 */

public class facturacion_armando_leon {

	public static void main(String[] args) throws Exception {
		DBServer.start("facturacion_armando_leon-db"); // Para usar tu propia base de datos comenta esta línea y configura src/main/webapp/META-INF/context.xml
		AppServer.run("facturacion_armando_leon"); // Usa AppServer.run("") para funcionar en el contexto raíz
	}

}
