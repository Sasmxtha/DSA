
class Solution {

    int[] nums;

    void sort(int left, int right) {

        if (left >= right) return;

        int mid = (left + right) / 2;

        sort(left, mid);
        sort(mid + 1, right);

        merge(left, mid, right);
    }

    void merge(int left, int mid, int right) {

        int[] l = new int[mid - left + 1];
        int[] r = new int[right - mid];

        // Copy left half
        for (int i = 0; i < l.length; i++) {
            l[i] = nums[left + i];
        }

        // Copy right half
        for (int i = 0; i < r.length; i++) {
            r[i] = nums[mid + 1 + i];
        }

        int i = 0, j = 0;
        int k = left;

        // Merge both halves
        while (i < l.length && j < r.length) {

            if (l[i] <= r[j]) {
                nums[k] = l[i];
                i++;
            }
            else {
                nums[k] = r[j];
                j++;
            }

            k++;
        }

        // Remaining elements of left array
        while (i < l.length) {
            nums[k] = l[i];
            i++;
            k++;
        }

        // Remaining elements of right array
        while (j < r.length) {
            nums[k] = r[j];
            j++;
            k++;
        }
    }

    public int[] sortArray(int[] nums) {

        this.nums = nums;

        sort(0, nums.length - 1);

        return nums;
    }
}
