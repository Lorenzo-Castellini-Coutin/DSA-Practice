import java.util.Arrays;
class twoSum {
    public int[] twoSum(int[] nums, int target) {
        int i = 0;
        int j = nums.length - 1;
        int[] sortedNums = nums.clone();
        Arrays.sort(sortedNums);
        int[] resultingArray = new int[2];
        int num1 = 0;
        int num2 = 0;

        while(i < sortedNums.length) {
            if (sortedNums[i] + sortedNums[j] == target) {
                num1 = sortedNums[i];
                num2 = sortedNums[j];
                break;
            }
            else if (sortedNums[i] + sortedNums[j] < target) {
                i++;
            }
            else {
                j--;
            }
        }
        int position = 0;
        for (int x = 0; x < nums.length; x++) {
            if (nums[x] == num1) {
                resultingArray[position] = x;
                position++;
            }
            else if (nums[x] == num2) {
                resultingArray[position] = x;
                position++;
            }
        }
        return resultingArray;
    }
}