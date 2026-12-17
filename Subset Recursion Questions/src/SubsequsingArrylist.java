import java.util.ArrayList;

public class SubsequsingArrylist {

    public static void main(String[] args) {

        String up = "abc";
        String p = "";

         ArrayList <String> ans  = subSeq(up,p);
        System.out.println(ans);
    }

    static ArrayList<String>subSeq(String up, String p){

        if (up.isEmpty()){

            ArrayList<String> list = new ArrayList<>();

            list.add(p);
            return list;
        }

        char ch = up.charAt(0);

         ArrayList<String> left = subSeq(up.substring(1),ch+p);
         ArrayList <String> right = subSeq(up.substring(1),p);

         left.addAll(right);

         return left;










    }
}
