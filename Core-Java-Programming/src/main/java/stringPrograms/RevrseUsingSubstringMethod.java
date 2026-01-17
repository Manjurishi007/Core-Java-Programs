package stringPrograms;

public class RevrseUsingSubstringMethod {
    public static void main(String[] args) {
        RevrseUsingSubstringMethod rs = new RevrseUsingSubstringMethod();
    rs.reverse("elephant");
    }

    public void reverse(String word){
        String reverse = "";
        for(int i =word.length()-1;i>=0;i--){
            reverse+=word.substring(i,i+1);
        }
        System.out.println(reverse);
    }

}
