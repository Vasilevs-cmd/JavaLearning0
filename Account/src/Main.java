public class Main {
    static void main() {
        System.out.println(1);
        SimpleAccount simpleAccount = new SimpleAccount();
        CreditAccount creditAccount = new CreditAccount(-10000);
        System.out.println(simpleAccount.balance);
        System.out.println(creditAccount.balance);
        System.out.println(creditAccount.limit);

        System.out.println(2);
        System.out.println(simpleAccount.add(20000));
        System.out.println(creditAccount.add(5000));
        System.out.println(simpleAccount.balance);
        System.out.println(creditAccount.balance);

        System.out.println(3);
        System.out.println(simpleAccount.pay(5000));
        System.out.println(creditAccount.pay(5000));
        System.out.println(simpleAccount.balance);
        System.out.println(creditAccount.balance);

        System.out.println(4);
        System.out.println(simpleAccount.pay(50000));
        System.out.println(creditAccount.pay(15000));
        System.out.println(simpleAccount.balance);
        System.out.println(creditAccount.balance);

        System.out.println(5);
        System.out.println(simpleAccount.transfer(creditAccount,50000));
        System.out.println(simpleAccount.balance);
        System.out.println(creditAccount.balance);

        System.out.println(6);
        System.out.println(simpleAccount.transfer(creditAccount,6000));
        System.out.println(simpleAccount.balance);
        System.out.println(creditAccount.balance);

        System.out.println(7);
        System.out.println(simpleAccount.transfer(creditAccount,4000));
        System.out.println(simpleAccount.balance);
        System.out.println(creditAccount.balance);

        System.out.println(8);
        System.out.println(creditAccount.transfer(simpleAccount, 15000));
        System.out.println(simpleAccount.balance);
        System.out.println(creditAccount.balance);

        System.out.println(9);
        System.out.println(creditAccount.transfer(simpleAccount, 5000));
        System.out.println(simpleAccount.balance);
        System.out.println(creditAccount.balance);
    }
}
