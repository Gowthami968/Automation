package Gowthamijava;

public class operands {

	public static void main(String[] args) {
		int a=25; int b = 5;
		int c;
        c=a+b;
       
        //Arithmetic operands
	
		System.out.println(c); 
		System.out.println(a-b);
		System.out.println(a*b);
		System.out.println(a/b);
		System.out.println(a%b);
     
		//Logical operands
		boolean x=true;
		boolean y=false;
		System.out.println(x&&y);
		System.out.println(x||y);
		System.out.println(!x);
		System.out.println(!y);
		
		//Comparison operands
		
		System.out.println(a>b);
		System.out.println(a<b);
		System.out.println(a==b);
		System.out.println(a!=b);
	}

	
}
