package stringPrograms;

public class NumberOfCharectersInString {
    public static void main(String[] args) {
    int num = charsInWord("Bangalore is capital city of Karnataka");
        System.out.println("the number of charecters in word are : "+num);
    }
    public static int charsInWord(String word){
            int count = 0;
        for(int i=0;i<word.length();i++){
            if(word.charAt(i)!=32){
                count++;
            }
        }
        return count;
    }
}
