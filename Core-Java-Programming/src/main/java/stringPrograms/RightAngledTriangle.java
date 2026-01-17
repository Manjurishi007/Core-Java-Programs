package stringPrograms;

public class RightAngledTriangle {
    public static void main(String[] args) {
        triangle("program");
    }
    public static void triangle(String str){
        for(int i = 0;i<str.length();i++){
            for(int j = 0;j<=i;j++){
                System.out.print(str.charAt(j)+" ");
            }
            System.out.println();
        }
    }
}
