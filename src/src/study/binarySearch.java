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
        int[] nums1 = {75, 53, 32, 12, 46, 199, 17, 54};
        // 测试用例1：正常情况
        testBinarySearch(nums1, 54, "测试用例1：查找存在的元素");
        // 测试用例2：查找不存在的元素
        testBinarySearch(nums1, 100, "测试用例2：查找不存在的元素");
        // 测试用例3：边界值测试 - 查找第一个元素
        testBinarySearch(nums1, 12, "测试用例3：查找第一个元素");
        // 测试用例4：边界值测试 - 查找最后一个元素
        testBinarySearch(nums1, 199, "测试用例4：查找最后一个元素");
        // 测试用例5：空数组测试
        int[] nums2 = {};
        testBinarySearch(nums2, 5, "测试用例5：空数组测试");
        // 测试用例6：null数组测试
        testBinarySearch(null, 5, "测试用例6：null数组测试");
        // 测试用例7：大数组测试
        int[] nums3 = new int[1000];
        for (int i = 0; i < 1000; i++) {
            nums3[i] = i * 2;
        }
        testBinarySearch(nums3, 1998, "测试用例7：大数组测试");
    }

    /**
     * 测试二分查找
     *
     * @param nums     待查找数组
     * @param target   目标值
     * @param testName 测试用例名称
     */
    public static void testBinarySearch(int[] nums, int target, String testName) {
        System.out.println("\n" + testName);
        if (nums == null) {
            System.out.println("数组为null");
            return;
        }
        // 打印原始数组(仅前10个元素)
        System.out.print("原始数组：");
        printArray(nums, 0, Math.min(10, nums.length));
        if (nums.length > 10) {
            System.out.print("...");
        }
        System.out.println();

        // 排序数组
        quickSort(nums, 0, nums.length - 1);
        // 打印排序后的数组(仅前10个元素)
        System.out.print("排序后的数组：");
        printArray(nums, 0, Math.min(10, nums.length));
        if (nums.length > 10) {
            System.out.print("...");
        }
        System.out.println();

        // 执行二分查找
        int result = binarySearch(nums, target);
        // 打印查找结果
        System.out.println("查找 " + target + " 的下标为：" + (result == -1 ? "未找到" : result));
    }

    /**
     * 打印数组的指定范围
     *
     * @param nums  数组
     * @param start 开始索引
     * @param end   结束索引（不包含）
     */
    private static void printArray(int[] nums, int start, int end) {
        for (int i = start; i < end; i++) {
            System.out.print(nums[i] + " ");
        }
    }

    /**
     * 快速排序
     *
     * @param nums 待排序数组
     * @param low  起始索引
     * @param high 结束索引
     */
    public static void quickSort(int[] nums, int low, int high) {
        if (nums == null || nums.length == 0 || low >= high) {
            return;
        }
        // 选择基准元素
        int pivot = nums[low + (high - low) / 2];

        // 分区
        int i = low, j = high;
        while (i <= j) {
            while (nums[i] < pivot) {
                i++;
            }
            while (nums[j] > pivot) {
                j--;
            }
            if (i <= j) {
                // 交换元素
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i++;
                j--;
            }
        }
        // 递归排序左半部分
        if (low < j) {
            quickSort(nums, low, j);
        }
        // 递归排序右半部分
        if (i < high) {
            quickSort(nums, i, high);
        }
    }

    /**
     * 二分查找
     *
     * @param nums   已排序数组
     * @param target 目标值
     * @return 目标值在数组中的下标，若不存在则返回-1
     */
    public static int binarySearch(int[] nums, int target) {
        // 空数组或者null检查
        if (nums == null || nums.length == 0) {
            return -1;
        }
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            // 使用位运算计算中间索引，提高性能
            int mid = left + ((right - left) >> 1);
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        // 未找到目标值
        return -1;
    }

}
