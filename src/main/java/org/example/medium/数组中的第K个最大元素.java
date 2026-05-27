package org.example.medium;

public class 数组中的第K个最大元素 {
    public int findKthLargest(int[] nums, int k) {
        return quickSelect(nums, 0, nums.length - 1, nums.length - k);
    }

    public int quickSelect(int[] nums, int left, int right, int index) {
        int pivot = partition(nums, left, right);
        if (pivot == index) {
            return nums[pivot];
        } else {
            return pivot < index ? quickSelect(nums, pivot + 1, right, index) : quickSelect(nums, left, pivot - 1, index);
        }
    }

    public int partition(int[] nums, int left, int right) {
        int i = left;
        int j = right;
        int tmp = nums[left];
        while (i < j) {
            while (i < j && nums[j] >=  tmp) j--;
            nums[i] = nums[j];
            while (i < j && nums[i] <= tmp) i++;
            nums[j] = nums[i];
        }
        nums[i] = tmp;
        return i;
    }

    public void swap(int[] nums, int left, int right) {
        int temp = nums[left];
        nums[left] = nums[right];
        nums[right] = temp;
    }

    public static void main(String[] args) {
        数组中的第K个最大元素 findKthLargest = new 数组中的第K个最大元素();
        int[] nums = {3,2,3,1,2,4,5,5,6,7,7,8,2,3,1,1,1,10,11,5,6,2,4,7,8,5,6};
        int x = findKthLargest.findKthLargest(nums,2);
        System.out.println(x);
    }
}

