public class Main {
    public static void main(String[] args) {
        ViewHistory viewHistory = new ViewHistory();
        viewHistory.viewProduct(1);
        viewHistory.viewProduct(2);
        viewHistory.viewProduct(3);
        viewHistory.viewProduct(4);
        viewHistory.viewProduct(5);
        viewHistory.displayHistory();
        System.out.println(viewHistory.getNewestViews(3));
        System.out.println(viewHistory.getOldestViews(3));
        viewHistory.removeProductFromHistory(5);
        viewHistory.displayHistory();
        System.out.println(viewHistory.getNewestViews(3));
        System.out.println(viewHistory.hasViewedProduct(3));

    }
}