class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int[] A = nums1;
        int[] B = nums2;
        int total = nums1.length + nums2.length;
        int half = total / 2;
        if(B.length < A.length) {
            int temp[] = A;
            A = B;
            B = temp;
        }
        int l = -1, r = A.length - 1;
        while(l <= r) {
            int m1 = l + (r - l)/2;
            int m2 = half - m1 - 2;
            int aleft = m1 >= 0 ? A[m1] : Integer.MIN_VALUE;
            int aright = (m1 + 1) < A.length ? A[m1 + 1] : Integer.MAX_VALUE;
            int bleft = m2 >= 0 ? B[m2] : Integer.MIN_VALUE;
            int bright = (m2 + 1) < B.length ? B[m2 + 1] : Integer.MAX_VALUE;

            if(aleft <= bright && bleft <= aright) {
                if(total % 2 != 0) return Math.min(aright, bright);
                else return (Math.max(aleft, bleft) + Math.min(aright, bright))/2.0;
            }
            else if(aleft > bright) r = m1 - 1;
            else l = m1 + 1;
        }
        return -1;
    }
}
