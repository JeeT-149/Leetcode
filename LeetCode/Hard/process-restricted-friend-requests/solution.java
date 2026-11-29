class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int [] parent = new int[n];
        for (int i = 0; i<n; i++){
            parent[i]=i;
        }
        int qlen = requests.length;
        int rlen = restrictions.length;
        boolean[] ans = new boolean[qlen];
        for (int i = 0; i< qlen; i++){
            int ru = find(parent, requests[i][0]);
            int rv = find(parent, requests[i][1]);
            if (ru == rv){
                ans[i]= true;
                continue;
            }
            boolean ok = true;
            for (int j = 0; j<rlen; j++){
                int rx = find(parent, restrictions[j][0]);
                int ry = find(parent, restrictions[j][1]);
                if ((rx == ru && ry == rv) || (rx == rv && ry == ru)){
                    ok = false;
                    break;
                }
            }
            if (ok){
                parent[ru]=rv;
                ans[i]= true;
            }
        }
        return ans;
    }
    private int find(int[] parent, int x){
        while(parent[x] != x){
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}