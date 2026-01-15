package src;

public class Pangram {
    public static void main(String [] args){
        Pangram pangram = new Pangram();
        String string1 = "leetcode";
        String string2 = "thequickbrownfoxjumpsoverthelazydog";

        boolean result1 = pangram.checkIfPangram(string1);
        System.out.println(result1);
        boolean result2 = pangram.checkIfPangram(string2);
        System.out.println(result2);
    }

    public boolean checkIfPangram(String sentence){
        boolean checkIfPangram = true;
    for (char c = 'a'; c<='z';c++){
        if (!sentence.contains(String.valueOf(c))){
            checkIfPangram = false;
            break;
        }
    }
    return checkIfPangram;
    }
}




