package org.serch;
import java.util.Scanner;
//CORREO: "gmail"; CONTRASEÑA: "pan123"
public class PANCONTROL_CODIGO {
    static Scanner scan = new Scanner(System.in);
    final static int capacidadMax = 1000;
    static double presupuestoAsignado = 5000;
    static String[] nombres = new String[capacidadMax];
    static String[] correos = new String[capacidadMax];
    static String[] contrasenas = new String[capacidadMax];
    static String[] roles = new String[capacidadMax];
    static int totalUsuarios = 0;
    static int totalProductos = 0;
    static int totalInsumos = 0;
    static String[][] Productos = new String[capacidadMax][2];
    static String[][] Presupuestos = new String[capacidadMax][3];
    static double totalIngresos = 0;
    static double totalGastos = 0;
    static double[] ingresosProducto = new double[capacidadMax];
    static double[] gastosInsumo = new double[capacidadMax];
    private static double leerNumero(String mensaje) {
        double numero;
        while (true) {
            System.out.print(mensaje);
            if (scan.hasNextDouble()) {
                numero = scan.nextDouble();
                scan.nextLine();
                while (numero < 0) {
                    System.out.println("Error: Debe ingresar un número positivo.");
                    if (scan.hasNextDouble()) {
                        numero = scan.nextDouble();
                        scan.nextLine();
                    } else {
                        System.out.println("Error: Debe ingresar un número válido.");
                        scan.nextLine();
                    }
                }
                return numero;
            } else {
                System.out.println("Error: Debe ingresar un número válido.");
                scan.nextLine();
            }
        }
    }
    private static String leerNombre(String mensaje) {
        System.out.println(mensaje);
        while (true) {
            String nombre = scan.nextLine().trim();
            if (!nombre.isEmpty()) { return nombre; }
            else { System.out.print("Error: Ingrese nombre del producto: "); }
        }
    }
    private static boolean nombre_Existente (String nombre, String[][] productos) {
        boolean nombrepExistente = false;
        for (int j = 0; j < productos.length; j++) {
            if ((productos[j][0] != null) && productos[j][0].equals(nombre)) {
                nombrepExistente = true;
                break;
            }
        }
        return nombrepExistente;
    }
    private static void menu_inicio() {
        System.out.println("========================================");
        System.out.println("     PANCONTROL - PANADERÍA DON NICO    ");
        System.out.println("========================================");
        System.out.println("(1. Iniciar Sesión)");
        System.out.println("(2. Registrarse)");
        System.out.println("(3. Salir)");
        System.out.print("Seleccione una opción: ");
    }
    private static void inicio_sesion() {
        System.out.println(" --- INICIAR SESIÓN --- ");
        System.out.print("Ingrese correo electrónico: ");
        String correoIngresado = scan.nextLine();
        System.out.print("Ingrese contraseña: ");
        String passIngresada = scan.nextLine();
        int indice = -1;
        for (int i = 0; i < totalUsuarios; i++) {
            if (correos[i] != null && correos[i].equals(correoIngresado)) {
                indice = i;
                break;
            }
        }
        if (indice == -1) {
            System.out.println("Error: No existe una cuenta registrada con ese correo.");
        } else {
            if (contrasenas[indice].equals(passIngresada)) {
                System.out.println("Sesión iniciada.");
                if (roles[indice].equals("dueño")) {
                    Panel_Dueno(nombres[indice]);
                } else {
                    System.out.println("Usuario iniciado.");
                }
            } else {
                System.out.println("Error: Contraseña incorrecta.");
            }
        }
    }
    private static void registro_Usuario() {
        if (totalUsuarios >= capacidadMax) {
            System.out.println("Error: El sistema ha alcanzado el límite máximo de usuarios.");
            return;
        }
        System.out.println(" --- REGISTRO DE NUEVA CUENTA --- ");
        System.out.print("Ingrese su nombre completo: ");
        String nuevoNombre = scan.nextLine();
        System.out.print("Ingrese su correo electrónico: ");
        String nuevoCorreo = scan.nextLine();
        System.out.print("Ingrese su contraseña: ");
        String nuevaPass = scan.nextLine();
        if (nuevoNombre.isEmpty() || nuevoCorreo.isEmpty() || nuevaPass.isEmpty()) {
            System.out.println("Error: Todos los campos son obligatorios.");
            return;
        }
        boolean correoExistente = false;
        for (int i = 0; i < totalUsuarios; i++) {
            if (correos[i] != null && correos[i].equals(nuevoCorreo)) {
                correoExistente = true;
                break;
            }
        }
        if (correoExistente) {
            System.out.println("Error: Ya existe un registro con este correo.");
        } else {
            nombres[totalUsuarios] = nuevoNombre;
            correos[totalUsuarios] = nuevoCorreo;
            contrasenas[totalUsuarios] = nuevaPass;
            roles[totalUsuarios] = "cliente";
            totalUsuarios++;
            System.out.println("¡Registro exitoso! Ya puede iniciar sesión.");
        }
    }
    private static void Panel_Dueno(String nombreDueno) {
        int opcionDueno;
        do {
            System.out.println("========================================");
            System.out.println("       PANEL DEL DUEÑO (ADMIN)          ");
            System.out.println(" Bienvenid@, " + nombreDueno);
            System.out.println("========================================");
            System.out.println("1. Gestionar Inventario de Productos");
            System.out.println("2. Registrar Ingresos por Venta");
            System.out.println("3. Añadir presupuestos.");
            System.out.println("4. Registrar Gastos");
            System.out.println("5. Consultar Reportes Financieros");
            System.out.println("6. Cerrar Sesión");
            opcionDueno = (int) leerNumero("Seleccione una opción: ");
            switch (opcionDueno) {
                case 1 -> Inventario();
                case 2 -> registrar_Ingresos();
                case 3 -> Presupuesto();
                case 4 -> registrar_Gastos();
                case 5 -> reportes_Financieros(); // NUEVO
                case 6 -> System.out.println("Cerrando sesión de administrador...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcionDueno != 6);
    }
    private static void Inventario() {
        int opcion = 0;
        do {
            System.out.println(" --- INVENTARIO DE PRODUCTOS --- ");
            System.out.println("1. Registrar productos.");
            System.out.println("2. Visualizar inventario.");
            System.out.println("3. Modificar inventario.");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            if (scan.hasNextInt()) {
                opcion = scan.nextInt();
                scan.nextLine();
                switch (opcion) {
                    case 1 -> registro_Productos();
                    case 2 -> visualizar_Inventario();
                    case 3 -> modificar_Inventario();
                    case 4 -> System.out.println("Cerrando módulo de inventario...");
                    default -> System.out.println("Opción inválida.");
                }
            } else {
                System.out.println("Error: Ingrese un número válido.");
                scan.nextLine();
            }
        } while (opcion != 4);
    }
    private static void registro_Productos() {
        if (totalProductos >= capacidadMax) {
            System.out.println("Error: El sistema ha alcanzado el límite máximo de productos.");
            return;
        }
        int opcion;
        int opciona;
        String nombreProducto;
        double nuevoPrecio;
        do {
            int nuevosProductos = (int) leerNumero("Ingrese la cantidad de objetos que desea registrar: ");
            while (totalProductos + nuevosProductos > capacidadMax) { nuevosProductos = (int) leerNumero("Error: Esta cantidad excede la capacidad máxima. Intente de nuevo: "); }
            System.out.println("Se registrarán " + nuevosProductos + " nuevos productos, ahora existen " + (totalProductos + nuevosProductos) + " productos.");
            for (int i = 0; i < nuevosProductos; i++) {
                nombreProducto = leerNombre("Ingrese el nombre del producto " + (i + 1) + ": ");
                boolean nombrepExistente = nombre_Existente(nombreProducto, Productos);
                while (nombrepExistente) {
                    nombreProducto = leerNombre("Error: El nombre de este producto ya existe. Ingrese otro nombre: ");
                    nombrepExistente = nombre_Existente(nombreProducto, Productos);
                }
                Productos[totalProductos + i][0] = nombreProducto;
                nuevoPrecio = leerNumero("Ingrese su precio: $");
                Productos[totalProductos + i][1] = Double.toString(nuevoPrecio);
            }
            totalProductos = totalProductos + nuevosProductos;
            System.out.println("Registro exitoso!");
            opciona = (int)leerNumero("¿Desea visualizar el inventario? 1. SI 2. NO: ");
            while (opciona != 1 && opciona != 2) { opciona = (int)leerNumero("Error: Opción inválida. Inténtelo de nuevo: "); }
            if (opciona == 1) {visualizar_Inventario();}
            opcion = (int) leerNumero("Desea continuar? 1. SI 2. NO");
            while (opcion != 1 && opcion != 2) {opcion = (int)leerNumero("Error: Opción inválida. Inténtelo de nuevo: ");}
        } while (opcion == 1);
    }
    private static void visualizar_Inventario() {
        if (totalProductos == 0) {
            System.out.println("No hay productos registrados.");
            return;
        }
        System.out.println("PRODUCTO        PRECIO $");
        for (int i = 0; i < totalProductos; i++) {
            for (int j = 0; j < 2; j++) { System.out.print(Productos[i][j] + "          "); }
            System.out.println(" ");
        }
    }
    private static void modificar_Inventario () {
        int opcionb;
        if (Productos[0][0] == null) {
            System.out.println("No hay productos registrados.");
            return;
        }
        do {
            String nombreProducto = leerNombre("Ingrese el nombre del producto que desea modificar: ");
            boolean nombrepExistente = nombre_Existente(nombreProducto, Productos);
            while (!nombrepExistente) {
                nombreProducto = leerNombre("Error: Este nombre no existe. Ingrese otro nombre: ");
                nombrepExistente = nombre_Existente(nombreProducto, Productos);
            }
            int indice;
            for (int i = 0; i < totalProductos; i++) {
                if (Productos[i][0] != null && Productos[i][0].equals(nombreProducto)) {
                    indice = i;
                    System.out.println("Ha seleccionado el producto " + Productos[indice][0]);
                    System.out.println("¿Qué se desea modificar? 1. Nombre 2. Precio 3. Nada: ");
                    int opcion = scan.nextInt();
                    scan.nextLine();
                    switch (opcion) {
                        case 1 -> {
                            String nuevoProducto = leerNombre("Ingrese el nuevo nombre del producto: ");
                            while (nombre_Existente(nuevoProducto, Productos)) { nuevoProducto = leerNombre("Ese nombre ya existe. Ingrese otro nombre:"); }
                            Productos[indice][0] = nuevoProducto;
                        }
                        case 2 -> {
                            double nuevoPrecio = leerNumero("Ingrese el nuevo precio del producto: $");
                            Productos[indice][1] = Double.toString(nuevoPrecio);
                        }
                        case 3 -> System.out.println("Cancelando acción...");
                        default -> System.out.println("Opción no válida. Intente de nuevo.");
                    }
                }
            }
            opcionb = (int) leerNumero("¿Desea realizar algo más? 1. SI 2. NO");
            while (opcionb != 1 && opcionb != 2) { opcionb = (int) leerNumero("Error: Opción inválida. Inténtelo de nuevo: "); }
        } while (opcionb != 2);
    }
    private static void registrar_Ingresos () {
        System.out.println(" ---- REGISTRO DE INGRESOS ---- ");
        if (Productos[0][0] == null) {
            System.out.println("No hay productos registrados.");
            return;
        }
        int opcionb;
        double venta = 0;
        do {
            String nombreProducto = leerNombre("Ingrese el nombre del producto: ");
            boolean nombrepExistente = nombre_Existente(nombreProducto, Productos);
            while (!nombrepExistente) {
                nombreProducto = leerNombre("Error: Este nombre no existe. Ingrese otro nombre: ");
                nombrepExistente = nombre_Existente(nombreProducto, Productos);
            }
            int indice;
            for (int i = 0; i < totalProductos; i++) {
                if (Productos[i][0] != null && Productos[i][0].equals(nombreProducto)) {
                    indice = i;
                    System.out.println("Ha seleccionado el producto " + Productos[indice][0]);
                    int cantidad = (int) leerNumero("Ingrese la cantidad de estos productos que se vendieron: ");
                    venta = (Double.parseDouble(Productos[i][1])) * cantidad;
                    ingresosProducto[i] = ingresosProducto[i] + venta;
                    totalIngresos = totalIngresos + venta;
                }
            }
            System.out.println("El total de la venta es: $" + venta);
            presupuestoAsignado += venta;
            System.out.println("El presupuesto disponible ahora es de: $" + presupuestoAsignado);
            opcionb = (int) leerNumero("¿Desea realizar algo más? 1. SI 2. NO");
            while (opcionb != 1 && opcionb != 2) { opcionb = (int) leerNumero("Error: Opción inválida. Inténtelo de nuevo: "); }
        } while (opcionb != 2);
    }
    private static void Presupuesto() {
        int opcion = 0;
        do {
            System.out.println(" --- PRESUPUESTOS --- ");
            System.out.println("1. Registrar precios de insumos.");
            System.out.println("2. Visualizar inventario de precios.");
            System.out.println("3. Modificar presupuestos e inventario de precios.");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            if (scan.hasNextInt()) {
                opcion = scan.nextInt();
                scan.nextLine();
                switch (opcion) {
                    case 1 -> registro_Presupuesto();
                    case 2 -> visualizar_Presupuesto();
                    case 3 -> modificar_Presupuesto();
                    case 4 -> System.out.println("Cerrando módulo de presupuestos...");
                    default -> System.out.println("Opción inválida.");
                }
            } else {
                System.out.println("Error: Ingrese un número válido.");
                scan.nextLine();
            }
        } while (opcion != 4);
    }
    private static void registro_Presupuesto() {
        if (totalInsumos >= capacidadMax) {
            System.out.println("Error: El sistema ha alcanzado el límite máximo de productos.");
            return;
        }
        int opcion;
        int opciona;
        String nombreProducto;
        double nuevoPrecio;
        double nuevoPresupuesto;
        do {
            int nuevosProductos = (int) leerNumero("Ingrese la cantidad de objetos que desea registrar: ");
            while (totalInsumos + nuevosProductos > capacidadMax) { nuevosProductos = (int) leerNumero("Error: Esta cantidad excede la capacidad máxima. Intente de nuevo: "); }
            System.out.println("Se registrarán " + nuevosProductos + " nuevos insumos, ahora existen " + (totalInsumos + nuevosProductos) + " insumos.");
            for (int i = 0; i < nuevosProductos; i++) {
                nombreProducto = leerNombre("Ingrese el nombre del insumo " + ((totalInsumos + i) + 1) + ": ");
                boolean nombrepExistente = nombre_Existente(nombreProducto, Presupuestos);
                while (nombrepExistente) {
                    nombreProducto = leerNombre("Error: El nombre de este producto ya existe. Ingrese otro nombre: ");
                    nombrepExistente = nombre_Existente(nombreProducto, Presupuestos);
                }
                Presupuestos[totalInsumos + i][0] = nombreProducto;
                nuevoPrecio = leerNumero("Ingrese su precio: $");
                Presupuestos[totalInsumos + i][1] = Double.toString(nuevoPrecio);
                nuevoPresupuesto = leerNumero("Ingrese el presupuesto asignado a este insumo: $");
                Presupuestos[totalInsumos + i][2] = Double.toString(nuevoPresupuesto);
            }
            totalInsumos = totalInsumos + nuevosProductos;
            System.out.println("Registro exitoso!");
            opciona = (int)leerNumero("¿Desea visualizar el inventario? 1. SI 2. NO: ");
            while (opciona != 1 && opciona != 2) {opciona = (int)leerNumero("Error: Opción inválida. Inténtelo de nuevo: ");}
            if (opciona == 1) { visualizar_Presupuesto(); }
            opcion = (int) leerNumero("Desea continuar? 1. SI 2. NO");
            while (opcion != 1 && opcion != 2) {opcion = (int)leerNumero("Error: Opción inválida. Inténtelo de nuevo: ");}
        } while (opcion == 1);
    }
    private static void visualizar_Presupuesto() {
        if (totalInsumos == 0) {
            System.out.println("No hay insumos registrados.");
            return;
        }
        System.out.println("INSUMO      PRECIO      PRESUPUESTO");
        for (int i = 0; i < totalInsumos; i++) {
            for (int j = 0; j < 3; j++) { System.out.print(Presupuestos[i][j] + "           "); }
            System.out.println(" ");
        }
    }
    private static void modificar_Presupuesto () {
        int opcionb;
        if (Presupuestos[0][0] == null) {
            System.out.println("No hay presupuestos registrados");
            return;
        }
        do {
            String nombreProducto = leerNombre("Ingrese el nombre del insumo que desea modificar: ");
            boolean nombrepExistente = nombre_Existente(nombreProducto, Presupuestos);
            while (!nombrepExistente) {
                nombreProducto = leerNombre("Error: Este nombre no existe. Ingrese otro nombre: ");
                nombrepExistente = nombre_Existente(nombreProducto, Presupuestos);
            }
            int indice;
            for (int i = 0; i < totalInsumos; i++) {
                if (Presupuestos[i][0] != null && Presupuestos[i][0].equals(nombreProducto)) {
                    indice = i;
                    System.out.println("Ha seleccionado el insumo " + Presupuestos[indice][0]);
                    System.out.println("¿Qué se desea modificar? 1. Nombre 2. Precio 3. Presupuesto 4. Nada: ");
                    int opcion = scan.nextInt();
                    scan.nextLine();
                    switch (opcion) {
                        case 1 -> {
                            String nuevoProducto = leerNombre("Ingrese el nuevo nombre del insumo: ");
                            while (nombre_Existente(nuevoProducto, Presupuestos)) { nuevoProducto = leerNombre("Ese nombre ya existe. Ingrese otro nombre:"); }
                            Presupuestos[indice][0] = nuevoProducto;
                        }
                        case 2 -> {
                            double nuevoPrecio = leerNumero("Ingrese el nuevo precio del insumo: ");
                            Presupuestos[indice][1] = Double.toString(nuevoPrecio);
                        }
                        case 3 -> {
                            double nuevoPresupuesto = leerNumero("Ingrese el nuevo presupuesto: ");
                            Presupuestos[indice][2] = Double.toString(nuevoPresupuesto);
                        }
                        case 4 -> System.out.println("Cancelando acción...");
                        default -> System.out.println("Opción no válida. Intente de nuevo.");
                    }
                }
            }
            opcionb = (int) leerNumero("¿Desea realizar algo más? 1. SI 2. NO");
            while (opcionb != 1 && opcionb != 2) { opcionb = (int) leerNumero("Error: Opción inválida. Inténtelo de nuevo: "); }
        } while (opcionb != 2);
    }
    private static void registrar_Gastos() {
        System.out.println(" ---- REGISTRO DE GASTOS ---- ");
        if (Presupuestos[0][0] == null) {
            System.out.println("No hay presupuestos registrados");
            return;
        }
        int opcionb;
        double compra = 0;
        do {
            String nombreProducto = leerNombre("Ingrese el nombre del insumo: ");
            boolean nombrepExistente = nombre_Existente(nombreProducto, Presupuestos);
            while (!nombrepExistente) {
                nombreProducto = leerNombre("Error: Este nombre no existe. Ingrese otro nombre: ");
                nombrepExistente = nombre_Existente(nombreProducto, Presupuestos);
            }
            for (int i = 0; i < totalInsumos; i++) {
                if (Presupuestos[i][0] != null && Presupuestos[i][0].equals(nombreProducto)) {
                    System.out.println("Ha seleccionado el insumo " + Presupuestos[i][0]);
                    int cantidad = (int) leerNumero("Ingrese la cantidad comprada: ");
                    double precio = Double.parseDouble(Presupuestos[i][1]);
                    double presupuestoInsumo = Double.parseDouble(Presupuestos[i][2]);
                    compra = precio * cantidad;
                    System.out.println("Costo total de la compra: $" + compra);
                    boolean excedeInsumo = compra > presupuestoInsumo;
                    boolean excedeGeneral = compra > presupuestoAsignado;
                    if (excedeInsumo || excedeGeneral) {
                        System.out.println("*** ADVERTENCIA ***");
                        if (excedeInsumo) {
                            System.out.println("La compra excede el presupuesto asignado al insumo.");
                            System.out.println("Disponible: $" + presupuestoInsumo);
                        }
                        if (excedeGeneral) {
                            System.out.println("La compra excede el presupuesto total disponible.");
                            System.out.println("Disponible: $" + presupuestoAsignado);
                        }
                        int confirmar = (int) leerNumero("¿Desea registrar la compra de todos modos? " + "1.SI 2.NO: ");
                        while (confirmar != 1 && confirmar != 2) {confirmar = (int)leerNumero("Error: Opción inválida. Inténtelo de nuevo: ");}
                        if (confirmar != 1) {
                            System.out.println("Compra cancelada...");
                            break;
                        }
                    }
                    presupuestoInsumo -= compra;
                    Presupuestos[i][2] = Double.toString(presupuestoInsumo);
                    presupuestoAsignado -= compra;
                    gastosInsumo[i] = gastosInsumo[i] + compra;
                    totalGastos = totalGastos + compra;
                    System.out.println("Compra registrada correctamente.");
                    System.out.println("Presupuesto restante del insumo: $" + presupuestoInsumo);
                    System.out.println("Presupuesto total actual: $" + presupuestoAsignado);
                    System.out.println("Presupuesto total disponible: $" + presupuestoAsignado);
                    System.out.println("Presupuesto asignado al insumo: $" + Presupuestos[i][2]);
                    break;
                }
            }
            opcionb = (int) leerNumero("¿Desea registrar otra compra? 1.SI 2.NO: ");
            while (opcionb != 1 && opcionb != 2) {opcionb = (int)leerNumero("Error: Opción inválida. Inténtelo de nuevo: ");}
        } while (opcionb == 1);
    }
    private static void reportes_Financieros() {
        int opcion = 0;
        do {
            System.out.println(" ----- REPORTES FINANCIEROS ----- ");
            System.out.println("1. Resumen general.");
            System.out.println("2. Ranking de productos por ingresos.");
            System.out.println("3. Ranking de insumos por gasto.");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            if (scan.hasNextInt()) {
                opcion = scan.nextInt();
                scan.nextLine();
                switch (opcion) {
                    case 1 -> resumen_General();
                    case 2 -> ranking_Productos();
                    case 3 -> ranking_Insumos();
                    case 4 -> System.out.println("Cerrando módulo de reportes...");
                    default -> System.out.println("Opción inválida.");
                }
            } else {
                System.out.println("Error: Ingrese un número válido.");
                scan.nextLine();
            }
        } while (opcion != 4);
    }
    private static void resumen_General() {
        double utilidad = totalIngresos - totalGastos;
        System.out.println("========================================");
        System.out.println("          RESUMEN FINANCIERO            ");
        System.out.println("========================================");
        System.out.println("Total de ingresos por ventas: $" + totalIngresos);
        System.out.println("Total de gastos en insumos:   $" + totalGastos);
        if (utilidad >= 0) { System.out.println("Ganancia: $" + utilidad);
        } else { System.out.println("Pérdida: $" + (-utilidad)); }
        System.out.println("Presupuesto disponible: $" + presupuestoAsignado);
    }
    private static void ordenar_Burbuja(double[] valores, int[] indices, int n) {
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (valores[indices[j]] < valores[indices[j + 1]]) {
                    int temporal = indices[j];
                    indices[j] = indices[j + 1];
                    indices[j + 1] = temporal;
                }
            }
        }
    }
    private static void ranking_Productos() {
        if (totalProductos == 0) {
            System.out.println("No hay productos registrados.");
            return;
        }
        int[] orden = new int[totalProductos];
        for (int i = 0; i < totalProductos; i++) { orden[i] = i; }
        ordenar_Burbuja(ingresosProducto, orden, totalProductos);
        System.out.println(" --- PRODUCTOS MÁS VENDIDOS (por ingresos) --- ");
        for (int i = 0; i < totalProductos; i++) { System.out.println((i + 1) + ". " + Productos[orden[i]][0] + " - $" + ingresosProducto[orden[i]]); }
    }
    private static void ranking_Insumos() {
        if (totalInsumos == 0) {
            System.out.println("No hay insumos registrados.");
            return;
        }
        int[] orden = new int[totalInsumos];
        for (int i = 0; i < totalInsumos; i++) { orden[i] = i; }
        ordenar_Burbuja(gastosInsumo, orden, totalInsumos);
        System.out.println(" --- INSUMOS CON MÁS GASTO --- ");
        for (int i = 0; i < totalInsumos; i++) { System.out.println((i + 1) + ". " + Presupuestos[orden[i]][0] + " - $" + gastosInsumo[orden[i]]); }
    }
    public static void main(String[] args) {
        nombres[0] = "Crispín Mendoza";
        correos[0] = "gmail";
        contrasenas[0] = "pan123";
        roles[0] = "dueño";
        totalUsuarios++;
        int opcion = 0;
        do {
            menu_inicio();
            if (scan.hasNextInt()) {
                opcion = scan.nextInt();
                scan.nextLine();
            } else {
                System.out.println("Error: Ingrese un número válido.");
                scan.nextLine();
                continue;
            }
            switch (opcion) {
                case 1 -> inicio_sesion();
                case 2 -> registro_Usuario();
                case 3 -> System.out.println("Saliendo del sistema PanControl...");
                default -> System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 3);
    }
}
