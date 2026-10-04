class Solution {
    public int[] countBits(int n) {
        int[] a=new int[n+1];
        for(int i=0;i<n+1;i++){
            int count=0;
            int nt=i;
            while(nt>0){
                count+=nt%2;
                nt/=2;
            }
            a[i]=count;
        }
        return a;
    }
}