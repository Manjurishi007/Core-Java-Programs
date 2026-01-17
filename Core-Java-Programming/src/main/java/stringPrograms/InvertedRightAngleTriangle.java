package stringPrograms;

public class InvertedRightAngleTriangle {

    public static void main(String[] args) {

        String str= "PROGRAM";
        for(int i=str.length()-1;i>=0;i--){
            System.out.println(str.substring(0,i));
        }
    }
}
