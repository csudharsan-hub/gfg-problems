class Solution {
    public int removeDuplicates(int[] nums) {
        Map<Integer,Integer> map = new LinkedHashMap<>();
        for(int i = 0; i < nums.length; i++){
            map.put(nums[i],map.getOrDefault(nums[i] , 0) + 1);
        }
       // List<Integer> list = new ArrayList<>();
       int l=0;
        for(Map.Entry<Integer,Integer> m : map.entrySet()){
            if(m.getValue()>2){
                for(int i = 0;i < 2;i++){
                    //list.add(m.getKey());
                    nums[l++] = m.getKey();
                }
            }else{
                for(int i = 0;i < m.getValue(); i++){
                    //list.add(m.getKey());
                    nums[l++]=m.getKey();
                }
            }
        }
        // for(int i = 0; i < list.size();i++){
        //     nums[i] = list.get(i);
        // }
        return l;
    }
}