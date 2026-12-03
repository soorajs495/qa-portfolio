package PackageSampleJava1;

public class ClassSampleJava1 {

	public int addNumbers(int a, int b)
	{
	int sum=a+b;
	return sum;
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num1=25;
		int num2=15;
		ClassSampleJava1 obj= new ClassSampleJava1();
		int result= obj.addNumbers(num1,num2);
		System.out.println("Sum is:"+ result);
	}

}
