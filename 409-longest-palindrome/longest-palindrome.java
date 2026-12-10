class Solution {
    public int longestPalindrome(String s) {
        int[] arr = new int[127];
        for(char ch : s.toCharArray()){
            arr[ch]++;
        }
        int total = 0;
        boolean odd = false;
        for(int i: arr){
            if(i%2 == 0){
                total+=i;
            }
            else{
                total+= i -1;
                odd = true;
            }
        }
        total += (odd)?1:0;
        return total;
    }
}