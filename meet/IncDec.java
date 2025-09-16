class IncDec{
	public static void main(String args[]){

	int a = 5;
	int b = 5;
	
	System.out.println("a : " + a  + "  " + "b : "+b);

	 a = ++b;
	System.out.println(" op :  int a = ++b " +"a : "+a +" " + "b : "+b);
	
	 b = a++;
	System.out.println(" op :  int b = a++"+"a : "+a +" " + "b : "+b);

	 a = --b;
	System.out.println(" op :  int a = --b " +"a : "+a +" " + "b : "+b);

	 b = a--;
	System.out.println(" op :  int b = a--;" +"a : "+a +" " + "b : "+b);
	}
}