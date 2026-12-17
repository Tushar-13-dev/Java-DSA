public class CoutBits {

    public static void main(String[] args) {




        int n =15;
        int[] ans = countingBits(n);


        for (int i = 0; i <ans.length ; i++) {

            System.out.println(ans[i]+ " ");

        }

    }

    static int[] countingBits(int n){
        int[] ans = new int[n+1];

        for (int i = 0; i <=n; i++) {


            int num =i;
            int count =0;


            while(num>0){

                if ((n&1)==1);{


                    count++;
                }

                num = num>>1;


            }

            ans[i]= count;

        }
        return ans;




    }
}
