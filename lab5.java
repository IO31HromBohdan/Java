import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
/**
 * Лабораторна робота №5.
 * Номер залікової книжки: 3108
 */
public class lab5 {

    public static void main(String[] args) {
        try {
            // Створення об'єкта-контейнера
            Gift childGift = new Gift();

            // Додавання різних типів солодощів
            childGift.addSweet(new ChocolateCandy("Dark Truffle", 25.5, 80.0));
            childGift.addSweet(new ChocolateCandy("Milk Bar", 50.0, 40.0));
            childGift.addSweet(new FruitGummy("Bear Gummy", 10.0, 0.0, "Strawberry"));
            childGift.addSweet(new Wafer("Crunchy Hazelnut", 35.0, 15.0));
            childGift.addSweet(new ChocolateCandy("White Praline", 20.0, 25.0));

            // 1. Вивід початкового вмісту та загальної ваги
            System.out.println("--- Original Gift Content ---");
            childGift.printGift();
            System.out.printf("Total Gift Weight: %.2f g%n", childGift.calculateTotalWeight());

            // 2. Сортування цукерок за вагою (зростання)
            System.out.println("\n--- Sorted by Weight (Ascending) ---");
            childGift.sortByWeight();
            childGift.printGift();

            // 3. Пошук цукерок за діапазоном вмісту шоколаду
            double minChoco = 30.0;
            double maxChoco = 90.0;
            System.out.printf("\n--- Finding sweets with chocolate content [%.1f%% - %.1f%%] ---%n", minChoco, maxChoco);
            
            List<Sweet> foundSweets = childGift.findSweetsByChocolateRange(minChoco, maxChoco);
            if (foundSweets.isEmpty()) {
                System.out.println("No sweets found in this range.");
            } else {
                for (Sweet s : foundSweets) {
                    System.out.println(s);
                }
            }

        } catch (Exception e) {
            System.err.println("App Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

/**
 * Абстрактний базовий клас "Солодощі".
 */
abstract class Sweet {
    private String name;
    private double weight;      
    private double chocolateContent;

    public Sweet(String name, double weight, double chocolateContent) {
        if (weight <= 0) throw new IllegalArgumentException("Weight must be > 0");
        this.name = name;
        this.weight = weight;
        this.chocolateContent = chocolateContent;
    }

    public String getName() { return name; }
    public double getWeight() { return weight; }
    public double getChocolateContent() { return chocolateContent; }

    @Override
    public String toString() {
        return String.format("%-20s | Weight: %6.2fg | Choco: %5.1f%%", name, weight, chocolateContent);
    }
}

/**
 * Клас "Шоколадна цукерка".
 */
class ChocolateCandy extends Sweet {
    public ChocolateCandy(String name, double weight, double chocolateContent) {
        super(name, weight, chocolateContent);
    }
}

/**
 * Клас "Желейна цукерка".
 * Зазвичай не містить шоколаду (0%).
 */
class FruitGummy extends Sweet {
    private String flavor;

    public FruitGummy(String name, double weight, double chocolateContent, String flavor) {
        super(name, weight, chocolateContent);
        this.flavor = flavor;
    }

    @Override
    public String toString() {
        return super.toString() + " | Flavor: " + flavor;
    }
}

/**
 * Клас "Вафля".
 */
class Wafer extends Sweet {
    public Wafer(String name, double weight, double chocolateContent) {
        super(name, weight, chocolateContent);
    }
}

/**
 * Клас "Подарунок".
 * Містить колекцію солодощів та методи для роботи з ними.
 */
class Gift {
    private List<Sweet> sweets;

    public Gift() {
        sweets = new ArrayList<>();
    }

    // Додавання цукерки до подарунка
    public void addSweet(Sweet sweet) {
        sweets.add(sweet);
    }

    // Підрахунок загальної ваги
    public double calculateTotalWeight() {
        double total = 0;
        for (Sweet s : sweets) {
            total += s.getWeight();
        }
        return total;
    }

    // Сортування за вагою (використання Comparator)
    public void sortByWeight() {
        Collections.sort(sweets, Comparator.comparingDouble(Sweet::getWeight));
    }

    // Пошук за діапазоном шоколаду
    public List<Sweet> findSweetsByChocolateRange(double min, double max) {
        List<Sweet> result = new ArrayList<>();
        for (Sweet s : sweets) {
            if (s.getChocolateContent() >= min && s.getChocolateContent() <= max) {
                result.add(s);
            }
        }
        return result;
    }

    // Вивід вмісту подарунка
    public void printGift() {
        for (Sweet s : sweets) {
            System.out.println(s);
        }
    }
}