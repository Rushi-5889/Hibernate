package com.tka.dao;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.criterion.LogicalExpression;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.criterion.SimpleExpression;

import com.tka.config.HibernateConfig;
import com.tka.entity.BankAccount;

public class BankAccountDao {
	SessionFactory sf = HibernateConfig.getSessionFactory();

	public String createAccount(BankAccount account) {
		Session session = sf.openSession();
		Transaction tr = session.beginTransaction();
		session.save(account);
		tr.commit();
		session.close();
		return "Account Created ";

	}

	public List<BankAccount> showAllAccount() {
		Session session = sf.openSession();
		Criteria criteria = session.createCriteria(BankAccount.class);
		List<BankAccount> list = criteria.list();
		session.close();
		return list;

	}

	public String deleteAccount(int id) {
		Session session = sf.openSession();

		BankAccount bankAccount = session.get(BankAccount.class, id);
		
		if(bankAccount!=null) {
			Transaction tr = session.beginTransaction();
			session.delete(bankAccount);
			tr.commit();
			return "Account Deleted ";
		}else {
			return "Account Not Exist with ID : "+id;
		}

		

	}

	public String updateAccount(BankAccount account  ) {
		Session session = sf.openSession();
		
		Transaction tr = session.beginTransaction();
		session.update(account);
		tr.commit();
		
		
		
		
		return null;

	}

	public List<BankAccount> getByIds(List<Integer> ids) {
		
		Session session = sf.openSession();
		
		List<BankAccount> list = session.byMultipleIds(BankAccount.class).multiLoad(ids);
		return list;

	}

	public List<BankAccount> getAllAccount() {
		
		Session session = sf.openSession();
		Criteria criteria = session.createCriteria(BankAccount.class);
		List<BankAccount> list = criteria.list();
		session.close();
		return list;
		
		

	}

	public List<BankAccount> getAllInASC(String propertyName) {
		
		Session  session = sf.openSession();

		Criteria criteria = session.createCriteria(BankAccount.class);
		
		criteria.addOrder(Order.asc("accountHolderName"));
		
		List<BankAccount> list = criteria.list();
		
		session.close();
		
		
		return list;
	}

	public List<BankAccount> pagination(int startFrom, int howMany) {
		
	Session session = sf.openSession();
		
		
		Criteria criteria = session.createCriteria(BankAccount.class);
		
		criteria.setFirstResult(startFrom);
		criteria.setMaxResults(howMany);
		
		List<BankAccount> list = criteria.list();
		
		
		return list;
	}

	public List<BankAccount> getByNameType(String holderName, String accType) {
		
		Session session = sf.openSession();

		Criteria criteria = session.createCriteria(BankAccount.class);


		SimpleExpression holderName1 = Restrictions.eq("accountHolderName", holderName);
		SimpleExpression accountType = Restrictions.eq("accountType", accType);

		LogicalExpression or = Restrictions.or(holderName1, accountType);

		criteria.add(or);
		List<BankAccount> list = criteria.list();
		return list;

	}

	public List<BankAccount> startWithInitial(char initial) {
	    Session session = sf.openSession();

	    Criteria criteria = session.createCriteria(BankAccount.class);

	  
	    String pattern = initial + "%";
	    SimpleExpression like = Restrictions.like("accountHolderName", pattern);

	    criteria.add(like);

	    List<BankAccount> list = criteria.list();
	    session.close();
	    return list;

	}

	public List<Object[]> getNameBalance() {
		
		Session session = sf.openSession();
		String hql = "select accountHolderName,balance from BankAccount";
		Query query = session.createQuery(hql);
		List<Object[]> list = query.list();
		
		return list;

	}

	public List<BankAccount> maxBalanceAccount() {
		Session session = sf.openSession();

        // Step 1: Maximum balance nikalna
        Criteria criteria1 = session.createCriteria(BankAccount.class);
        criteria1.setProjection(Projections.max("balance"));
        List<Double> maxList = criteria1.list();
        double maxBalance = maxList.get(0);

        // Step 2: Us balance wale accounts fetch karna
        Criteria criteria2 = session.createCriteria(BankAccount.class);
        SimpleExpression eq = Restrictions.eq("balance", maxBalance);
        criteria2.add(eq);
        List<BankAccount> accounts = criteria2.list();

       
        return accounts;
		
		
		

	}

	public List<BankAccount> getAllAccountsHQL() {
		Session session = sf.openSession();

        String hql = "from BankAccount";
        Query<BankAccount> query = session.createQuery(hql, BankAccount.class);
        List<BankAccount> list = query.list();

        session.close();
        return list;
		

	}

	public List<BankAccount> getAccountsWithBalanceGreaterThan(double balance) {
		Session session = sf.openSession();

        String hql = "from BankAccount where balance > :balance";
        Query<BankAccount> query = session.createQuery(hql, BankAccount.class);
        query.setParameter("balance", balance);

        List<BankAccount> list = query.list();

        session.close();
        return list;

	}

	public double aggregateEx() {
		 Session session = sf.openSession();

	        Criteria criteria = session.createCriteria(BankAccount.class);
	        criteria.setProjection(Projections.rowCount());

	        List<Long> list = criteria.list();
	        long count = list.get(0);

	        session.close();
	        return count;
	}

}
