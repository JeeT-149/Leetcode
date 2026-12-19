class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int slen = s.length();
        int idx = 0;
        for (String word : words){
            int wlen = word.length();
            if(idx + wlen > slen) return false;
            for (int j = 0 ; j < wlen; j++){
                if (s.charAt(idx+j) != word.charAt(j)) return false;
            }
            idx += wlen;
            if (idx == slen) return true;
        }
        return false;
    }
}