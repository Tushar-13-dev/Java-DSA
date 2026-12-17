public class Palindrome {

    public static void main(String[] args) {


     String str = "12131";
     int start = 0;
     int end = str.length()-1;

     boolean ans = ispalindrome(str, start,end);
        System.out.println(ans);




     }

     static boolean ispalindrome(String str , int start , int end){

        if (start>= end ){
            return true;
        }

        if (str.charAt(start)!= str.charAt(end)){

            return false;
        }

        return ispalindrome(str,start+1, end-1);
     }
}
