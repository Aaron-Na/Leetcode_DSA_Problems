package src;

public class three_odd {
    public boolean threeConsecutiveOdds(int[] arr){

        int count = 0; // intializes count

        for (int i = 0; i < arr.length; i++){ // Loops through array
            if(arr[i] % 2 != 0){ //  checks arrays index is NOT divisible by 2
                count++; // Increment count
                if (count == 3){
                    return true; // if count equals 3 return TRUE

                }

            } else {
                count = 0; // return count to - each time a number IS divisible by 3
            }


        }
return false; // return FALSE if count never reaches 3
    }

    public static void main(String[] args){
        three_odd obj = new three_odd(); // creates new object from the three odd class
        int [] arr = {1,2,3,4,5,5,6,7};  // creates new integer array
        int [] arr2 = {1,2,3,4,5,7,9};  // creates new integer array

        boolean result = obj.threeConsecutiveOdds(arr); // runs object through TCO function
        boolean result2 = obj.threeConsecutiveOdds(arr2); // runs object through TCO function

        System.out.println(result);
        System.out.println(result2);
    }

}
