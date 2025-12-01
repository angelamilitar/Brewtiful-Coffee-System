import java.util.Scanner;

public class BrewtifulShop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Brewtiful Coffee Shop!");
        System.out.println("Choose your base coffee:");
        System.out.println("1. Black Coffee (₱100.00)");
        System.out.println("2. Espresso (₱120.00)");
        System.out.print("Enter choice (1-2): ");
        int baseChoice = scanner.nextInt();

        Coffee order;
        switch(baseChoice) {
            case 1: order = new BlackCoffee(); break;
            case 2: order = new Espresso(); break;
            default: order = new BlackCoffee(); System.out.println("Invalid choice, defaulting to Black Coffee."); break;
        }

        boolean addingToppings = true;
        while(addingToppings) {
            System.out.println("\nAdd a topping/flavor shot:");
            System.out.println("1. Milk (₱25.00)");
            System.out.println("2. Caramel Syrup (₱40.00)");
            System.out.println("3. Sugar (₱10.00)");
            System.out.println("4. Whipped Cream (₱30.00)");
            System.out.println("5. No more toppings");
            System.out.print("Enter choice (1-5): ");
            int toppingChoice = scanner.nextInt();

            switch(toppingChoice) {
                case 1: order = new Milk(order); break;
                case 2: order = new CaramelSyrup(order); break;
                case 3: order = new Sugar(order); break;
                case 4: order = new WhippedCream(order); break;
                case 5: addingToppings = false; break;
                default: System.out.println("Invalid choice, please try again."); break;
            }
        }

        System.out.println("\nYour order: " + order.getDescription());
        System.out.printf("Total: ₱ %.2f\n", order.getCost());
        scanner.close();
    }
}
