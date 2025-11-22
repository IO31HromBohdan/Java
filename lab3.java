import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;

/**
 * Лабораторна робота №3.
 * Студент: 3108
 */
public class lab3 {

    public static void main(String[] args) {
        try {
            // Створення масиву об'єктів 
            SportsEquipment[] equipmentArray = new SportsEquipment[] {
                new SportsEquipment("Dumbbell", "Rogue", 50.0, 15.0, true),
                new SportsEquipment("Running Shoes", "Nike", 120.0, 0.5, true),
                new SportsEquipment("Yoga Mat", "Lululemon", 50.0, 1.2, false), 
                new SportsEquipment("Tennis Racket", "Wilson", 200.0, 0.3, true),
                new SportsEquipment("Dumbbell", "Decathlon", 20.0, 5.0, false),
                new SportsEquipment("Treadmill", "Technogym", 2500.0, 100.0, true)
            };

            System.out.println("--- Original Array ---");
            printArray(equipmentArray);

            // Сортування масиву:
            // 1. За ціною (price) -> за зростанням (Ascending)
            // 2. Якщо ціна однакова, то за вагою (weight) -> за спаданням (Descending)
            Arrays.sort(equipmentArray, Comparator
                    .comparingDouble(SportsEquipment::getPrice)
                    .thenComparing(Comparator.comparingDouble(SportsEquipment::getWeight).reversed())
            );

            System.out.println("\n--- Sorted Array (Price ASC, Weight DESC) ---");
            printArray(equipmentArray);

            // Об'єкт для пошуку (ідентичний до одного з масиву)
            SportsEquipment target = new SportsEquipment("Running Shoes", "Nike", 120.0, 0.5, true);
            System.out.println("\n--- Searching for object: " + target.getName() + " ---");

            // Пошук об'єкта в масиві
            boolean found = false;
            for (SportsEquipment item : equipmentArray) {
                if (item.equals(target)) {
                    System.out.println("Found identical object: " + item);
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Object not found.");
            }

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Допоміжний метод для виведення масиву.
     * @param array масив спортивного інвентарю.
     */
    private static void printArray(SportsEquipment[] array) {
        for (SportsEquipment item : array) {
            System.out.println(item);
        }
    }
}

/**
 * Клас, що описує спортивний інвентар.
 * Містить 5 полів, конструктор, геттери, методи toString, equals та hashCode.
 */
class SportsEquipment {
    // Поля класу
    private String name;          // Назва
    private String brand;         // Виробник
    private double price;         // Ціна (для сортування 1)
    private double weight;        // Вага (для сортування 2)
    private boolean isProfessional; // Призначення (професійне чи ні)

    /**
     * Конструктор для створення об'єкта.
     *
     * @param name Назва інвентарю
     * @param brand Бренд
     * @param price Ціна
     * @param weight Вага (кг)
     * @param isProfessional Чи є професійним
     */
    public SportsEquipment(String name, String brand, double price, double weight, boolean isProfessional) {
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.weight = weight;
        this.isProfessional = isProfessional;
    }

    // Геттери (Getters)
    public String getName() { return name; }
    public String getBrand() { return brand; }
    public double getPrice() { return price; }
    public double getWeight() { return weight; }
    public boolean isProfessional() { return isProfessional; }

    /**
     * Перевизначений метод toString для зручного виводу.
     */
    @Override
    public String toString() {
        return String.format("SportsEquipment{name='%s', brand='%s', price=%.2f, weight=%.2f, pro=%b}",
                name, brand, price, weight, isProfessional);
    }

    /**
     * Перевизначений метод equals для порівняння об'єктів за значенням.
     * Необхідний для завдання пошуку ідентичного об'єкта.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SportsEquipment that = (SportsEquipment) o;
        return Double.compare(that.price, price) == 0 &&
                Double.compare(that.weight, weight) == 0 &&
                isProfessional == that.isProfessional &&
                Objects.equals(name, that.name) &&
                Objects.equals(brand, that.brand);
    }

    /**
     * Перевизначений метод hashCode (рекомендовано при перевизначенні equals).
     */
    @Override
    public int hashCode() {
        return Objects.hash(name, brand, price, weight, isProfessional);
    }
}