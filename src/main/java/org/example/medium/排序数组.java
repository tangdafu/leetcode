package org.example.medium;

public class 排序数组 {
    public int[] sortArray(int[] nums) {
        quickSort(nums, 0, nums.length - 1);
        return nums;
    }

    public void quickSort(int[] nums, int left, int right) {
        if (left >= right) {
            return;
        }
        int pivot = partition(nums, left, right);
        quickSort(nums, left, pivot);
        quickSort(nums, pivot + 1, right);
    }

    public int partition(int[] nums, int left, int right) {
        int temp = nums[left];
        int i = left;
        int j = right;

        while(i < j) {
            while(i < j && nums[j] >= temp) j--;
            nums[i] = nums[j];
            while(i < j && nums[i] < temp) i++;
            nums[j] = nums[i];
        }
        nums[i] = temp;
        return i;
    }


}
