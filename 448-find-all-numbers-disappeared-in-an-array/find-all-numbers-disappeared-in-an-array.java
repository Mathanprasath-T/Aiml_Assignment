class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        HashSet <Integer> set=new HashSet<>();
        for( int num:nums){
            set.add(num);
           
        }
        
        // ArrayList<Integer> lst1=new ArrayList<>(set);
        // Collections.sort(lst1);
         
        ArrayList <Integer> lst=new ArrayList<>();
        
        int count=0;
        for(int i=1;i<nums.length+1;i++){
            if(!set.contains(i)){
              
                lst.add(i);
            }
        }
        return lst;
    }
}