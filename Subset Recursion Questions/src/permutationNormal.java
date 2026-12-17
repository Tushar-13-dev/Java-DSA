public class permutationNormal {

    public static void main(String[] args) {

      String up = "abc";
      String p = "";

      permutationOfString(up,p);





    }

    static void permutationOfString(String up, String p){

        if (up.isEmpty()){

            System.out.println(p);
            return ;
        }



        char ch = up.charAt(0);

        for (int i = 0; i <=p.length() ; i++) {

            String start = p.substring(0,i);
            String end  =  p.substring(i,p.length());

             permutationOfString(up.substring(1),start+ch+end);


        }







    }
}
