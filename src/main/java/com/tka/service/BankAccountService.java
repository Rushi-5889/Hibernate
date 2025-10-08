package com.tka.service;

import java.security.Provider.Service;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import com.tka.dao.BankAccountDao;
import com.tka.entity.BankAccount;

public class BankAccountService {
	
	BankAccountDao dao=new BankAccountDao();
	Scanner scanner=new Scanner(System.in);
	
	public String createAccount(BankAccount account) {
		String msg = dao.createAccount(account);
		return msg;
		
	}
	
	public List<BankAccount> showAllAccount(){
		List<BankAccount> list = dao.showAllAccount();
		return list;
		
	}
	
	public String deleteAccount(int id) {
		String msg = dao.deleteAccount(id);
		return msg;
		
	}
	
	
	public String updateAccount(BankAccount account) {
		String msg =dao.updateAccount(account);
		return msg;
		
	}
	
	public List<BankAccount> getByIds(){
		System.out.println("Todata IDS");
		int totalIds=scanner.nextInt();
		List<Integer> ids=new ArrayList<Integer>();
		for(int i=0;i<totalIds;i++) {
			System.out.println("Enter Id ");
			int id=scanner.nextInt();
			ids.add(id);
		}
		
		List<BankAccount> list = dao.getByIds(ids);
		return list;
		
	}
	
	public List<BankAccount> getAllAccount(){
		
		List<BankAccount>list= dao.getAllAccount();
		return list;
		
	}
	
	public List<BankAccount> getAllInASC(String propertyName){
		List<BankAccount>list =dao.getAllInASC(propertyName);
		return list;
	}
	
	public List<BankAccount> pagination(int startFrom, int howMany){
		List<BankAccount>list = dao.pagination(startFrom, howMany);
		return list;
	}
	
	public List<BankAccount> getByNameType (String holderName,String accType){
		List<BankAccount>list = dao.getByNameType(holderName, accType);
		
		return list;
		
	}
	
	public List<BankAccount> startWithInitial(char initial){
		List<BankAccount>list = dao.startWithInitial(initial);
		return list;
		
	}
	
	public List<Object[]> getNameBalance() {
		List<Object[]> list = dao.getNameBalance();
		return list;
		
	}
	
	public List<BankAccount> maxBalanceAccount(){
		return dao.maxBalanceAccount();
		
	}
	
	public List<BankAccount> getAllAccountsHQL() {
		
		return dao.getAllAccountsHQL();
		
	}
	
	public List<BankAccount> getAccountsWithBalanceGreaterThan(double balance) {
		return dao.getAccountsWithBalanceGreaterThan(balance);
		
	}
	
	public double aggregateEx() {
		return dao.aggregateEx();
		
	}
	
}
