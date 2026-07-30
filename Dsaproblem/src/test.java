public class test {
    public static void main(String[] args) {
        //Move Zeroes//
        int numbers[] = {2, 7, 11, 15};
        int target = 9;
        int left=0;
        int right=numbers.length-1;
        while (left<=right){
            int sum=numbers[left]+numbers[right];
            if(sum==target){
                System.out.println("sum:"+sum);
                break;
            } else if (sum<target) {
                left++;
            }
            else {
               right--;
            }
        }
    }
}
