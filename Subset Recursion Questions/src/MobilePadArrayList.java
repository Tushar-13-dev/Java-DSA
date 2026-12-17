import java.util.ArrayList;

public class MobilePadArrayList {

    public static void main(String[] args) {


        String up = "12";
        String p = "";

         ArrayList<String> ans = padArraylist(up,p);
        System.out.println(ans);
    }

    static ArrayList<String>padArraylist(String up, String p){

        if (up.isEmpty()){

            ArrayList<String>list = new ArrayList<>();
            list.add(p);
            return list;
        }

        int digit = up.charAt(0)-'0';
        ArrayList<String> result = new ArrayList<>();

        for (int i = (digit-1)*3; i <digit*3 ; i++) {

            char ch = (char) ('a'+i);



            result.addAll(padArraylist(up.substring(1),p+ch));

        }

        return result;




    }
}
