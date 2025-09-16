import java.util.Scanner;
class Pnz{
	public static void main(String args[]){
	
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter Number  : ");
	int a = sc.nextInt();
	
	if(a>0){
System.out.println("positive: ");
}else if(a<0){
System.out.println("negative ");
}else{
System.out.println("Zero ");
}
	}
}