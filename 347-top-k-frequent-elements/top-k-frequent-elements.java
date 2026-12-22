class Solution 
{
    public int[] topKFrequent(int[] nums, int k) 
    {
        // 1. Build the HashMap: key = number, value = frequency
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int num : nums) 
        {
            if (freqMap.containsKey(num)) 
            {
                freqMap.put(num, freqMap.get(num) + 1);
            } 
            else 
            {
                freqMap.put(num, 1);
            }
        }

        // 2. Put all unique keys into a list and sort by frequency (highest first)
        List<Integer> list = new ArrayList<>(freqMap.keySet());
        list.sort((a, b) -> freqMap.get(b) - freqMap.get(a));

        // 3. Put the first k keys into the result array and return it
        int[] result = new int[k];
        for (int i = 0; i < k; i++) 
        {
            result[i] = list.get(i);
        }

        return result;
    }
}