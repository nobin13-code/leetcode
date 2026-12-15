class Solution {
    public int mostWordsFound(String[] sentences) {
        int max=0;
        for(String sentence:sentences){
            int c=0;
            String[] word=sentence.split(" ");
            c=word.length;
            max=Math.max(c,max);
        }
        return max;
    }
}