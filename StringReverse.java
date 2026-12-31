public class StringReverse{
    public static void main(String[] args){

        String str = "Java is an easy and powerful programming language";
        
        System.out.print("Reversed String is as :");

        for(int i = str.length()-1; i >= 0; i--){
            System.out.print(str.charAt(i));
        }
    }
}