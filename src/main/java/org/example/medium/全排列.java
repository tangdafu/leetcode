package org.example.medium;

import java.util.ArrayList;
import java.util.List;

public class 全排列 {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        for (int i = 0; i < nums.length; i++) {
            List<Integer> path = new ArrayList<>();
            path.add(nums[i]);
            used[i] = true;
            backtrack(nums, path, res, used);
            used[i] = false;
            path.remove(path.size() - 1);
        }
        return res;
    }
    private void backtrack(int[] nums, List<Integer> path, List<List<Integer>> res, boolean[]  used) {
        if (path.size() == nums.length) {
            res.add(new ArrayList<>(path));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;
            path.add(nums[i]);
            used[i] = true;
            backtrack(nums, path, res, used);
            used[i] = false;
            path.remove(path.size() - 1);
        }
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3};
        System.out.println(new 全排列().permute(nums));
    }
}
