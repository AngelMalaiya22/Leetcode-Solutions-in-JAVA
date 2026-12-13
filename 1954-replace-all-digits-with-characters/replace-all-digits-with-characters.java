class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();
        
        for (int i = 1; i < arr.length; i += 2) {
            // Convert digit character to integer value (arr[i] - '0')
            // and add it to the previous character arr[i - 1]
            arr[i] = (char) (arr[i - 1] + (arr[i] - '0'));
        }
        
        return new String(arr);
    }
}