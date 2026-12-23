class Solution 
{
    public int[] intersection(int[] nums1, int[] nums2) 
    {
        ArrayList<Integer> list = new ArrayList<>();
        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();
        for(int num: nums1)
        {
            set1.add(num);
        }
        for(int num: nums2)
        {
            set2.add(num);
        }

        for (int num : set1) 
        {
            if (set2.contains(num)) 
            {
                list.add(num);
            }
        }
        int[] result = list.stream().mapToInt(Integer::intValue).toArray();
        return result;
    }
}