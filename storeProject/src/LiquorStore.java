public class LiquorStore extends Store{
    private float tax;

    public LiquorStore (double drinkPrice, float tax){
        super(drinkPrice);
        this.tax = tax;
    }

    @Override
    public void welcome()
    {
        System.out.println("Welcome to anonymous store!" +
                "Our drink price is 8.95€");
    }

    @Override
    public void payDrinks(int numOfDrinks)
    {
        super.payDrinks(numOfDrinks);
        addCash(numOfDrinks * getDrinkPrice() * tax / 100.0);
    }

}
