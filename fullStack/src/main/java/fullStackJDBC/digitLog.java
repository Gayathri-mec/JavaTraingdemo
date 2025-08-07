package fullStackJDBC;

public class digitLog {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//			int num=23456;
//			System.out.println((int)(Math.log10(num)+1));
			
			int arr[]= {1,1,2,6,24,120,720,5040};
			int n=128;
			
			
			for(int i=arr.length-1;i>=0;i--) {
				if(arr[i]<=n) {
					int val=arr[i];
					int cnt=n/val;
					while(cnt-- >0) {
						System.out.print(i+" ");
					}
					n=n%arr[i];	
				}
				
			}
			char c6 = '\uface';
			System.out.println(c6);
			
	}

}
