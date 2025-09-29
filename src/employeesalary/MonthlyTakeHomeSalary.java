package employeesalary;

public class MonthlyTakeHomeSalary {
	
	int Basicpay;
	int BOA;
	int bonus;
	float taxrate;
	
	
	 double CalculateMonthlyTakeHome () {
		 
		double PF = Basicpay*0.12;
		double MonthlyGross = (Basicpay+BOA+bonus) - PF;
		double YearlyGross = MonthlyGross*12;
		double yearlytax;
		
		if (YearlyGross<= 250000) {
				
				yearlytax = YearlyGross*0;
		}
		
		else if (YearlyGross > 250000 && YearlyGross <= 500000)
		{
			yearlytax = YearlyGross*0.05;
		}
		else if (YearlyGross > 500000 && YearlyGross <= 750000)
		{
			yearlytax = YearlyGross*0.10;
		}
		else if (YearlyGross > 750000 && YearlyGross <= 1000000)
		{
			yearlytax = YearlyGross*0.15;
		}
		else if (YearlyGross > 1000000 && YearlyGross <= 1250000)
		{
			yearlytax = YearlyGross*0.25;
		}
		else {
			yearlytax = YearlyGross*0.30;
		}
		
		double monthlytax = yearlytax/12;
		double MonthlyTakeHome = MonthlyGross - monthlytax;
		return MonthlyTakeHome;
	 }
	
	 public static void main(String[] args) {
		// TODO Auto-generated method stub

		MonthlyTakeHomeSalary Employee1 = new MonthlyTakeHomeSalary();
		Employee1.Basicpay = 7000;
		Employee1.BOA = 5000;
		Employee1.bonus = 2000;
		System.out.println("Employee1 Take home Salary "+ Employee1.CalculateMonthlyTakeHome());
		
		MonthlyTakeHomeSalary Employee2 = new MonthlyTakeHomeSalary();
		Employee2.Basicpay = 10000;
		Employee2.BOA = 7000;
		Employee2.bonus = 2500;
		System.out.println("Employee2 Take home Salary "+ Employee2.CalculateMonthlyTakeHome());
		
		MonthlyTakeHomeSalary Employee3 = new MonthlyTakeHomeSalary();
		Employee3.Basicpay = 12000;
		Employee3.BOA = 9000;
		Employee3.bonus = 3000;
		System.out.println("Employee3 Take home Salary "+ Employee3.CalculateMonthlyTakeHome());
		
		MonthlyTakeHomeSalary Employee4 = new MonthlyTakeHomeSalary();
		Employee4.Basicpay = 15000;
		Employee4.BOA = 10000;
		Employee4.bonus = 3500;
		System.out.println("Employee4 Take home Salary "+ Employee4.CalculateMonthlyTakeHome());
	}

}
