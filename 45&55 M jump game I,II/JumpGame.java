public class JumpGame {

    public static void main(String[] args){
//        int[] nums = {3,2,1,0,4};
        int[] nums = {2,3,1,1,4};
        System.out.println(jump(nums));
    }
    public static boolean canJump(int[] nums){
        // 55
        // 虽然说限制了nums.length一定大于等于1
        if(nums.length == 1){
            return true;
        }else if(nums.length == 0 || nums[0] == 0){
            return false;
        }
        int idx = 0;
        int zeroIdx = 0;
        boolean can = false;
        while(idx <= nums.length){
            System.out.println(idx + " " + nums[idx]);
            idx = idx + nums[idx];
            if(idx >= nums.length - 1){
                break;
            }
            if(nums[idx] == 0) {
                zeroIdx = idx;
                can = false;
                while(idx != 0){
                    idx--;
                    if(idx + nums[idx] >= zeroIdx + 1){
                        can = true;
                        break;
                    }
                }
                if(!can){
                    return false;
                }
            }
        }
        return true;
    }
    public static int jump(int[] nums){
        if(nums.length <= 1){
            return 0;
        }
        boolean end = false;
        int idx = 0;
        int steps = 0;
        int endIdx = nums.length - 1;
        while(!end){
            if(idx + nums[idx] >= endIdx){
                steps++;
                endIdx = idx;
                if(idx == 0){
                    end = true;
                }
                idx = 0;
            }else{
                idx++;
            }
        }
        return steps;
    }
}
