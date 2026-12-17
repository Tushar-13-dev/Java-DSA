import java.util.ArrayList;

public class DiceArraylist {
    public static void main(String[] args) {


        String p = "";
        int target = 4;

        ArrayList<String> ans = diceRolls2(p,target);
        System.out.println(ans);
    }

    static ArrayList<String>diceRolls2(String p, int target){

        if (target == 0){

            ArrayList<String>list = new ArrayList<>();
            list.add(p);

            return list;
        }
        ArrayList<String> result = new ArrayList<>();

        for (int i = 1; i <=6 && i<=target ; i++) {

            result.addAll(diceRolls2(p+i, target-i));
        }

        return result;




    }
}
