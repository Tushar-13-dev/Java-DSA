public class Palindrom {

    public static void main(String[] args) {

     String str = "MADAM";

     boolean ans = ispalindrom(str);
        System.out.println(ans);





    }

    static boolean ispalindrom(String str){

        int start =0;
        int end = str.length()-1;

        while (start<=end){

            if (str.charAt(start) != str.charAt(end)){


                return false;
            }

            start++;
            end--;
        }



        return true;



    }
}
