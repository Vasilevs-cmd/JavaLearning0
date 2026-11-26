package taxes;

public class TaxDebitCredit extends TaxSystem {
    public final Double TAX_RATE_DEBIT_CREDIT = 0.15;

    @Override
    public int calcTaxFor(int debit, int credit) {
        if (debit <= credit) {
            return 0;
        } else {
            return (int) ((debit - credit) * TAX_RATE_DEBIT_CREDIT);
        }
    }
}
