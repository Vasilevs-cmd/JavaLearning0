import deals.Deal;
import taxes.TaxDebit;
import taxes.TaxDebitCredit;
import taxes.TaxSystem;

public class Company {
    private String title;
    private int debit;
    private int credit;
    private TaxSystem taxSystem;

    public Company(String title, TaxSystem taxSystem) {
        this.title = title;
        debit = 0;
        credit = 0;
        this.taxSystem = taxSystem;
    }

    public void shiftMoney(int amount) {
        if (amount > 0) {
            debit += amount;
        } else if (amount < 0) {
            credit += Math.abs(amount);
        }
    }

    public void setTaxSystem(TaxSystem taxSystem) {
        this.taxSystem = taxSystem;
    }

//    public void setTaxSystem() {
//        int taxDebit = new TaxDebit().calcTaxFor(debit, credit);
//        int taxDebitCredit = new TaxDebitCredit().calcTaxFor(debit, credit);
//
//        if (taxDebit <= taxDebitCredit) {
//            taxSystem = new TaxDebit();
//        } else {
//            taxSystem = new TaxDebitCredit();
//        }
//    }

    public void payTaxes() {
        int tax = taxSystem.calcTaxFor(debit, credit);
        System.out.printf("Компания %s уплатила налог в размере: %d руб.\n", title, tax);
        debit = 0;
        credit = 0;
    }

    public int applyDeals(Deal[] deals) {
        int difference;

        for (Deal deal : deals) {
            debit += deal.debitChange;
            credit += deal.creditChange;
        }
        difference = debit - credit;

        payTaxes();

        return difference;
    }
}
