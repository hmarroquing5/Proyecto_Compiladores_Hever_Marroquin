import generated.*;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;
import java.io.FileWriter;
import java.io.IOException;

public class HomeScriptCustomVisitor extends HomeScriptBaseVisitor<Object> {
    private Map<String, Integer> tablaSimbolos = new HashMap<>();
    // Mapa inverso para obtener el nombre de la habitación a partir de su ID numérico
    private Map<Integer, String> nombreHabitaciones = new HashMap<>();
    // Lista para almacenar las instrucciones de código objeto generadas
    private List<String> codigoGenerado = new ArrayList<>();

    public HomeScriptCustomVisitor() {
        // --- PRECARGA DE VARIABLES DE ENTORNO (SENSORES) ---
        tablaSimbolos.put("hora", 18);
        tablaSimbolos.put("temperatura", 25);

        // --- PRECARGA DE CONSTANTES DE ENTORNO (HABITACIONES/ZONAS) ---
        registrarZona("cuarto_principal", 10);
        registrarZona("cuarto_invitados", 11);
        tablaSimbolos.put("sala", 12); nombreHabitaciones.put(12, "sala");
        tablaSimbolos.put("comedor", 13); nombreHabitaciones.put(13, "comedor");
        tablaSimbolos.put("cocina", 14); nombreHabitaciones.put(14, "cocina");
        tablaSimbolos.put("pasillo", 15); nombreHabitaciones.put(15, "pasillo");
        tablaSimbolos.put("gradas", 16); nombreHabitaciones.put(16, "gradas");
        tablaSimbolos.put("baño_principal", 17); nombreHabitaciones.put(17, "baño_principal");
        tablaSimbolos.put("baño_secundario", 18); nombreHabitaciones.put(18, "baño_secundario");
        tablaSimbolos.put("terraza", 19); nombreHabitaciones.put(19, "terraza");
        tablaSimbolos.put("patio", 20); nombreHabitaciones.put(20, "patio");
        tablaSimbolos.put("lavanderia", 21); nombreHabitaciones.put(21, "lavanderia");
    }

    // Método auxiliar para llenar ambos mapas de forma limpia
    private void registrarZona(String nombre, int id) {
        tablaSimbolos.put(nombre, id);
        nombreHabitaciones.put(id, nombre);
    }

    // Método auxiliar para obtener de forma segura el nombre o el ID como texto alternativo
    private String obtenerNombreZona(int zonaId) {
        return nombreHabitaciones.getOrDefault(zonaId, "ID desconocido (" + zonaId + ")");
    }

    @Override
    public Object visitProgram(HomeScriptParser.ProgramContext ctx) {
        int totalInstrucciones = ctx.statement() != null ? ctx.statement().size() : 0;
        System.out.println("[AUDITORÍA] El Parser detectó un total de " + totalInstrucciones + " instrucciones en el archivo.");
        
        for (HomeScriptParser.StatementContext stmtCtx : ctx.statement()) {
            if (stmtCtx.assignment() != null) {
                visitAssignment(stmtCtx.assignment());
            } else if (stmtCtx.actionCall() != null) {
                visitActionCall(stmtCtx.actionCall());
            } else if (stmtCtx.ifStatement() != null) {
                visitIfStatement(stmtCtx.ifStatement());
            }
        }
        return null;
    }

    @Override
    public Object visitAssignment(HomeScriptParser.AssignmentContext ctx) {
        String id = ctx.ID().getText();
        
        if (tablaSimbolos.containsKey(id) && tablaSimbolos.get(id) >= 10 && tablaSimbolos.get(id) <= 21) {
            System.err.println("\n[ERROR SEMÁNTICO] Línea " + ctx.start.getLine() + 
                               ": No puedes reasignar el valor de la habitación '" + id + "' porque es una constante de zona.");
            System.exit(1);
        }

        int value = getExpressionValue(ctx.expression());
        tablaSimbolos.put(id, value);
        System.out.println("[SEMÁNTICO] Variable '" + id + "' registrada con valor: " + value);
        return null;
    }

    @Override
    public Object visitIfStatement(HomeScriptParser.IfStatementContext ctx) {
        System.out.println("[PROCESANDO] Evaluando estructura condicional 'si'...");
        
        boolean condicionCumplida = false;
        if (ctx.condition() != null) {
            condicionCumplida = (boolean) visitCondition(ctx.condition());
        }
        
        if (condicionCumplida) {
            System.out.println("[SEMÁNTICO] Condición VERDADERA. Ejecutando bloque 'entonces'.");
            
            HomeScriptParser.StatementContext stmtCtx = ctx.statement();
            if (stmtCtx.assignment() != null) {
                visitAssignment(stmtCtx.assignment());
            } else if (stmtCtx.actionCall() != null) {
                visitActionCall(stmtCtx.actionCall());
            } else if (stmtCtx.ifStatement() != null) {
                visitIfStatement(stmtCtx.ifStatement());
            }
        } else {
            System.out.println("[SEMÁNTICO] Condición FALSA. Bloque saltado.");
        }
        return null;
    }

    @Override
    public Object visitCondition(HomeScriptParser.ConditionContext ctx) {
        int izquierdo = getExpressionValue(ctx.expression(0));
        int derecho = getExpressionValue(ctx.expression(1));
        String operador = ctx.op().getText();

        switch (operador) {
            case "==": return izquierdo == derecho;
            case "!=": return izquierdo != derecho;
            case "<":  return izquierdo < derecho;
            case ">":  return izquierdo > derecho;
            case "<=": return izquierdo <= derecho;
            case ">=": return izquierdo >= derecho;
            default:   return false;
        }
    }

    @Override
    public Object visitActionCall(HomeScriptParser.ActionCallContext ctx) {
        String accion = ctx.ID().getText();
        int zonaId = getExpressionValue(ctx.expression());
        String nombreZona = obtenerNombreZona(zonaId); // Traduce el número al nombre en español
        String instruccion = "";
        
        switch (accion) {
            case "encenderLuces":
            case "apagarLuces":
                if (zonaId < 10 || zonaId > 21) {
                    System.err.println("\n[ERROR SEMÁNTICO] Línea " + ctx.start.getLine() + 
                                       ": La zona '" + nombreZona + "' es inválida para el sistema de iluminación.");
                    System.exit(1);
                }
                String estadoLuz = accion.equals("encenderLuces") ? "ON" : "OFF";
                instruccion = "CMD:SET_LIGHT_" + estadoLuz + "_ZONE_" + zonaId;
                break;

            case "encenderTelevision":
            case "apagarTelevision":
                if (zonaId != 10 && zonaId != 11 && zonaId != 12) {
                    System.err.println("\n[ERROR SEMÁNTICO] Línea " + ctx.start.getLine() + 
                                       ": La acción '" + accion + "' no es válida en la zona '" + nombreZona + "' (No hay TV instalada).");
                    System.exit(1);
                }
                String estadoTv = accion.equals("encenderTelevision") ? "ON" : "OFF";
                instruccion = "CMD:SET_TV_" + estadoTv + "_ZONE_" + zonaId;
                break;

            case "encenderAireAcondicionado":
            case "apagarAireAcondicionado":
                if (zonaId != 10 && zonaId != 11 && zonaId != 12) {
                    System.err.println("\n[ERROR SEMÁNTICO] Línea " + ctx.start.getLine() + 
                                       ": La acción '" + accion + "' no es válida en la zona '" + nombreZona + "' (No hay Aire Acondicionado instalado).");
                    System.exit(1);
                }
                String estadoAc = accion.equals("encenderAireAcondicionado") ? "ON" : "OFF";
                instruccion = "CMD:SET_AC_" + estadoAc + "_ZONE_" + zonaId;
                break;

            case "iniciarRiego":
                if (zonaId != 20) {
                    System.err.println("\n[ERROR SEMÁNTICO] Línea " + ctx.start.getLine() + 
                                       ": ¡Peligro! No se puede activar el sistema de riego en la zona '" + nombreZona + "'. Solo se permite en el patio.");
                    System.exit(1);
                }
                instruccion = "CMD:START_IRRIGATION_VALVE_ZONE_20";
                break;

            default:
                System.err.println("\n[ERROR SEMÁNTICO] Línea " + ctx.start.getLine() + 
                                   ": El comando '" + accion + "' no es una función nativa reconocida.");
                System.exit(1);
        }
        
        // Muestra en consola la acción con el nombre de la habitación en lugar del ID numérico
        String accionEsp = traducirAccionAlEspanol(accion);
        System.out.println("[CÓDIGO OBJETO] -> Ejecutando: " + accionEsp + " en la zona: " + nombreZona);
        
        codigoGenerado.add(instruccion); 
        return null;
    }

    // Traduce los métodos del .g4 a un formato amigable en español para la consola
    private String traducirAccionAlEspanol(String accion) {
        switch(accion) {
            case "encenderLuces": return "Encender Luces";
            case "apagarLuces": return "Apagar Luces";
            case "encenderTelevision": return "Encender Televisión";
            case "apagarTelevision": return "Apagar Televisión";
            case "encenderAireAcondicionado": return "Encender Aire Acondicionado";
            case "apagarAireAcondicionado": return "Apagar Aire Acondicionado";
            case "iniciarRiego": return "Iniciar Sistema de Riego";
            default: return accion;
        }
    }

    private int getExpressionValue(HomeScriptParser.ExpressionContext ctx) {
        if (ctx.INT() != null) {
            return Integer.parseInt(ctx.INT().getText());
        } else {
            String varName = ctx.ID().getText();
            if (!tablaSimbolos.containsKey(varName)) {
                System.err.println("\n[ERROR SEMÁNTICO] Línea " + ctx.start.getLine() + 
                                   ": La variable o habitación '" + varName + "' no ha sido definida.");
                System.exit(1); 
            }
            return tablaSimbolos.get(varName);
        }
    }

    public void guardarCodigoObjeto(String rutaArchivo) {
        try (FileWriter writer = new FileWriter(rutaArchivo)) {
            writer.write("; ================================================" + System.lineSeparator());
            writer.write("; CODIGO OBJETO GENERADO POR HOMESCRIPT COMPILER  " + System.lineSeparator());
            writer.write("; ================================================" + System.lineSeparator());
            for (String linea : codigoGenerado) {
                writer.write(linea + System.lineSeparator());
            }
            System.out.println("[SISTEMA] Archivo '" + rutaArchivo + "' generado exitosamente con el código intermedio.");
        } catch (IOException e) {
            System.err.println("[ERROR SISTEMA] No se pudo escribir el archivo de salida: " + e.getMessage());
        }
    }
}