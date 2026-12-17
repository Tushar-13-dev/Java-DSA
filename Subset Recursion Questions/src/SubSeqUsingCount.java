public class SubSeqUsingCount {

    public static void main(String[] args) {

        String up = "abc";
        String p = "";

        int ans = subSeqcout(up,p);
        System.out.println(ans);

    }

    static int subSeqcout(String up, String p  ){



        if (up.isEmpty()){


            return 1;
        }

        int count = 0;
        char ch = up.charAt(0);

           count = count+subSeqcout(up.substring(1),p+ch);
           count = count+subSeqcout(up.substring(1),p);

          return count;


    }
}
