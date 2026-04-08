import java.util.Stack;

public class DuplicateParentheses {
    public static boolean checkDuplicate(String str){
        Stack<Character> s = new Stack<>();

        for(int i=0;i<str.length();i++){
            char c = str.charAt(i);
        
            if(c!=')' ){
                System.out.println(c);
                s.push(c);
            }
            else{
                
                if(c==')'){
                    if(s.peek()=='('){
                        return true;
                    }
                    while (s.peek()!='(') {
                        s.pop();
                    }
                    s.pop();
                }
            }
            
        }
        return false;
    }
    public static void main(String[] args) {
        String str = "((a+b))-(c)d";

        System.out.println(checkDuplicate(str));
    }
}
