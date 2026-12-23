package com.model;

public class Transaction {

    private int transactionId;
    private String transactionType;
    private double amount;

    public Transaction(int transactionId,
                       String transactionType,
                       double amount) {

        this.transactionId = transactionId;
        this.transactionType = transactionType;
        this.amount = amount;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public String toString() {

        return "Transaction ID: " + transactionId
                + " | Type: " + transactionType
                + " | Amount: " + amount;
    }
    
    @Override
    public boolean equals(Object obj) {
		if (this == obj) return true;
		if (obj == null || getClass() != obj.getClass()) return false;

		Transaction that = (Transaction) obj;

		if (transactionId != that.transactionId) return false;
		if (Double.compare(that.amount, amount) != 0) return false;
		return transactionType != null ? transactionType.equals(that.transactionType) : that.transactionType == null;
	}
}
