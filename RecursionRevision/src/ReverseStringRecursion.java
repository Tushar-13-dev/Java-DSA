import java.util.Arrays;

public class ReverseStringRecursion {
    public static void main(String[] args) {

        char[] str = {'h','e', 'l','l','o'};
        reverse(str,0, str.length-1);

        System.out.println(Arrays.toString(str));
    }

    static void reverse(char[] str, int start, int end){

        if(start>=end){
            return ;
        }

       char temp = str[start];
        str[start]= str[end];
        str[end] = temp;

        reverse(str,start+1,end-1);
    }
}
