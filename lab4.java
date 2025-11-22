import java.util.ArrayList;
import java.util.List;

/**
 * Лабораторна робота №4.
 * Номер залікової книжки: 3108
 */
public class lab4 {

    public static void main(String[] args) {
        try {
            // Вхідний рядок із зайвими пробілами та табуляцією для перевірки умов
            String rawString = "banana apple          bubble beer         chiken owl.";
            
            System.out.println("Original raw string: [" + rawString + "]");

            // Створення об'єкту Текст (парсинг відбувається в конструкторі)
            Text text = new Text(rawString);
            
            System.out.println("Parsed and cleaned text: " + text);

            // Виконання варіанту 14: Видалення повторів першої літери
            System.out.println("\nExecuting Variant 14 Logic");
            text.processVariant14();

            // Вивід результату
            System.out.println("Result text: " + text);

        } catch (Exception e) {
            System.err.println("Error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

/**
 * Базовий елемент речення (інтерфейс).
 * Дозволяє зберігати Words та Punctuation в одному списку.
 */
interface SentenceElement {
    String toString();
}

/**
 * Клас Літера.
 * Найменша одиниця тексту.
 */
class Letter {
    private char value;

    public Letter(char value) {
        this.value = value;
    }

    public char getValue() {
        return value;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}

/**
 * Клас Розділовий знак.
 */
class Punctuation implements SentenceElement {
    private String symbol;

    public Punctuation(String symbol) {
        this.symbol = symbol;
    }

    @Override
    public String toString() {
        return symbol;
    }
}

/**
 * Клас Слово.
 * Складається з масиву (списку) літер.
 */
class Word implements SentenceElement {
    private List<Letter> letters;

    public Word(String wordString) {
        letters = new ArrayList<>();
        for (char c : wordString.toCharArray()) {
            letters.add(new Letter(c));
        }
    }

    /**
     * Логіка варіанту 14:
     * Видаляє всі наступні входження першої літери.
     */
    public void removeSubsequentOccurrencesOfFirst() {
        if (letters.isEmpty()) return;

        // Отримуємо першу літеру (для порівняння ігноруємо регістр, якщо потрібно)
        char firstChar = Character.toLowerCase(letters.get(0).getValue());

        // Проходимо з кінця до початку, щоб коректно видаляти елементи зі списку
        for (int i = letters.size() - 1; i > 0; i--) {
            char currentChar = Character.toLowerCase(letters.get(i).getValue());
            if (currentChar == firstChar) {
                letters.remove(i);
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Letter l : letters) {
            sb.append(l.toString());
        }
        return sb.toString();
    }
}

/**
 * Клас Речення.
 * Складається зі слів та розділових знаків.
 */
class Sentence {
    private List<SentenceElement> elements;

    public Sentence(String sentenceString) {
        elements = new ArrayList<>();
        parseSentence(sentenceString);
    }

    /**
     * Парсинг рядка на слова та розділові знаки.
     */
    private void parseSentence(String sentenceString) {
        // Розбиваємо по межах слів, залишаючи розділові знаки
        // Простий парсер: йдемо по символах
        StringBuilder wordBuffer = new StringBuilder();
        
        for (int i = 0; i < sentenceString.length(); i++) {
            char c = sentenceString.charAt(i);

            if (Character.isLetterOrDigit(c)) {
                wordBuffer.append(c);
            } else {
                // Якщо буфер не пустий, значить слово закінчилось -> зберігаємо його
                if (wordBuffer.length() > 0) {
                    elements.add(new Word(wordBuffer.toString()));
                    wordBuffer.setLength(0);
                }
                
                // Обробка пробілів та розділових знаків
                if (!Character.isWhitespace(c)) {
                    elements.add(new Punctuation(String.valueOf(c)));
                }
            }
        }
        // Додаємо останнє слово, якщо є
        if (wordBuffer.length() > 0) {
            elements.add(new Word(wordBuffer.toString()));
        }
    }

    /**
     * Виклик обробки для кожного слова в реченні.
     */
    public void processWords() {
        for (SentenceElement el : elements) {
            if (el instanceof Word) {
                ((Word) el).removeSubsequentOccurrencesOfFirst();
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < elements.size(); i++) {
            sb.append(elements.get(i).toString());
            
            // Додаємо пробіл після слова/знаку, якщо наступний елемент не є розділовим знаком
            // (Це спрощена логіка форматування для виводу)
            if (i < elements.size() - 1) {
                if (elements.get(i + 1) instanceof Word) {
                     sb.append(" ");
                }
            }
        }
        return sb.toString();
    }
}

/**
 * Клас Текст.
 * Складається з масиву речень.
 */
class Text {
    private List<Sentence> sentences;

    public Text(String rawText) {
        sentences = new ArrayList<>();
        String cleanedText = rawText.replaceAll("[\\s\\t]+", " ");
        String[] sentenceStrings = cleanedText.split("(?<=[.!?])\\s*");
        
        for (String s : sentenceStrings) {
            sentences.add(new Sentence(s.trim()));
        }
    }

    public void processVariant14() {
        for (Sentence s : sentences) {
            s.processWords();
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Sentence s : sentences) {
            sb.append(s.toString()).append(" ");
        }
        return sb.toString().trim();
    }
}