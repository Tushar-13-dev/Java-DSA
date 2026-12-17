import java.util.ArrayList;

public class PermutationArrayList {

    public static void main(String[] args) {

   String up = "abcdcd";
   String p = "";

   ArrayList<String> ans = permutationArray(up,p);
        System.out.println(ans);






    }

    static ArrayList<String>permutationArray(String up, String p){

        if (up.isEmpty()){

            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        char ch = up.charAt(0);

        ArrayList<String> result = new ArrayList<>();

        for (int i = 0; i <=p.length() ; i++) {

            String first = p.substring(0,i);
            String end = p.substring(i,p.length());

            result.addAll(permutationArray(up.substring(1),first+ch+end));



        }

        return result;




    }
}
