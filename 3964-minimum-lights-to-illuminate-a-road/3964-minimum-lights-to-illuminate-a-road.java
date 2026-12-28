class Solution {
    public int minLights(int[] lights) {
        int arr[]= new int[lights.length];
        for(int i=0;i<arr.length;i++){
            arr[i]=-1;
            
        }
        for(int i=0;i<arr.length;i++){
            if(lights[i]>0){
                int l=Math.max(0,i-lights[i]);
                int h=Math.min(lights.length-1,i+lights[i]);
                arr[l]=Math.max(arr[l],h);
            }
        }
        int ans=0;
        int cur=0;
        int far=-1;
        int j=0;
        while(j<lights.length){
            while(cur<=j){
                far=Math.max(far,arr[cur]);
                cur++;
                
            }
            if(far<j){
                ans++;
                far=Math.min(j+2,lights.length-1);
            }
            else{
               j=far+1;
            }
        }
        return ans;
        
        
    }
}