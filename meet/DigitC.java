import java.util.Scanner;
class DigitC{
	public static void main(String args[]){
	
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter Number  : ");
	int a = sc.nextInt();
	
	int counter = 0;
	while( a != 0 ){
	a /= 10;
	counter ++;
}
	
	System.out.println(counter);

	}
}