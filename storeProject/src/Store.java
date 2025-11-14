public abstract class Store {
    private double cash, drinkPrice;

    public Store(double cash)
    {
        this.cash = cash;
        drinkPrice = 0.0;
    }

    public double getCash() {
        return cash;
    }

    public void setCash(double cash) {
        this.cash = cash;
    }

    public double getDrinkPrice() {
        return drinkPrice;
    }

    public void setDrinkPrice(double drinkPrice) {
        this.drinkPrice = drinkPrice;
    }

    public abstract void welcome();

    public void payDrinks(int numOfDrinks)
    {
        addCash(numOfDrinks * drinkPrice);

    }
    public void addCash(double cash){this.cash += cash;}

}