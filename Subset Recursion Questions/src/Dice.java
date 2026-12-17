public class Dice {

    public static void main(String[] args) {

      String p ="";
      int target =4;

      diceRoll(p,target);





    }

    static void diceRoll(String p, int target){

        if (target == 0){


            System.out.println(p);
            return;
        }

        for (int i = 1; i <=6 && i<=target ; i++) {

            diceRoll(p+i, target-i);

        }



    }
}
