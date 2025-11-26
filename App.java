package com.demo;

import java.util.Random;
import org.hibernate.Session;
import org.hibernate.Transaction;
import com.config.HBUtils;
import com.model.Employee;

public class App {
	public static void main(String[] args) {
		Session session = HBUtils.sf.openSession();
		Transaction tx = session.beginTransaction();

		String name[] = { "Aarav Patil", "Vivaan Sharma", "Arjun Gupta", "Aditya Singh", "Rohan Jadhav",
				"Siddharth Kulkarni", "Yash Deshmukh", "Kunal Joshi", "Raj Reddy", "Om Patil", "Priya Nair",
				"Sneha Iyer", "Kavya Khan", "Anjali Shaikh", "Pooja Mehta", "Riya Goyal", "Nisha Choudhary",
				"Aishwarya Thakur", "Vaishnavi Dhage", "Neha Yadav" };
		String designation[] = { "Software Engineer", "Junior Software Developer", "Senior Software Developer",
				"Full Stack Developer", "Backend Developer", "Frontend Developer", "Java Developer", "Python Developer",
				"DevOps Engineer", "Cloud Engineer", "Data Engineer", "Data Analyst", "Data Scientist",
				"Machine Learning Engineer", "QA Engineer", "Automation Tester", "Manual Tester", "UI/UX Designer",
				"System Administrator", "Network Engineer", "Cyber Security Analyst", "Database Administrator",
				"IT Support Engineer", "Product Manager", "Project Manager", "Business Analyst", "Solution Architect",
				"Technical Lead" };
		String company[] = { "TCS", "Infosys", "Wipro", "HCL Technologies", "Tech Mahindra", "Cognizant", "Accenture",
				"Capgemini", "IBM", "Oracle", "Microsoft", "Google", "Amazon", "Meta", "SAP", "Dell Technologies",
				"Cisco", "Siemens", "Adobe", "Salesforce", "Uber", "Qualcomm", "HP", "Mindtree", "LTI", "Mphasis",
				"Persistent Systems", "Zoho", "Freshworks", "BYJU'S" };
		Random r = new Random();
		for (int i = 1; i <= 5000; i++) {
			Employee e = new Employee();
			StringBuilder sb = new StringBuilder();
			for (int j = 1; j <= 10; j++)
				sb.append((char) (r.nextInt(26) + 65));
			e.setName(name[r.nextInt(name.length)]);
			e.setDesignation(designation[r.nextInt(designation.length)]);
			e.setCompany(company[r.nextInt(company.length)]);
			e.setSalary(r.nextInt(100)*10000);
			session.save(e);
			System.out.println(e);
		}
		tx.commit();
		session.close();
	}
}
