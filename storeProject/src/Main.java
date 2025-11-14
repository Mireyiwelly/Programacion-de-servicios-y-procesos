//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LiquorStore store1 = new LiquorStore(8.95, 20);
        store1.welcome();
        store1.payDrinks(10);
        System.out.printf("Total: %.2f€\n", store1.getCash());

        Store store = new Store(8.95) {
            @Override
            public void welcome() {
                System.out.println("Welcome to anonymous store!"+
               " Our drink price is 8.95€");
            }
        };
        store.welcome();
        store.payDrinks(10);
        System.out.printf("Total: %.2f€\n", store.getCash());

    }
}