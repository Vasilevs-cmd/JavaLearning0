package deals;

public class Expenditure extends Deal{

    public Expenditure(String product, int creditChange) {
        super("Покупка " + product + " на " + creditChange + " руб.", creditChange, 0);
    }
}
