package ca.sheridancollege.johnavro;

public class MathUtils {
	
	public static int addPositive(int i, int j) {
		if(i<0 || j<0) {
			return -1;
		}
		return i+j;
	}
	public static int addNegative(int i, int j) {
		if(i>0 || j>0) {
			return 1;
		}
		return i+j;
	}

	public static int addNegativePostive(int i, int j) {
		if(i>0 || j<0) {
			return -10000;
		}
		System.out.print(i+j);
		return i+j;
	}
	public static int multiply(int i, int j) {
		return i*j;
	}
	public static int substract(int i, int j) {
		return i-j;
	}
	public static int divide(int i,int j) {
		if(j==0) {
			return -10000;
		}
		return i/j;
	}
	public Object divide2(int i,int j) {
		return i/j;
	}
	
}
