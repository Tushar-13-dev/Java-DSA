public class greatestletter {

    public static void main(String[] args) {

        char[] letters ={'a','b', 'c', 'e','g','i'};

       char ans= search(letters,'d');
        System.out.println(ans);


    }

    static char search(char[] letters, char target){

       int start = 0;
        int end = letters.length-1;

        while (start<end){

            int mid = start+(end - start)/2;

            if (target<letters[mid]){

                end = mid-1;


            }
            else if (target>letters[mid]){

                start = mid+1;
            }
            else {

                return letters [mid];
            }


        }

        return letters [start% letters.length];


    }
}
