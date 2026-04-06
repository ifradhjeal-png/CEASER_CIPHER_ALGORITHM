import java.sql.SQLOutput;
import java.util.Dictionary;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Stack;


class ExpressionParser{

    private final Dictionary<Character, Integer> operators;
    private final String expression;

    private String postFixExpression;

    ExpressionParser(String value){

        this.expression = value;
        this.postFixExpression = "";

        operators = new Hashtable<>();

        operators.put('/', 2);
        operators.put('*', 2);

        operators.put('+', 1);
        operators.put('-', 1);

        operators.put('(', -1);
        operators.put(')', -1);
    }

    private boolean operatorPrecedence(char op1, char op2){

        return operators.get(op1) >= operators.get(op2);
    }

    private void shuntingYardInfixToPostFix(){
        Stack<Character> stackLine = new Stack<>();

        for(int i = 0; i<this.expression.length(); i++){
            char chr = this.expression.charAt(i);

            if(Character.isDigit(chr)){
                postFixExpression += chr;
            }

            else{

                if(stackLine.isEmpty()){
                    stackLine.push(chr);
                }

                else if( chr == '('){
                    stackLine.push(chr);
                }

                else if ( chr == ')'){

                    do {

                        postFixExpression += stackLine.pop();

                    }while (stackLine.peek() != '(');

                    stackLine.pop();
                }

                else if (operatorPrecedence(chr,stackLine.peek())){
                    stackLine.push(chr);

                }
                else{
                    while(!stackLine.isEmpty()){
                        postFixExpression += stackLine.pop();
                    }
                    stackLine.push(chr);
                }
            }
        }

        while(!stackLine.isEmpty()){
            postFixExpression += stackLine.pop();
        }

    }

    public int evaluate(){

        Stack<Integer> s = new Stack<>();

        this.shuntingYardInfixToPostFix();

        for(int i=0; i<this.postFixExpression.length(); i++){
            char chr = this.postFixExpression.charAt(i);
            if(Character.isDigit(chr)){
                s.push(Integer.parseInt(String.valueOf(chr)));
            }
            else {
                int rhs = s.pop();
                int lhs = s.pop();

                switch (chr){
                    case '+':
                        s.push(lhs+rhs);
                        break;
                    case '-':
                        s.push(lhs-rhs);
                        break;
                    case '*':
                        s.push(lhs*rhs);
                        break;
                    case '/':
                        s.push(lhs / rhs);
                        break;
                }
            }
        }

        return s.pop();
    }

}




public class SCRATCH_CODE {

    public static void main(String[] args) {

        String[] expressions = {
                "(3 + 4) * 2", //0
                "((3 + 5) - (2 * 4)) + 7", //1
                "3 * (4 + (2 - (1 + 1)))", //2
                "(((1 + 2) * 3) - 4) + (5 * 2)", //3
                "((3 + (4 * 2)) - (1 + (2 * 3))) * 2", //4
                "(((3 + 2) * (4 - 1)) + 5) - 6", //5
                "(9 - (2 + (3 * (4 - (1 + 1)))))", //6
                "((((1 + 2) * 2) + (3 * 4)) - (6 + 5))", //7
                "(3 * ((2 + 4) - (1 * (3 + 2))))", //8
                "((((3 + 4) - 2) * 3) + (4 * (2 + 1)))" //9
        };

        int[] expectedResults = {14, 7, 12, 15, 8, 14, 1, 7, 3, 27};

        ExpressionParser p;

        for(int i=0; i<expressions.length; i++){
            p = new ExpressionParser(expressions[i].replaceAll("\\s+",""));
            System.out.println(expressions[i]+ " | "+ expectedResults[i] + " | " + p.evaluate());
        }





    }
}