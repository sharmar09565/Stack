import java.util.*;
public class ReverseStr {

    public static void reverseStr(String str){
        Stack<Character> s = new Stack<>();
        for(int i=0;i<str.length();i++){
            s.push(str.charAt(i));
        }
        StringBuilder newStr = new StringBuilder("");
        while (!s.isEmpty()) {
            newStr.append(s.pop());
        }
        System.out.println(newStr);
    }
    public static void main(String[] args) {
        String str = "abcd";

        reverseStr(str);
        
    }
}
