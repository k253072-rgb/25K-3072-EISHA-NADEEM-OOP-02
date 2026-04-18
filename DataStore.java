package CarMarketPlaceSystem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class DataStore<T> {

    // Generic class is used to make this data structure reusable for any object type
    // instead of writing separate classes for Car, Buyer, Seller, etc.

    private ArrayList<T> list = new ArrayList<>();

    public void add(T object){
        list.add(object);
    }

    public ArrayList<T> getAll() {
        return list;
    }

    //Generic Searching
    public T search(T item) {
        for (T element : list) {
            if (element.equals(item)) {
                // equals() is used instead of == to allow logical comparison of objects
                // This assumes the class overrides equals() properly
                return element;
            }
        }
        return null;
    }

    //Generic Swapping
    public void swap(int i, int j) {
        Collections.swap(list, i, j);
    }

    //Generic Sorting (using Comparator)
    // Comparator is used to allow flexible sorting logic without modifying the class
    public void sort(Comparator<T> comparator) {
        list.sort(comparator);
    }
}

