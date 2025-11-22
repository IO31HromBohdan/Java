import java.util.*;
/**
 * Лабораторна робота №6.
 * Номер залікової книжки: 3108
 */
public class lab6 {

    public static void main(String[] args) {
        try {
            // 1. Порожній конструктор
            MySweetList<Sweet> list1 = new MySweetList<>();
            list1.add(new ChocolateCandy("Mars", 50, 40));
            System.out.println("List 1 (Empty constr): " + list1.size() + " elements.");

            // 2. Конструктор з одним елементом
            Sweet candy = new ChocolateCandy("Snickers", 60, 35);
            MySweetList<Sweet> list2 = new MySweetList<>(candy);
            System.out.println("List 2 (Single item): " + list2.get(0));

            // 3. Конструктор зі стандартною колекцією
            List<Sweet> standardList = new ArrayList<>();
            standardList.add(new ChocolateCandy("Bounty", 45, 20));
            standardList.add(new ChocolateCandy("Twix", 55, 25));
            
            MySweetList<Sweet> list3 = new MySweetList<>(standardList);
            System.out.println("List 3 (From collection): " + list3.size() + " elements.");

            // Перевірка розширення масиву
            System.out.println("\n--- Testing Capacity Growth ---");
            for (int i = 0; i < 18; i++) {
                list3.add(new ChocolateCandy("Candy " + i, 10, 10));
            }
            System.out.println("List 3 size after adding 18 items: " + list3.size());
            System.out.println("Current implementation handles resize automatically.");

            // Перевірка ітератора
            System.out.println("\n--- Iterating ---");
            for (Sweet s : list3) {
                // Виводимо тільки перші 3 для прикладу
                if (list3.indexOf(s) < 3) System.out.println(s);
            }

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

/**
 * Типізована колекція на основі масиву.
 * @param <E> Тип елементів (наслідує Sweet)
 */
class MySweetList<E extends Sweet> implements List<E> {
    private static final int INITIAL_CAPACITY = 15;
    private static final double GROWTH_FACTOR = 1.3; // 30%

    private Object[] elements;
    private int size;

    // 1. Порожній конструктор
    public MySweetList() {
        this.elements = new Object[INITIAL_CAPACITY];
        this.size = 0;
    }

    // 2. Конструктор з 1 об'єктом
    public MySweetList(E element) {
        this();
        add(element);
    }

    // 3. Конструктор зі стандартної колекції
    public MySweetList(Collection<? extends E> collection) {
        // Розрахунок ємності, щоб вмістити колекцію або дефолт
        int inputSize = collection.size();
        int capacity = Math.max(INITIAL_CAPACITY, (int)(inputSize * 1.3)); 
        this.elements = new Object[capacity];
        this.size = 0;
        addAll(collection);
    }

    // --- Службовий метод розширення ---
    private void ensureCapacity() {
        if (size >= elements.length) {
            int newCapacity = (int) (elements.length * GROWTH_FACTOR);
            // Гарантуємо, що ємність зросте хоча б на 1
            if (newCapacity <= elements.length) {
                newCapacity = elements.length + 1;
            }
            elements = Arrays.copyOf(elements, newCapacity);
            // System.out.println("DEBUG: Resized to " + newCapacity);
        }
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean contains(Object o) {
        return indexOf(o) >= 0;
    }

    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            private int currentIndex = 0;

            @Override
            public boolean hasNext() {
                return currentIndex < size;
            }

            @SuppressWarnings("unchecked")
            @Override
            public E next() {
                if (!hasNext()) throw new NoSuchElementException();
                return (E) elements[currentIndex++];
            }
        };
    }

    @Override
    public Object[] toArray() {
        return Arrays.copyOf(elements, size);
    }

    @Override
    public <T> T[] toArray(T[] a) {
        if (a.length < size)
            return (T[]) Arrays.copyOf(elements, size, a.getClass());
        System.arraycopy(elements, 0, a, 0, size);
        if (a.length > size)
            a[size] = null;
        return a;
    }

    @Override
    public boolean add(E e) {
        ensureCapacity();
        elements[size++] = e;
        return true;
    }

    @Override
    public boolean remove(Object o) {
        int index = indexOf(o);
        if (index >= 0) {
            remove(index);
            return true;
        }
        return false;
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        for (Object e : c) {
            if (!contains(e)) return false;
        }
        return true;
    }

    @Override
    public boolean addAll(Collection<? extends E> c) {
        for (E e : c) add(e);
        return true;
    }

    @Override
    public boolean addAll(int index, Collection<? extends E> c) {
        boolean modified = false;
        for (E e : c) {
            add(index++, e);
            modified = true;
        }
        return modified;
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        boolean modified = false;
        for (Object e : c) {
            while (remove(e)) {
                modified = true;
            }
        }
        return modified;
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        boolean modified = false;
        for (int i = 0; i < size; i++) {
            if (!c.contains(elements[i])) {
                remove(i);
                i--;
                modified = true;
            }
        }
        return modified;
    }

    @Override
    public void clear() {
        for (int i = 0; i < size; i++) elements[i] = null;
        size = 0;
    }

    @SuppressWarnings("unchecked")
    @Override
    public E get(int index) {
        checkIndex(index);
        return (E) elements[index];
    }

    @Override
    public E set(int index, E element) {
        checkIndex(index);
        E oldVal = get(index);
        elements[index] = element;
        return oldVal;
    }

    @Override
    public void add(int index, E element) {
        if (index < 0 || index > size) throw new IndexOutOfBoundsException();
        ensureCapacity();
        System.arraycopy(elements, index, elements, index + 1, size - index);
        elements[index] = element;
        size++;
    }

    @SuppressWarnings("unchecked")
    @Override
    public E remove(int index) {
        checkIndex(index);
        E oldVal = (E) elements[index];
        int numMoved = size - index - 1;
        if (numMoved > 0)
            System.arraycopy(elements, index + 1, elements, index, numMoved);
        elements[--size] = null; 
        return oldVal;
    }

    @Override
    public int indexOf(Object o) {
        if (o == null) {
            for (int i = 0; i < size; i++)
                if (elements[i] == null) return i;
        } else {
            for (int i = 0; i < size; i++)
                if (o.equals(elements[i])) return i;
        }
        return -1;
    }

    @Override
    public int lastIndexOf(Object o) {
        if (o == null) {
            for (int i = size - 1; i >= 0; i--)
                if (elements[i] == null) return i;
        } else {
            for (int i = size - 1; i >= 0; i--)
                if (o.equals(elements[i])) return i;
        }
        return -1;
    }

    @Override
    public ListIterator<E> listIterator() {
        throw new UnsupportedOperationException("Full ListIterator not implemented for brevity");
    }

    @Override
    public ListIterator<E> listIterator(int index) {
        throw new UnsupportedOperationException("Full ListIterator not implemented for brevity");
    }

    @Override
    public List<E> subList(int fromIndex, int toIndex) {
        throw new UnsupportedOperationException("SubList not implemented for brevity");
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
    }
}

abstract class Sweet {
    private String name;
    private double weight;
    private double chocolateContent;

    public Sweet(String name, double weight, double chocolateContent) {
        this.name = name;
        this.weight = weight;
        this.chocolateContent = chocolateContent;
    }
    
    @Override
    public String toString() {
        return String.format("%s (%.1f g)", name, weight);
    }
}

class ChocolateCandy extends Sweet {
    public ChocolateCandy(String name, double weight, double chocolateContent) {
        super(name, weight, chocolateContent);
    }
}