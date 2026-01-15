package src;

public class UC {
    public int firstUniqChar(String s) {

        for (int i = 0; i < s.length();i++){ // first loop
            boolean Duplicate = false; // creates boolean

            for (int j = 0; j<s.length(); j++){ // creates second loop

                if (j != i &&  s.charAt(i) == s.charAt(j)){
                    //checks to make sure i & j ARE NOT the same value
                    // and makes sure the character of I and J are equal to each other

                    Duplicate = true; // So if I and J are not the same value and share the same character
                    break; // break out the loop and move to the next letter
                }

            }
            if (!Duplicate){ //
                return i;
            }

        }

        return -1;
    }

public static void main(String [] args){
  UC obj  = new UC();

  String check = "LootboxL";

  System.out.println(obj.firstUniqChar(check));


}


}


