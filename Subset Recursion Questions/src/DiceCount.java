public class DiceCount {

    public static void main(String[] args) {

        String p  = "";
        int target = 4;

        int ans = diceRolls(p,target);
        System.out.println(ans);
    }

    static int diceRolls(String p, int target){

        if (target == 0){


            return 1;
        }

        int count = 0;

        for (int i = 1; i <=6  && i<=target ; i++) {

            count = count+diceRolls(p+i,target-1) ;

        }

        return count;





    }
}
