package dippy.com.dp.corejava.java8.practice;

import java.util.Stack;

public class Evaluate_Reverse_Polish_Notation {
    public static void main(String[] args) {
        //Input: tokens = ["2","1","+","3","*"]
        //Output: 9
        //Explanation: ((2 + 1) * 3) = 9
        Evaluate_Reverse_Polish_Notation evaluate_reverse_polish_notation =
                new Evaluate_Reverse_Polish_Notation();
        String[] tokens = {"2","1","+","3","*"};
        evaluate_reverse_polish_notation.evalRPN(tokens);
    }
    public int evalRPN(String[] tokens) {

        Stack<String> stack = new Stack<>();

        for(int i =0; i< tokens.length; i++){
            String c = null;
            if(tokens[i].equals("+") || tokens[i].equals("-")
                    || tokens[i].equals("/") || tokens[i].equals("*")){
                String b = stack.pop();
                String a = stack.pop();
                c= switchFunction(a, b, tokens[i]);
                stack.push(c);
                continue;
            }
            stack.push(tokens[i]);
        }
        return Integer.valueOf(stack.pop());
    }

    private String switchFunction(String a, String b, String token) {
        int c = 0;
        switch (token){
            case "+":
                c =  Integer.valueOf(a) + Integer.valueOf(b);
                break;
            case "-":
                c =  Integer.valueOf(a) - Integer.valueOf(b);
                break;
            case "*":
                c =  Integer.valueOf(a) * Integer.valueOf(b);
                break;
            case "/":
                c =  Integer.valueOf(a) / Integer.valueOf(b);
                break;
            default:
                System.out.println("no matched operand");
        }
        return String.valueOf(c);
    }
}
