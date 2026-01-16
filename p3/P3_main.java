package p3;

public class P3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(kapitalN(100,5));
		
	}
public static int kapitalN(double a,int n) {
	if(n==0) {return (int)a;}
	else {
	return  (kapitalN((int)a*1.05,n-1));
}
	

}}
