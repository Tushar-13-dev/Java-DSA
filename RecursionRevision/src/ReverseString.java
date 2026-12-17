public class ReverseString {
    public static void main(String[] args) {

        String str = "Hello ";
        String ans = reverse(str, 0, str.length()-1);
        System.out.println(" "+ans);
    }
    static String reverse(String str, int start,int end){

       char[] character = str.toCharArray();

        while (start<end) {

            char temp = character[start];
            character [start] = character[end];
            character [end] = temp;

            start++;
            end--;
        }

        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < character.length  ; i++) {


        builder.append(character[start]);

        if (start< character.length-1) {
            builder.append(" ");
        }

        }
      return new String(character);






    }

}
