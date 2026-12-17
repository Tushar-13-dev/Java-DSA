public class SquareRootOfNumber {
    public static void main(String[] args) {


        int n = 12;
        int precision = 3;

        System.out.println(sqrtOfNumber(n,precision));



    }

    static double sqrtOfNumber(int n, int precision){
        double root = 0.0;

        int start =0;
        int end =n;

        while(start<end){

            int mid = start+(end - start);


            if (mid*mid==root){

                return root;
            }

            if (mid*mid>n){

                end = mid-1;
            }

            else {

                start= mid+1;
            }




        }

        //        Now This the part for precesion we will run for loop
        double increment = 0.1;

        for (int i = 0; i <precision ; i++) {

            while (root*root<=n){

                root= root +increment;
            }

            root = root-increment;
            increment= increment/10;



        }





        return root;
    }

}
