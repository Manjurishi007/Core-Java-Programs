package stringPrograms;

public class ReverseTheWords {
    public static void main(String[] args) {
        reverseWords("bangalore and mysore");
    }

    public static void reverseWords(String statement) {
        String[] arr = statement.split(" ");
        String res = "";
        for(int i =arr.length-1;i>=0;i--){
            res+=arr[i]+" ";
        }
        System.out.println(res);
    }

}
