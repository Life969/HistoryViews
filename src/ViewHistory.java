import java.util.*;


public class ViewHistory {
    int capacity = 50;

    public ViewHistory(int capacity) {
        this.capacity = capacity;
    }
    public ViewHistory() {}


    LinkedHashSet<Integer> history = new LinkedHashSet<>(capacity);

    // Добавить просмотр товара
    public void viewProduct(int productId) {
        history.remove(productId);
        history.addFirst(productId);
    }

    // Получить самые новые просмотры
    public List<Integer> getNewestViews(int count) {
        List<Integer> list = new ArrayList<>(history);
        System.out.println("log method getNewestViews");
        int index = Math.min(count, list.size());
        return list.subList(0, index);

    }

    // Получить самые старые просмотры
    public List<Integer> getOldestViews(int count) {
        List<Integer> list = new ArrayList<>(history);

        int index = Math.max(0, list.size() - count);
        int size = list.size();
        System.out.println("log method getOldestViews");

        return list.subList(index, size);
    }

    // Удалить товар из истории
    public void removeProductFromHistory(int productId) {
        history.remove(productId);
        System.out.println("log method removeProductFromHistory " +
                productId);
    }

    // Проверить был ли товар просмотрен
    public boolean hasViewedProduct(int productId) {
        System.out.println("log method hasViewedProduct");
        return history.contains(productId);
    }

    // Показать всю историю
    public void displayHistory() {
        System.out.println("Список в данный момент "+ history);
    }
}
