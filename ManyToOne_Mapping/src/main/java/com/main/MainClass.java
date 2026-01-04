package com.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Bank;
import com.entity.Employee;

public class MainClass {
	public static void main(String[] args) {

		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Employee.class);
		cfg.addAnnotatedClass(Bank.class);

		SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();

		Bank bank = new Bank();
		bank.setBankId(1);
		bank.setBankName("SBI");
		bank.setBranch("Pune");

		Employee e1 = new Employee();
		e1.setEmpId(701);
		e1.setEmpName("Amit");
		e1.setSalary(30000);
		e1.setBank(bank);

		Employee e2 = new Employee();
		e2.setEmpId(702);
		e2.setEmpName("Tanu");
		e2.setSalary(35000);
		e2.setBank(bank);

		Employee e3 = new Employee();
		e3.setEmpId(703);
		e3.setEmpName("Sagar");
		e3.setSalary(40000);
		e3.setBank(bank);

		ss.persist(bank);
		ss.persist(e1);
		ss.persist(e2);
		ss.persist(e3);
		System.out.println("Data is inserted...");
		tr.commit();
		ss.close();

	}
}