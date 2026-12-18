class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List <Integer>> list = new ArrayList<>();
        List <Integer> ans = new ArrayList<>();
        subset(ans,nums,0,list);
        return list; 
    }
    public void subset(List<Integer> ans,int [] nums, int idx , List<List<Integer>> list){
        if(idx == nums.length){
            list.add(new ArrayList<>(ans));
            return;
        }
        int i = nums[idx];
        subset(ans,nums,idx+1,list);
        ans.add(i);
        subset(ans,nums,idx+1,list);
        ans.remove(ans.size()-1);
    }
}