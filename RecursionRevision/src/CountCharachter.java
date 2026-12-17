public class CountCharachter {

    public static void main(String[] args) {
        String str = "tushar";

       int ans = countLetters(str);
        System.out.println(ans);




    }

    static int countLetters(String str){

        int count =0;
        char[] ch = str.toCharArray();

        for (int i = 0; i < ch.length ; i++) {

            count++;

        }

        return count;


    }
}
