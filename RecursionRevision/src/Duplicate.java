public class Duplicate {

    public static void main(String[] args) {


          String str = "";
           String ans = removeDupli(str);
        System.out.println(ans);


    }

     static  String removeDupli(String str){
        if (str.isEmpty()){
            return " String is empty fuh!!!!!!!";
        }
        StringBuilder builder = new StringBuilder();

        char[] ch = str.toCharArray();

         for (int i = 0; i < ch.length-1 ; i++) {
             if (ch[i] != ch[i+1]){
                 builder.append(ch[i]);
             }

         }





         builder.append(ch[ch.length-1]);
         return builder.toString();

}



}
