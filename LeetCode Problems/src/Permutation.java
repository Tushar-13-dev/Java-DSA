public class Permutation {

    public static void main(String[] args) {

        String up = "abs";
        String p = "";

        permutation(up,p);
    }

    static void permutation(String up, String p){

        if(up.isEmpty()){

            System.out.println(p);
            return;
        }

        char ch = up.charAt(0);

        for (int i = 0; i <=p.length() ; i++) {

           String start = p.substring(0,i);
           String end = p.substring(i);

           permutation(up.substring(1),start+ch+end);


        }
    }
}
