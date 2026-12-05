import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        //testing parenthesis
        System.out.println(parenthesesCheck("()")); // Should print: true
        System.out.println(parenthesesCheck(")(()()))")); // Should print: false

        //testing reverse integer
        System.out.println(reverseInteger(1234)); // Should print: 4321

        //testing encryptThis
        System.out.println(encryptThis("Hello good day")); // Should print: 72olle 103doo 100ya

        //testing decipherThis
        System.out.println(decipherThis("72olle 103doo 100ya"));
    }
    // 1. parenthesesCheck
    public static boolean parenthesesCheck(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i);
            if (a == '(') count++;
            else if (a == ')') count--;

            if (count < 0) {
                return false;
            }
        }
        return count == 0;
    }

    // 2. reverseInteger
    public static String reverseInteger(int n) {
        String str = String.valueOf(n);
        String reversed = "";
        for (int i = str.length()-1; i>=0; i--) {
            reversed += str.charAt(i);
        }
        return reversed;
    }

    // 3. encryptThis
    public static String encryptThis(String input) {
        if (input.equals("")) {
            return "";
        }
        String[] words = input.split(" " );
        String result = "";

        for (int i = 0; i < words.length; i++) {
            result += encryptWord(words[i]);
            if (i < words.length - 1) {
                result += " ";
            }
        }
        return result;
    }

    public static String encryptWord(String word) {
        if (word.length() <= 1) {
            return word;
        }
        int firstCode = word.charAt(0);
        char second = word.charAt(1);
        char last = word.charAt(word.length()-1);

        String middle = "";
        for (int i = 2; i < word.length()-1; i++) {
            middle += word.charAt(i);
        }

        return firstCode + "" + last + middle + second;
    }


    // 4. decipherThis
    public static String decipherThis(String input) {
        if (input.equals("")) {
            return "";
        }
        String[] words = input.split(" ");
        String result = "";

        for (int i = 0; i < words.length; i++) {
            result += decipherWord(words[i]);
            if (i < words.length - 1) {
                result += " ";
            }
        }
        return result;
    }
    public static String decipherWord(String word) {
        String numStr = "";
        String rest = "";
        boolean isNum = true;

        for (int i = 0; i < word.length(); i++) {
            char b = word.charAt(i);
            if (isNum && b >= '0' && b <= '9') {
                numStr += b;
            }
            else {
                isNum = false;
                rest += b;
            }
        }
        int charCode = Integer.parseInt(numStr);
        char firstChar = (char) charCode;

        if(rest.length() <= 1) {
            return firstChar + rest;
        }
        char newSecond = rest.charAt(rest.length() - 1);
        char newLast = rest.charAt(0);

        String middle = "";
        for (int i = 1; i<rest.length() - 1; i++) {
            middle += rest.charAt(i);
        }
        return firstChar + "" + newSecond + middle + newLast;
    }

}
