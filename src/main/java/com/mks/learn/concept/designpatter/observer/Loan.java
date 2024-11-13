package com.mks.learn.concept.designpatter.observer;

public class Loan {

    private String type;
    private float itnerestRate;

    private String bank;

    private String mediaType;

    public Loan(final String type, final float itnerestRate, final String bank) {
        this.type = type;
        this.itnerestRate = itnerestRate;
        this.bank = bank;
    }

    public void setInterest(final float interest, LoanServiceImpl loanService) {
        this.itnerestRate = interest;
        loanService.notifyObserver(interest);
    }

    public String getType() {
        return type;
    }

    public float getIterestRate() {
        return itnerestRate;
    }

    public String getBank() {
        return bank;
    }
}
