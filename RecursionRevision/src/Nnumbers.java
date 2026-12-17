
public class Nnumbers {
    public static void main(String[] args) {


        int n =1;

        int ans = print(n);
        System.out.println(ans);

        }

        static int print(int n){

        if (n==10){
            return 10;
        }

            System.out.println(n);

         return print(n+1);




        }
    }
