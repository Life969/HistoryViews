import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.stream.Collectors;

public class ViewHistory {
    int capacity = 50;

    public ViewHistory(int capacity) {
        this.capacity = capacity;
    }
    public ViewHistory() {};


    LinkedHashSet<Integer> history = new LinkedHashSet<>(capacity);
    // Добавить просмотр товара
    public void viewProduct(int productId){
        history.remove(productId);
        history.addFirst(productId);
    }

    // Получить самые новые просмотры
    public List<Integer> getNewestViews(int count){
        return history.stream().limit(count).collect(Collectors.toList());
    }

    // Получить самые старые просмотры
    public List<Integer> getOldestViews(int count){
        ListIterator<Integer> iterator = (ListIterator<Integer>) history.iterator();
        List<Integer> list = new LinkedList<>();
        while (iterator.hasNext()){
            iterator.next();
        }
        for (int i = count - 1; i >= 0; i--){
            list.add(iterator.previous());
        }
        return list;

    }

    // Удалить товар из истории
    public void removeProductFromHistory(int productId){
        history.remove(productId);
    }

    // Проверить был ли товар просмотрен
    public boolean hasViewedProduct(int productId){
        return history.contains(productId);
    }

    // Показать всю историю
    public void displayHistory(){
        history.forEach(System.out::println);
    }
}