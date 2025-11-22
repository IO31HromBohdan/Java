import java.util.StringTokenizer;

/**
 * Лабораторна робота №2.
 * Номер залікової книжки: 3108
 */
public class lab2 {

    public static void main(String[] args) {
        try {
            String sourceText = "banana apple          bubble beer         chiken owl.";
            
            System.out.println("Original text: " + sourceText);

            // Використовуємо StringBuilder для формування результату
            StringBuilder resultText = new StringBuilder();
            
            // Розбиття тексту на слова (використовуємо пробіли як розділювач)
            // Примітка: StringTokenizer зручний для перетворення в StringBuilder
            StringTokenizer tokenizer = new StringTokenizer(sourceText, " ");

            while (tokenizer.hasMoreTokens()) {
                // Створення StringBuilder для поточного слова
                StringBuilder word = new StringBuilder(tokenizer.nextToken());
                
                // Перевірка, чи слово не порожнє
                if (word.length() > 1) {
                    char firstChar = word.charAt(0);
                    
                    // Перетворення першої літери в нижній регістр для порівняння (якщо потрібно)
                    // Якщо завдання чутливе до регістру ('B' != 'b'), прибрати .toLowerCase()
                    char searchChar = Character.toLowerCase(firstChar);

                    // Проходимо з кінця до початку, щоб безпечно видаляти символи
                    for (int i = word.length() - 1; i > 0; i--) {
                        char currentChar = Character.toLowerCase(word.charAt(i));
                        
                        // Якщо символ співпадає з першим - видаляємо його
                        if (currentChar == searchChar) {
                            word.deleteCharAt(i);
                        }
                    }
                }

                // Додаємо оброблене слово до загального тексту
                resultText.append(word).append(" ");
            }

            System.out.println("Processed text: " + resultText.toString().trim());

        } catch (Exception e) {
            // Обробка виключень
            System.err.println("Error processing text: " + e.getMessage());
            e.printStackTrace();
        }
    }
}