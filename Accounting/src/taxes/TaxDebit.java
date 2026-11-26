package taxes;

public class TaxDebit extends TaxSystem{
    public final Double TAX_RATE_DEBIT = 0.06;

    @Override
    public  int calcTaxFor(int debit, int credit){
        return (int)( debit * TAX_RATE_DEBIT);
    }
}
