class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i=0,j=0;
        int[] ans=new int[m];
        for(int z=0;z<m;z++){
            ans[z]=nums1[z];
        }
        while(i<m && j<n){
            if(ans[i]<nums2[j]){
                nums1[i+j]=ans[i];
                i++;
            }
            else{
                nums1[i+j]=nums2[j];
                j++;
            }
        }
        while(i<m){
            nums1[i+j]=ans[i];
            i++;

        }
        while(j<n){
            nums1[i+j]=nums2[j];
            j++;
        }
    }
}