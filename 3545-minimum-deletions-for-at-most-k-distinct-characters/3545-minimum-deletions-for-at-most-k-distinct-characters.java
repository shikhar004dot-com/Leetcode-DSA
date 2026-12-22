class Solution {
    public int minDeletion(String s, int k) {
        int freq[]= new int[26];
        for(char x:s.toCharArray()){
            freq[x-'a']++;
        }
        int count=0;
        for(int i=0;i<freq.length;i++){
            if(freq[i]>0){
                count++;
            }
        }
        Arrays.sort(freq);
        int del=0;
        for (int i=0;i<freq.length && count>k;i++) {
            if (freq[i]>0){
                del+=freq[i];
                count--;
            }
        }
        return del;
    }
}