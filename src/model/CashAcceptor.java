package model;

public class CashAcceptor implements PaymentAcceptor {
    private int amount;

    public CashAcceptor(int amount) {
        this.amount = amount;
    }

    @Override
    public int getAmount() {
        return amount;
    }

    @Override
    public void setAmount(int amount) {
        this.amount = amount;
    }
}
