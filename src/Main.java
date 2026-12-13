public class Main {
    public static void main (String[] args) { //print methods
        System.out.println(parenthesesCheck("()()()()()()()"));
        System.out.println (reverseInteger(1234));
        System.out.println(encryptThis("Hello good day"));
        System.out.println(decipherThis("72olle 103doo 100ya"));

    }

    // 1. parenthesesCheck
    public static boolean parenthesesCheck(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++){ //check if parenthesis are balanced.
            if(s.charAt(i) == '('){
                count++; // increase count for (
            }
            else { //decrease count for )
                count--;
            }
            if (count < 0){  // if count is negative, parentheses are unbalanced thus output is false.
                return false;
            }
        }
        return count == 0; //balanced if count is 0
    }

    // 2. reverseInteger
    public static String reverseInteger(int n) {
        String s = "" + n; //convert number into string
        String result = ""; //store reversed number
        for (int i = s.length()-1; i>=0; i--){
            result += s.charAt(i); //add each character
        }
        return result;
    }


    // 3. encryptThis
    public static String encryptThis(String input) {
        String[] words = input.split(" "); // split sentence into words
        String result = ""; // store encrypted sentence
        for (int i = 0; i < words.length; i++){
            if (i>0) {
                result += " "; //add space between words
            }
            result += encryptWord(words[i]);
        }
        return result;
    }

    public static String encryptWord (String word){
        String code = "" + (int) word.charAt(0); //ascii code of the first letter
        if (word.length() <= 2){ // if word is short
            return code + word.substring(1);
        } //else the word is long
        return code + word.charAt(word.length()-1) + word.substring(2, word.length()-1) + word.charAt(1);
    }


    // 4. decipherThis
    public static String decipherThis(String input) {
        String[] words = input.split(" "); //split into words
        String result = ""; // store decrypted sentence
        for (int i = 0; i < words.length; i++){
            if (i > 0){
                result += " ";// add space between words
            }
            result += decipherWord(words[i]);
        }
        return result;
    }
//decrypt one word
    public static String decipherWord (String word){
        int digits = 2; // find how many digits represent the ACII code
        if (word.charAt(0) == '1'){
            digits = 3;
        }
        int code = 0;
        for (int i = 0; i < digits; i++){
            code = code * 10 + (word.charAt(i) - '0'); // convert digits back to ascii code
        }
        //build ascii number
        String first = "" + (char) code; //convert ascii to character
        String rest = word.substring (digits); //remaining letters
        //if only one letter left
        if (rest.length() <= 1){ //convert digits back to ascii
            return first + rest;
        }
        //swap letters back to original order
        return first + rest.charAt(rest.length() - 1) + rest.substring(1, rest.length() -1) + rest.charAt(0);
    }

}