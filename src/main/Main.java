import controller.BankController;
import view.BankView;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the Banking System!");
        System.out.println("==============================");
        
        // Initialize MVC components
        BankController controller = new BankController();
        BankView view = new BankView(controller);
        
        // Start the application
        view.displayMenu();
    }
}