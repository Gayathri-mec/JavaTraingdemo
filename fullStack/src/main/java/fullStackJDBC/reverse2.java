package fullStackJDBC;

public class reverse2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=12345;
		int n=num;
		int cnt=0;
		int rev=0;
		while(num>0) {
			int last=num%10;
			rev=(rev*10)+last;
			num/=10;
		}
		System.out.println(rev);
		
		int ans=0;
		while(rev>0) {
			int last=rev%100;
			if(last>9) {
				ans=(ans*100)+last;
				rev/=100;
			}
			else {
				ans=(ans*10)+last;
				rev/=10;
			}
			
		}
		System.out.println();
		System.out.println(ans);
		
	}

}
