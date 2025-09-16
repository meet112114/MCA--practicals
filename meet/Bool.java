class Bool{
	public static void main(String[] args){
	
	boolean a  = true;
	boolean b = false;
	boolean c = (!a&b) | (a&!b);
	boolean d = !a;

	System.out.println(" a : " + a + " " + " b : " +b);
	System.out.println( "a  &  b "  + (a &b));
	System.out.println( " a  |  b "  + (a|b));
	System.out.println( " a  ^  b "  + (a^b));
	System.out.println( "  (!a&b) | (a&!b) " + c);
	System.out.println( " !a  "  + d);
	}
}