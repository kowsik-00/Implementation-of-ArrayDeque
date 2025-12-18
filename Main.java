import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayDeque<String> Front=new ArrayDeque<>(5);
		ArrayDeque<String> Back =new ArrayDeque<>(5);
		System.out.println("Enter the value for parentheses check :-");
//		String input="() {([](()[]({)[i]([)) {([])}([]())[](})[i](])) {(()) {([])}{}}}() {()}{()}";
//		String input ="()(((()))){{()}}";
		String input = sc.nextLine();
		String[] splited = input.split("");
	
		boolean result=true;
		
		loop:for (int i = 0; i < splited.length; i++) {
			if (splited[i].equals("(")||splited[i].equals("{")||splited[i].equals("[")) {
				Front.push(splited[i]);
				
			}
			else if (splited[i].equals(")")||splited[i].equals("}")||splited[i].equals("]")) {
				if (Front.size()>Back.size()) {
					Back.push(splited[i]);
					result=true;
				}else {
					result=false;
					break loop;
				}
			}
		}
		
		
		if (result && (Front.size()==Back.size())) {
			System.out.println("All correct  (ArrayDeque is used)");
		}else {
			System.err.println("Error You did not properly close the brackets.(ArrayDeque is used)");
		}
		
	}

	
}
