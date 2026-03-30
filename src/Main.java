import controller.StaffController;
import view.StaffView;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        StaffView       view       = new StaffView();
        Scanner         scanner    = new Scanner(System.in);
        StaffController controller = new StaffController( view, scanner);
        controller.run();
        scanner.close();
    }
}