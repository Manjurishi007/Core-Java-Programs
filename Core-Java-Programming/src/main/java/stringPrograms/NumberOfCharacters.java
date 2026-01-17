package stringPrograms;

public class NumberOfCharacters {
    public static void main(String[] args) {
        String str = "bangalore";
        char[] ch = str.toCharArray();
        int count = 0;
        for (char x : ch) {
            count++;
        }
        System.out.println("the number of charecters in string is  : " + count);
    }

}
