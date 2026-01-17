package stringPrograms;

public class ReverseStringUsingToCharArray {
    public static void main(String[] args) {
        reverse("vijay");
    }

    public static void reverse(String name){
        char[] ch = name.toCharArray();
        String reverse = "";
        for(int i = ch.length-1;i>=0;i--){
            reverse += ch[i];
        }
        System.out.println(reverse);
    }

}
