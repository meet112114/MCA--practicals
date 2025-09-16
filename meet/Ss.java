class Ss{
	public static void main(String args[]){

	int a = 5;
	int b = 7;
	
	if ( a < b || (a/0 == 10)){ 
System.out.println(" Divide by zero not performed ");
}

if ( a > b && (a/0 == 10)){ 
System.out.println(" Divide by zero not performed ");
}else{
System.out.println(" False statement ");
}

	
	}
}