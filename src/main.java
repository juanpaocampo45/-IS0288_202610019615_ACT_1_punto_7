import java.util.Stack;

public class Main {

    public static void main(String[] args) {

    
        Stack<String> historial = new Stack<>();

        System.out.println("Navegando a: google.com");
        historial.push("google.com");

        System.out.println("Navegando a: youtube.com");
        historial.push("youtube.com");

        System.out.println("Navegando a: github.com");
        historial.push("github.com");

        
        System.out.println("\nPágina actual: " + historial.peek());


        if (!historial.empty()) {
            String pagina = historial.pop();
            System.out.println("\nBotón Atrás -> Saliendo de: " + pagina);
        }

        
        if (!historial.empty()) {
            System.out.println("Página actual: " + historial.peek());
        }

        
        System.out.println("\nVaciando historial...");

        while (!historial.empty()) {
            System.out.println("Regresando desde: " + historial.pop());
        }


        if (historial.empty()) {
            System.out.println("\nNo hay más páginas en el historial.");
        }
    }
}