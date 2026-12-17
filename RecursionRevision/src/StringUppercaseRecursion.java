public class StringUppercaseRecursion {

    public static void main(String[] args) {

       String str = "geekForGeeks";

        String ans = upper(str, 0);
        System.out.println(ans);
     }

     static String upper(String str, int start){

        if (start==str.length()){

            return "";
        }

        char ch = str.charAt(start);

        if (ch>= 'A' && ch<='Z'){

            return " " +ch+upper(str, start+1);
        }
        return upper(str,start+1);



     }
}
