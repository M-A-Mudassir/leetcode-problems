class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> li = new ArrayList<>();
        if(nums.length == 0){
            return li;
        }
        int st = nums[0];
        int end = nums[0];
        int n = nums.length;
        for(int i=1;i<n;i++){
            if(nums[i] != nums[i-1]+1){
                end = nums[i-1];
                if(st == end){
                    li.add(Integer.toString(st));
                }else{
                    String str = st + "->" + end;
                    li.add(str);
                }
                st = nums[i];
            }
        }
        end = nums[n-1];
        if(st == end){
            li.add(Integer.toString(st));
        }else{
            String str = st + "->" + end;
            li.add(str);
        }
        return li;
    }
}