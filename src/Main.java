public class Main {
    public static void main(String[] args) {
        SimpleAccount simpleAccount = new SimpleAccount();
        simpleAccount.setBalance(1000);

        CreditAccount creditAccount = new CreditAccount(3000);
        creditAccount.setBalance(-1500);

//        System.out.println("Перевод суммы, превышающий баланс на simpleAccount: "
//                + simpleAccount.transfer(creditAccount, 1100));
//        System.out.println("Перевод суммы, доступной на simpleAccount: "
//                + simpleAccount.transfer(creditAccount, 1000));
//        System.out.println("Перевод суммы, превышающий установленный верхний порого на creditAccount: "
//                + simpleAccount.transfer(creditAccount, 1000));1000
//        System.out.println("Перевод суммы, превышающий кредитный лимит на creditAccount: "
//                + creditAccount.transfer(simpleAccount, 3000));
        System.out.println("Перевод доступной суммы на creditAccount: "
                + creditAccount.transfer(simpleAccount, 1000));

    }
}