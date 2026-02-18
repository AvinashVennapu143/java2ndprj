
public class Method {

	public static void main(String[] args) {
		String g= "hello";
		char c= 'a';
		
		float x=20.0f;
		double z=40.22;
	   int a=30;
		int b=23;
		mal(g,c);
	
	
		
		Dev o= new Dev();
		o.greet();
	
	
		add(a, 80);
		sub(a, 80);
		mul(x, z);
		cal(33.0f, 22.44);
		 

	}
	public static void add(int c, int d) {
		System.out.println(c + d);
		
		
		}


public static void sub(int c, int d) {
	System.out.println(c - d);	
	}
public static void mul(float c, double d) {
	System.out.println(c * d);	
	}
public static void cal(float f, double g) {
	System.out.println(f - g);	
	}
public static void mal(String g, char c) {
	System.out.println(g+c);	
	}


}
