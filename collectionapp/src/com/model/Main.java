package com.model;

import java.util.LinkedList;

public class Main {

	public static void main(String[] args) {

		// Create LinkedList
		LinkedList<Transaction> transactions = new LinkedList<>();

		// 1. add() - Add transactions
		transactions.add(new Transaction(101, "DEPOSIT", 10000));

		transactions.add(new Transaction(102, "WITHDRAWAL", 5000));

		transactions.add(new Transaction(103, "DEPOSIT", 15000));

		transactions.add(new Transaction(104, "WITHDRAWAL", 3000));

		System.out.println("--- TRANSACTION HISTORY ---");

		transactions.forEach(System.out::println);

		// 2. addFirst() - Add transaction at beginning
		transactions.addFirst(new Transaction(100, "DEPOSIT", 20000));

		System.out.println("\n--- AFTER ADDFIRST ---");

		transactions.forEach(System.out::println);

		// 3. addLast() - Add transaction at end
		transactions.addLast(new Transaction(105, "DEPOSIT", 8000));

		// 4. getFirst() - Get first transaction
		System.out.println("\nFirst Transaction:");

		System.out.println(transactions.getFirst());

		// 5. getLast() - Get last transaction
		System.out.println("\nLast Transaction:");

		System.out.println(transactions.getLast());

		// 6. get(index) - Access by position
		System.out.println("\nTransaction at Index 2:");

		System.out.println(transactions.get(2));

		// 7. removeFirst() - Remove first transaction
		transactions.removeFirst();

		// 8. removeLast() - Remove last transaction
		transactions.removeLast();

		// 9. size() - Count transactions
		System.out.println("\nTotal Transactions: " + transactions.size());

		// 10. contains() - Check transaction
		boolean exists = transactions.contains(new Transaction(102, "WITHDRAWAL", 5000));

		System.out.println("\nTransaction Exists: " + exists);

		// 11. Lambda - Display transactions
		System.out.println("\n--- USING LAMBDA ---");

		transactions.forEach(transaction -> System.out.println(transaction));

	}
}