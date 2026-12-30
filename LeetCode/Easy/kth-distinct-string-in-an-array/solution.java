class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        for (int i = 0; i<n; i++){
            String curr = arr[i];
            boolean unique = true;
            for (int j = 0; j<n; j++){
                if (i!=j && curr.equals(arr[j])){
                    unique = false;
                    break;
                }
            }
            if (unique && --k == 0) return curr;
        }   
        return "";
    }
}