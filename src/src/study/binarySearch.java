package study;

/**
 * 二分查找
 */
public class binarySearch {
    /**
     * 主函数
     *
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        int[] nums = {75, 53, 32, 12, 46, 199, 17, 54};
        // 原始数组
        System.out.print("原始数组: ");
        for (var n : nums) {
            System.out.print(" " + n);
        }
        System.out.println();
        // 排序数组
        bubbleSort(nums);
        System.out.print("排序数组的数组: ");
        for (var n : nums) {
            System.out.print(" " + n);
        }
        System.out.println();
        System.out.println("查找元素 54 下标: " + (binarySearch(nums, 54) == -1 ? "未找到" : binarySearch(nums, 54)));
    }

    /**
     * 冒泡排序
     *
     * @param nums 数组
     */
    public static void bubbleSort(int[] nums) {
        if (nums == null || nums.length == 0) {
            return;
        }
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = 0; j < nums.length - i - 1; j++) {
                if (nums[j] > nums[j + 1]) {
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                }
            }
        }
    }

    /**
     * 二分查找
     *
     * @param nums   数组
     * @param target 目标值
     * @return 目标值下标
     */
    public static int binarySearch(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            return -1;
        }
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

}
