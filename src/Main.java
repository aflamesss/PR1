import javax.swing.JOptionPane;
import java.util.Scanner;

class ContainerDialog {
    void run() {
        String inputQty = JOptionPane.showInputDialog(
                null, "Введіть кількість товару:",
                "Варіант 16", JOptionPane.QUESTION_MESSAGE);
        int quantity = Integer.parseInt(inputQty);

        String inputPrice = JOptionPane.showInputDialog(
                null, "Введіть ціну за одиницю:",
                "Варіант 16", JOptionPane.QUESTION_MESSAGE);
        double price = Double.parseDouble(inputPrice);

        double totalCost = quantity * price;
        boolean isExpensive = totalCost > 1000;

        String discountMessage = isExpensive ? "Знижка 5%" : "Без знижки";
        double finalCost = isExpensive ? totalCost * 0.95 : totalCost;

        String message = "Кількість: " + quantity + "\n" +
                "Ціна: " + price + " грн\n" +
                "Загальна вартість: " + totalCost + " грн\n" +
                "Сума > 1000? " + isExpensive + "\n" +
                "Умова знижки: " + discountMessage + "\n" +
                "Фінальна сума: " + finalCost + " грн";

        JOptionPane.showMessageDialog(
                null, message,
                "Результат розрахунку", JOptionPane.INFORMATION_MESSAGE);
    }
}

class ContainerConsole {
    void run() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть кількість товару: ");
        int quantity = scanner.nextInt();

        System.out.print("Введіть ціну за одиницю: ");
        double price = scanner.nextDouble();

        double totalCost = quantity * price;
        boolean isExpensive = totalCost > 1000;

        String discountMessage = isExpensive ? "Знижка 5%" : "Без знижки";
        double finalCost = isExpensive ? totalCost * 0.95 : totalCost;

        System.out.println("\n--- Результати ---");
        System.out.println("Кількість товару: " + quantity);
        System.out.println("Ціна за одиницю: " + price + " грн");
        System.out.println("Загальна вартість: " + totalCost + " грн");
        System.out.println("Чи сума більше 1000? " + isExpensive);
        System.out.println("Застосована умова: " + discountMessage);
        System.out.println("Фінальна сума до сплати: " + finalCost + " грн");

        scanner.close();
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("Запуск діалогового вікна...");
        new ContainerDialog().run();

        System.out.println("Запуск консольної версії...");
        new ContainerConsole().run();
    }
}