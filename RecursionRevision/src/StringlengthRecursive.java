public class StringlengthRecursive {

    public static void main(String[] args) {

        String str = "gjh";

        int ans = coutletters(str, 0);
        System.out.println(ans);







    }

    static int coutletters(String str, int count){

        if (str.isEmpty()){

            return count ;
        }

        return coutletters(str.substring(1),count+1);




    }
}
