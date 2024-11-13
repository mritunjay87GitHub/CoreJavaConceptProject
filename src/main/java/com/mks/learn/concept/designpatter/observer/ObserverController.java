package com.mks.learn.concept.designpatter.observer;

public class ObserverController {

    public static void main(String []args) {
        System.out.println("Observer Design Pattern...");

        NewspaperServiceImpl printMedia = new NewspaperServiceImpl();
        InternateServiceImpl onlineMedia = new InternateServiceImpl();

        Loan personalLoan = new Loan("Personal Loan",13.5f,"SBI");

        LoanServiceImpl loanService = new LoanServiceImpl();

        loanService.registerObserver(printMedia);
        loanService.registerObserver(onlineMedia);

        personalLoan.setInterest(15.5f,loanService);


    }
}
