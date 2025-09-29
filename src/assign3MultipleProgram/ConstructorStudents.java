package assign3MultipleProgram;

public class ConstructorStudents {

	float m1;
	float m2;
	float m3;
	float m4;
	
	float sumoutput;
	float averageoutput;
	
	
	
	public ConstructorStudents (float mark1, float mark2, float mark3,float mark4)
	{
		m1 = mark1;
		m2 = mark2;
		m3 = mark3;
		m4 = mark4;
	}
	public ConstructorStudents ()
	{
		m1 = 35;
		m2 = 35;
		m3 = 35;
		m4 = 35;
		
	}public ConstructorStudents (float mark1)
	{
		m1 = mark1;
		m3 = 35;
		m2 = 35;
		m4 = 35;
	}public ConstructorStudents (float mark1, float mark2)
	{
		m1 = mark1;
		m2 = mark2;
		m3 = 35;
		m4 = 35;
		
	}
	
	float calculatesum ()
	{
		 sumoutput = m1+m2+m3+m4;
		return(sumoutput);
	}
	
	float averagesum(){
		 averageoutput = sumoutput/4;
		 return (averageoutput);
	}
	public static void main(String[] args) {
		
		
		
		ConstructorStudents cs1 = new ConstructorStudents(78.8f,77.7f,80.6f,80.8f);
		System.out.println("Studen 1 toatal marks is " + cs1.calculatesum());
		System.out.println("Studen 1 Average marks is " + cs1.averagesum());
		
		ConstructorStudents cs2 = new ConstructorStudents(80.8f);
		System.out.println("Studen 2 toatal marks is " + cs2.calculatesum());
		System.out.println("Studen 2 Average marks is " + cs2.averagesum());
		
		ConstructorStudents cs3 = new ConstructorStudents(80f,80f);
		System.out.println("Studen 3 toatal marks is " + cs3.calculatesum());
		System.out.println("Studen 3 Average marks is " + cs3.averagesum());
		
		ConstructorStudents cs4 = new ConstructorStudents(100,100,50,50);
		System.out.println("Studen 4 toatal marks is " + cs4.calculatesum());
		System.out.println("Studen 4 Average marks is " + cs4.averagesum());
		
	}
	
	
}
