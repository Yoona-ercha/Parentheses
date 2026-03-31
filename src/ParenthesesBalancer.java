import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class ParenthesesBalancer {

    public void checkBalancer(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the parentheses: ");
        String str = sc.nextLine();
        sc.close();

        Deque<Character> stack = new ArrayDeque<>();

        for(char c : str.toCharArray()){
            if(c == '(' || c == '[' || c == '{'){
                stack.push(c);
            }else if(c == ')' || c == ']' || c == '}'){
                
                if(stack.isEmpty()){
                    System.out.println("Parentheses is not balanced or paired.");
                    return;
                }

                char top = stack.pop();
                
                if(!match(top, c)){
                    System.out.println("Parentheses is not balanced or paired.");
                    return;
                }

            }

        }

        if(stack.isEmpty()){
            System.out.println("Parentheses is balanced and paired.");
        }else{
            System.out.println("Parentheses is not balanced or paired.");
        }

    }

    private boolean match(char top, char c){
        if((top == '(' && c == ')') || (top == '[' && c == ']') || (top == '{' && c == '}')){
            return true;
        }else{
            return false;
        }
    }

}
