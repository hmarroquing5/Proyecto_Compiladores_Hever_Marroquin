import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import generated.*;

public class Main {
    public static void main(String[] args) {
        String archivoPrueba = "samples/input.txt";
        String archivoSalida = "output.txt";

        try {
            System.out.println("--- Compilador HomeScript Domotics ---");
            System.out.println("[SISTEMA] Leyendo archivo de pruebas: " + archivoPrueba);
            
            // 1. Leer el archivo de entrada
            String input = new String(Files.readAllBytes(Paths.get(archivoPrueba)));
            
            // 2. Análisis Léxico
            HomeScriptLexer lexer = new HomeScriptLexer(CharStreams.fromString(input));
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            
            // 3. Análisis Sintáctico
            HomeScriptParser parser = new HomeScriptParser(tokens);
            
            // OBLIGATORIO: Llamar a la regla raíz 'program' de tu gramática
            HomeScriptParser.ProgramContext tree = parser.program(); 
            
            // Validación de errores de escritura
            if (parser.getNumberOfSyntaxErrors() > 0) {
                System.err.println("\n[ERROR SINTÁCTICO] El script contiene errores. Proceso cancelado.");
                System.exit(1);
            }
            
            // 4. Análisis Semántico y Generación de Código usando tu Visitor
            System.out.println("[SISTEMA] Iniciando análisis semántico...");
            HomeScriptCustomVisitor visitor = new HomeScriptCustomVisitor();
            
            // FORZAMOS LA LLAMADA DIRECTA AL MÉTODO DE TU VISITOR
            visitor.visitProgram(tree);
            
            // 5. Guardar el archivo final
            visitor.guardarCodigoObjeto(archivoSalida);
            
        } catch (Exception e) {
            System.err.println("Ocurrió un error inesperado durante la compilación:");
            e.printStackTrace();
        }
    }
}