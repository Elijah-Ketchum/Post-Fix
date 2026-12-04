package classes;
import java.util.Scanner;
import java.util.ArrayList;

public class Test {
	
	public static void main(String[] args) {
		
		/* 
		 * accept input:
		 * 2 3 4 + *
		 * push all 3 numbers
		 * when dectect "+", add the previous two listed numbers
		 * 	in this case, 3 and 4.  this gives us 7.  pop 3, pop 4, push 7
		 * now we have "2 7 *"
		 * when dectect "*", multiply the previous two listed
		 * 	numbers.  in this case, 2 and 7. this gives us 14.  pop 7, pop 2, push 14
		 * finally, pop the final product, which is 14
		 *
		 * print "2 3 4 + * computes to 14"
		*/
		LinkedStack<Integer> myStack = new LinkedStack<>();
		
		char[] numbers = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
		
		// user input
		Scanner myObj = new Scanner(System.in);
		System.out.println("input the number and symbol stuff [NUMBERS SHOULD BE SINGLE DIGIT INTEGERS ONLY]");
		String userInput = myObj.nextLine();
		
		int pushToStackInt;
		String charToString;
		ArrayList<Character> operands = new ArrayList<Character>();
		
		// cycle through input and push numbers into stack
		for (int i = 0; i < userInput.length(); i++) {
			
			// cycle through array of numbers
			for (int myInteger : numbers) {
				
				// is character a space?
				if (userInput.charAt(i) == ' ') {
					// System.out.println("TEST: SPACE DETECTED");
					break;
				}
				
				// is the character an operand?
				else if (userInput.charAt(i) == '+' || userInput.charAt(i) == '-' || userInput.charAt(i) == '*' || userInput.charAt(i) == '/') {
					// System.out.println("TEST: OPERAND (" + userInput.charAt(i) + ") DETECTED");
					operands.add(userInput.charAt(i));
					break;
				}
				
				// is character an integer?
				else if (userInput.charAt(i) == myInteger) {
					
					charToString = String.valueOf(userInput.charAt(i));	//-the character is turned to a string
					pushToStackInt = Integer.parseInt(charToString);		//-the string is turned into an int
					myStack.push(pushToStackInt);						//-the int is pushed into the stack
					System.out.println(myStack.top() + " push");			//-print confirming push
					break;
				}
				
			}
		}
		
		int number1;
		int number2;
		int result = -999;
		while (operands.size() > 0) {
			
			//	pop the two numbers that will be mathed
			number1 = myStack.top();
			myStack.pop();
			number2 = myStack.top();
			myStack.pop();
			
			//	do the equation for the numbers
			if (operands.get(0) == '+') {
				result = number1 + number2;
			}
			else if (operands.get(0) == '-') {
				result = number1 - number2;
			}
			else if (operands.get(0) == '*') {
				result = number1 * number2;
			}
			else if (operands.get(0) == '/') {
				result = number1 / number2;
			}
			
			myStack.push(result);
	
			System.out.println(operands.get(0) + " pop " + number2 + " pop " + number1 + " push " + result);
			
			// remove last operand in operands ArrayList
			operands.remove(0);
		}
		
		// pop the last item in the stack
		int finalResult = myStack.top();
		System.out.println("pop " + finalResult);
		myStack.pop();
		
		System.out.println("\n" + userInput + " computes to " + finalResult);
	}
}
