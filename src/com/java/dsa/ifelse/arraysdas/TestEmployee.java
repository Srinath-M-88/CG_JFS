package com.java.dsa.ifelse.arraysdas;

public class TestEmployee {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee emp1 = new Employee(123, "keerthi", "kochi", 2000);
		Employee emp2 = new Employee(124, "deepthi", "hyd", 2000);
		Employee emp3 = new Employee(125, "sai", "delhi", 2000);
		Employee emp4 = new Employee(126, "nath", "ny", 2000);
		
		Employee employees[]= {emp1, emp2, emp3, emp4};
		for(Employee e:employees) {
			System.out.println(e);
			
		}


	}

}
