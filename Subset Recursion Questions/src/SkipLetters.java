//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class SkipLetters {
    public static void main(String[] args) {

    String up = "aabbccddabcacdaca";
    String p = "";
    skip(up, p);

    }

    static void skip(String up, String p){

        if (up.isEmpty()){

            System.out.println(p);
            return;
        }

        char ch = up.charAt(0);

        if (ch =='a'){

            skip(up.substring(1), p);
        }
        else {

            skip(up.substring(1),ch+p);
        }


    }
}