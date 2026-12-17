public class SubSequence {

    public static void main(String[] args) {

    String up  = "abc";

    String p = "";

    subSequence(up,p);

    }

    static void subSequence(String up, String p){

        if (up.isEmpty()){

            System.out.println(p);
            return;
        }

       char ch = up.charAt(0);

        subSequence(up.substring(1),ch+p);
        subSequence(up.substring(1),p);




    }
}
