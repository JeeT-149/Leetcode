class Solution {
    public String resultingString(String s) {
        char[] arr = s.toCharArray();
        int top = -1;
        for (int i = 0; i<arr.length; i++){
            char c = arr[i];
            if (top>= 0){
                int diff = c - arr[top];
                if (diff == 1 || diff == -1 || diff == 25 || diff == -25){
                    top--;
                    continue;
                }
            }
            arr[++top]=c;
        }
        return new String(arr, 0, top+1);
    }
}