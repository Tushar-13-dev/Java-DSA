public class PalindromRecursion {

    public static void main(String[] args) {

        String str = "madam";

         boolean ans =ispalindrom(str,0,str.length()-1);
        System.out.println(ans);

    }

   static boolean ispalindrom(String str, int start, int end){

        if(start>=end){

            return true;
        }



            if (str.charAt(start)!= str.charAt(end)){

                return false;
            }




       return   ispalindrom(str, start+1, end-1);








    }
}
