package fullStackJDBC;

public class wipro {

	public static String modified(String input1) {
		String input[]=input1.split(" ");
		int n=input.length;
		String ans="";
		for(int i=0;i<input.length;i++) {
			String cur=shift(input[i]);
			ans=ans+cur;
			if(i<n-1) {
				ans+=" ";
			}
			
		}	  
		return ans;
	}
	 public static String shift(String str) {
		int D=str.length();
		String res="";
		for(int i=0;i<D;i++) {
			char c=str.charAt(i);
			char shift = c;
			if(Character.isLowerCase(c)) {
				shift=(char)(c+D);
				if(shift>'z') {
					shift='z';
				}
			}
			else if (Character.isUpperCase(c)) {
	            shift = (char)(c+ D);
	            if (shift > 'Z') shift = 'Z';
	        }
	        res += shift;

		}
		return res;
	}
	public static void main(String[] args) {

			String input="Hi Hell";
			System.out.println(modified(input));
	}

}
