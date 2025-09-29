package classstudent01;

public class StudentUpdatedCode {

	int English ;
	int Math ;
	int Science;
	int Social;

	int totaloutput;
	int averageoutput;
	
	
	int totalmarks (){
		totaloutput = English+Math+Science+Social;
		return totaloutput;
	}
	
	int averagemarks(){
		averageoutput = totaloutput/4;
		return averageoutput;
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		StudentUpdatedCode student01 = new StudentUpdatedCode();
		student01.English = 75;
		student01.Math = 80;
		student01.Science = 85;
		student01.Social = 89;
		System.out.println("the total marks of the student 1 "+ student01.totalmarks());
		System.out.println("the average marks of the student 1 " + student01.averagemarks());
		
		
		
		StudentUpdatedCode student02 = new StudentUpdatedCode();
		student02.English = 85;
		student02.Math = 90;
		student02.Science = 95;
		student02.Social = 88;
		System.out.println("the total marks of the student 2 "+ student02.totalmarks());
		System.out.println("the average marks of the student 2 " + student02.averagemarks());
		
		StudentUpdatedCode student03 = new StudentUpdatedCode();
		student03.English = 77;
		student03.Math = 88;
		student03.Science = 75;
		student03.Social = 69;
		System.out.println("the total marks of the student 3 "+ student03.totalmarks());
		System.out.println("the average marks of the student 3 " + student03.averagemarks());
		
		
		StudentUpdatedCode student04 = new StudentUpdatedCode();
		student04.English = 65;
		student04.Math = 70;
		student04.Science = 65;
		student04.Social = 79;
		System.out.println("the total marks of the student 4 "+ student04.totalmarks());
		System.out.println("the average marks of the student 4 " + student04.averagemarks());
		
		
	}
	
}

	
	


