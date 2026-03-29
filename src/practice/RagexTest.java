package practice;

public class RagexTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Check only alphabets
		String input1 = "abc";
		
		boolean regx1 = input1.matches("[a-zA-Z]+");
		System.out.println(regx1);
		
		//Check Only Numbers
		
		String input2 = "123";
		
		boolean regx2 = input2.matches("\\d+");
		System.out.println(regx2);
		
		//Check Numbers+Alphabets
		
				String input3 = "abcZ123";
				
				boolean regx3 = input3.matches("[a-zA-Z0-9]+");
				System.out.println(regx3);
				
		//Must Contain Both Letters AND Numbers
				String input4 = "abcZ123";
				
				boolean regx4 = input4.matches("[a-zA-Z0-9]+");
				System.out.println(regx4);
				
		//
	}

}
