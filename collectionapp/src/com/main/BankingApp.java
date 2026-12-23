package com.main;

import java.util.List;

import com.dao.BankingDAO;
import com.dao.BankingDaoImpl;
import com.exception.BankException;
import com.model.AccountType;
import com.model.BankAccount;

public class BankingApp {

	public static void main(String[] args) {
		BankingDAO bankingDAO= new BankingDaoImpl();
		/*
		 * 
		 * System.out.println("Loading account");
		 * bankingDAO.loadAllAccounts().forEach(System.out::println);
		 
		 System.out.println("========================================");
		 System.out.println("Sort by balance");
		 List<BankAccount> accounts= bankingDAO.loadAllAccounts();
		 
		 accounts.sort((a,b) -> Double.compare(a.balance(), b.balance()));
		 accounts.forEach(System.out::println);
		 
		 System.out.println("Sort by Name");
		 List<BankAccount> accounts2= bankingDAO.loadAllAccounts();
		 accounts2.sort((a,b) -> a.customerName().compareTo(b.customerName()));
		 accounts2.forEach(System.out::println);
		 
		 System.out.println("Loading default account");
		 bankingDAO.loadAllAccounts().forEach(System.out::println);
		 
		 System.out.println("print customer name ");
		 bankingDAO.loadAllAccounts().stream().map(acc -> acc.customerName()).forEach(System.out::println);
		 
		 System.out.println("print count > 2500 ");
		long count= bankingDAO.loadAllAccounts().stream().filter(acc ->acc.balance() >2500).count();
		 System.out.println("Total Customers : "+ count);
		 
		 System.out.println("print min and max balance");
		 BankAccount richest= bankingDAO.loadAllAccounts().stream().max((a,b)-> Double.compare(a.balance(), b.balance()))
				 .orElseThrow();
		 BankAccount lowest= bankingDAO.loadAllAccounts().stream().min((a,b)-> Double.compare(a.balance(), b.balance()))
				 .orElseThrow();
		 System.out.println("Richest Customers : "+ richest);
		 System.out.println("lowest Customers : "+ lowest);
		 
		 System.out.println("print first top ");
			BankAccount acc= bankingDAO.loadAllAccounts()
					.stream()
					.filter(a ->a.balance() >2500)
					.findFirst().
					orElse(null);
			 System.out.println("Total Customers : "+ acc);
			 
		
			 System.out.println("print matches anyMatch ");
				boolean acc= bankingDAO.loadAllAccounts()
						.stream()
						.anyMatch(a -> a.balance() >3000);
				 System.out.println("Total Customers : "+ acc);
				 	
				 System.out.println("print matches allMatch ");
					boolean acc= bankingDAO.loadAllAccounts()
							.stream()
							.allMatch(a -> a.balance() >0);
					 System.out.println("Total Customers : "+ acc);
					 
					  */
					 
					 System.out.println("print matches noneMatch ");
						boolean acc= bankingDAO.loadAllAccounts()
								.stream()
								.noneMatch(a -> a.balance() < 0);
						 System.out.println( acc);
	}
	

}
