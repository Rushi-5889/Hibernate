package com.tka.controller;

import java.util.List;
import java.util.Scanner;

import com.tka.entity.BankAccount;
import com.tka.service.BankAccountService;

public class BankAccountController {

	public static void main(String[] args) {

		int choice;
		Scanner scanner = new Scanner(System.in);
		boolean toContinue=true;

		BankAccountService service = new BankAccountService();

		do {
			System.out.println("1. Create Account");
			System.out.println("2. Show Account");
			System.out.println("3. Delete Account");
			System.out.println("4. Update Account");
			System.out.println("5. By Specific IDS");
			System.out.println("6. Show All Accounts");
			System.out.println("7. Show in ASC");
			System.out.println("8. Pagination");
			System.out.println("9. Restriction Ex 1");
			System.out.println("10. Restriction Ex 2");
			System.out.println("11. Specific Column");
			System.out.println("12. Max Balance Account");
			System.out.println("13. HQL 1");
			System.out.println("14. HQL 2");
			System.out.println("15. Aggretae Ex");

			System.out.println("0. Exit");

			System.out.println("Choose any operation");

			choice = scanner.nextInt();

			switch (choice) {
			case 1: {
				BankAccount account = new BankAccount("101", "Aa", 500, "SAVING", "2025-09-28", "Warje", "SBI0001");
				String msg = service.createAccount(account);
				System.out.println(msg);
				break;
			}
			case 2: {
				List<BankAccount> list = service.showAllAccount();
				for (BankAccount bankAccount : list) {
					bankAccount.display();
				}
				break;
			}
			case 3: {
				System.out.println("Enter Id To Delete Account");
				int id=scanner.nextInt();
				String msg = service.deleteAccount(id);
				System.out.println(msg);
				break;
			}
			case 4: {
				BankAccount account = new BankAccount(3, "10003", "Amol", 500, "SAVING", "2025-09-24", "Warje", "SBIN0001");
				String msg=service.updateAccount(account);
				if (msg!=null) {
				System.out.println( "Update Sucessfully "+msg);
				
				}
				else {
					System.out.println("pls enter the proper details");
				}
				break;
			}
			case 5: {
				List<BankAccount> list = service.getByIds();
				for (BankAccount bankAccount : list) {
					if(bankAccount!=null) {
						bankAccount.display();
					}
				}
				break;
			}
			case 6: {
				List<BankAccount> list = service.showAllAccount();
				for (BankAccount bankAccount : list) {
					bankAccount.display();
				}
				break;
			}
			case 7: {
				List<BankAccount>list =service.getAllInASC("accountHolderName");
				for (BankAccount bankAccount : list) {
					bankAccount.display();
				}
			}
			case 8: {
				System.out.println("Enter the StartFrom");
				int startFrom = scanner.nextInt();
				System.out.println("Enter the HowMany");
				int howMany =  scanner.nextInt();
				List<BankAccount>list = service.pagination(startFrom, howMany);
				for (BankAccount bankAccount : list) {
					bankAccount.display();
				}
				break;
			}
			case 9: {
				System.out.println("Enter the HoolderName");
				String holderName =scanner.nextLine();
				if (holderName.isEmpty())
					holderName = scanner.nextLine();
				System.out.println("Enter the Account type");
				String accType = scanner.nextLine();
				List<BankAccount>list = service.getByNameType(holderName, accType);
				for (BankAccount bankAccount : list) {
					bankAccount.display();
				}
				
				break;
			}
			case 10: {
				System.out.print("Enter the first character: ");
				char initial = scanner.next().charAt(0); // yahan se user input lega

				List<BankAccount> list = service.startWithInitial(initial);

				for (BankAccount bankAccount : list) {
				    bankAccount.display();
				}

				
				break;
			}
			case 11: {
				List<Object[]> list = service.getNameBalance();
				for (Object[] obj : list) {

					System.out.print(obj[0] + "\t");
					System.out.println(obj[1] + "\t");
					
				}
				break;
			}
			case 12: {
				 List<BankAccount> accounts = service.maxBalanceAccount();

			        for (BankAccount account : accounts) {
			            account.display();
			        }
				break;
			        }
			case 13: {
				  List<BankAccount> accounts = service.getAllAccountsHQL();

			        for (BankAccount account : accounts) {
			            account.display();
			        }
				break;
			}
			case 14: {
				 List<BankAccount> accounts = service.getAccountsWithBalanceGreaterThan(500);

			        for (BankAccount account : accounts) {
			            account.display();
			        }
				break;
			}
			case 15: {
				long count = (long) service.aggregateEx();
		        System.out.println("Total Bank Accounts: " + count);
				break;
			}
			case 0: {
				toContinue=false;
				break;
			}

			default:
				System.out.println("Invalid Choice ... 1-15");
				break;
			}

		} while (toContinue);
		
		System.err.println("App Terminated...");
	}

}
