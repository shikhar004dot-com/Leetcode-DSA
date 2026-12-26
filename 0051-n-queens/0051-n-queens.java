class Solution {
    public List<List<String>> solveNQueens(int n) {
        char mat[][] = new char[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(mat[i],'.');
        }
        List<List<String>> ans = new ArrayList<>();
        solve(mat,0,n,ans);
        return ans; 
    }
    public static boolean allRight(char[][] mat,int x,int y,int n){
        for(int i=x-1;i>=0;i--){  
            if(mat[i][y]=='Q'){
                return false;
            }
        }
        int k=x-1;
        int l=y-1;
        while(k>=0 && l>=0){
            if(mat[k][l]=='Q'){
                return false;
            }
            k--;
            l--;
        }
        int m=x-1;
        int n1=y+1;
        while(m>=0 && n1<n){
            if(mat[m][n1]=='Q'){
                return false;
            }
            m--;
            n1++;
        }
        return true;
       
    }
    public static void solve(char[][] mat,int x,int n,List<List<String>> ans){
        if(x==n){
            List<String> al = new ArrayList<>();
            for(int i=0;i<n;i++){
                al.add(new String(mat[i]));
            }
            ans.add(al);
            return;
        }

        for(int y=0;y<n;y++){
            if(allRight(mat,x,y,n)){
                mat[x][y]='Q';
                solve(mat,x+1,n,ans);
                mat[x][y]='.';
            }
        }
    }
}