package classstudent01;

public class Students {

	int English ;
	int Math ;
	int Science;
	int Social;

	int totaloutput;
	int averageoutput;
	
	
	int totalmarks (){
		totaloutput = English+Math+Science+Social;
		System.out.println("the total marks of the student " + totaloutput);
		return totaloutput;
	}
	
	void averagemarks(){
		averageoutput = totaloutput/4;
		System.out.println("the average marks of the student " + averageoutput);
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Students student01 = new Students();
		student01.English = 75;
		student01.Math = 80;
		student01.Science = 85;
		student01.Social = 89;
		student01.totalmarks();
		student01.averagemarks();
		
		
		
		Students student02 = new Students();
		student02.English = 85;
		student02.Math = 90;
		student02.Science = 95;
		student02.Social = 88;
		student02.totalmarks();
		student02.averagemarks();
		
		Students student03 = new Students();
		student03.English = 77;
		student03.Math = 88;
		student03.Science = 75;
		student03.Social = 69;
		student03.totalmarks();
		student03.averagemarks();
		
		
		Students student04 = new Students();
		student04.English = 65;
		student04.Math = 70;
		student04.Science = 65;
		student04.Social = 79;
		student04.totalmarks();
		student04.averagemarks();
		
		
	}
	
}

	
	


