public class PermutationCount {

    public static void main(String[] args) {

        String up = "abcdcd";
        String p = "";

        int ans = permutationCount(up,p);
        System.out.println(ans);
    }

    static int permutationCount(String up, String p){

        if (up.isEmpty()){

           return 1;
        }

        char ch = up.charAt(0);

        int count = 0;
        for (int i = 0; i <=p.length() ; i++) {
            String start = p.substring(0,i);
            String end = p.substring(i,p.length());

            count = count+permutationCount(up.substring(1),start+ch+end);

        }

        return count;






    }
}
