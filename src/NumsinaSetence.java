package src;

public class NumsinaSetence {
    public int mostWordsFound(String[] sentences) {
        int maxCount = 0;
        for(int i = 0;i<sentences.length;i++){
            int wordCount = sentences[i].split(" ").length;
            if (wordCount>maxCount){
                maxCount = wordCount;
            }
        }
        return maxCount;
    }
public static void main (String[] args){
        NumsinaSetence test = new NumsinaSetence();
        String [] arr = {"I hate mustard", "I do not really like Jew", " Where the hoes at"};

        int result = test.mostWordsFound(arr);

        System.out.println(result);




}

}
