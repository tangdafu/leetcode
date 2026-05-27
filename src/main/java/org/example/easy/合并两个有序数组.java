package org.example.easy;

import java.util.Arrays;

public class 合并两个有序数组 {
    public void merge(int[] nums1, int m, int[] nums2, int n) {

        int[] res = new int[m + n];
        int k = 0;
        int i = 0, j = 0;
        for (; i < m && j < n; ) {
            if (nums1[i] < nums2[j]) {
                res[k++] = nums1[i++];
            } else {
                res[k++] = nums2[j++];
            }
        }

        while (i < m) {
            res[k++] = nums1[i++];
        }

        while (j < n) {
            res[k++] = nums2[j++];
        }
        for (int x = 0; x<m+n; x++){
            nums1[x] = res[x];
        }

    }
}
