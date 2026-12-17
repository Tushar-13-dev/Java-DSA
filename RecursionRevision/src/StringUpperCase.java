public class StringUpperCase {
    public static void main(String[] args) {

       String str = "geekForGeeks";

       String ans = uppercase(str);
        System.out.println(ans);

    }

    static String uppercase(String str){

        StringBuilder builder = new StringBuilder();

        for (int i = 0; i <str.length() ; i++) {

            char ch = str.charAt(i);

            if (ch>='A' && ch<= 'Z'){

                builder.append("  " + ch);
            }

        }

        return builder.toString();

    }

}
