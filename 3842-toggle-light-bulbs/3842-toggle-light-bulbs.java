class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int freq[]= new int[101];
        for(int x:bulbs){
            freq[x]++;
        }
        ArrayList<Integer> al= new ArrayList<>();
        for(int i=0;i<freq.length;i++){
            if(freq[i]%2!=0){
                al.add(i);
            }
        }
        Collections.sort(al);
        return al;
        
    }
}