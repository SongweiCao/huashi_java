package study;

public class ArrayTest {
    public static void main(String[] args) {
        int[] nums = {75, 53, 32, 12, 46, 199, 17, 54};
        System.out.print("数组元素输出: ");
        for (var n : nums) {
            System.out.print(" " + n);
        }
        System.out.println();
        for (int i = 0; i < nums.length; i++) {
            System.out.print(" " + nums[i]);
        }
        System.out.println();
    }
}
