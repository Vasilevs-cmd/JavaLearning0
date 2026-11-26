import deals.Deal;
import deals.Expenditure;
import deals.Sale;
import taxes.TaxDebitCredit;
import taxes.TaxDebit;

public class Main {
    static void main() {
        Company hornsAndHooves = new Company("\"Horns And Hooves LTD\"", new TaxDebit());
        Company sharashkinOffice = new Company("\"Sharashkin Office\"", new TaxDebitCredit());

        Deal[] deals = new Deal[5];
        deals[0] = new Sale("Bread", 10000);
        deals[1] = new Expenditure("Coffee Machine", 4000);
        deals[2] = new Sale("Sugar", 5000);
        deals[3] = new Expenditure("Coffee", 7000);
        deals[4] = new Sale("Salt", 8000);

        hornsAndHooves.shiftMoney(3000);
        hornsAndHooves.shiftMoney(-4000);
        hornsAndHooves.shiftMoney(500);

        sharashkinOffice.shiftMoney(3000);
        sharashkinOffice.shiftMoney(-4000);
        sharashkinOffice.shiftMoney(500);

        System.out.println(hornsAndHooves.applyDeals(deals) + "");
        System.out.println(sharashkinOffice.applyDeals(deals) + "");

//        hornsAndHooves.payTaxes();
//        sharashkinOffice.payTaxes();
    }
}
