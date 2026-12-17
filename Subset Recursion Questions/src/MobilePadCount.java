public class MobilePadCount {

    public static void main(String[] args) {


        String up = "12";
        String p = "";

        int ans = padCount(up,p);
        System.out.println(ans);

    }

    static int padCount(String up, String p){

        if (up.isEmpty()){

            return 1;
        }

        int count =0;

        int digit = up.charAt(0)-'0';


        for (int i = (digit-1)*3; i <digit*3 ; i++) {

            char ch = (char) ('a'+i);

            count = count+padCount(up.substring(1),ch+p);

        }

        return count;





    }
}
