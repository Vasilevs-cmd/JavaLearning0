package deals;

public class Sale extends Deal {

    public Sale(String product, int debitChange) {
        super("Продажа " + product + " на " + debitChange + " руб.", 0, debitChange);
    }
}
