class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int ecount = pairs.length;
        int[] coords = new int[ecount << 1];
        for (int i = 0; i< ecount; i++){
            coords[i<<1]= pairs[i][0];
            coords[(i<<1) | 1]= pairs[i][1];
        }
        Arrays.sort(coords);
        int vcount = 0;
        for (int i = 0; i<coords.length; i++){
            if (i==0 || coords[i] != coords[i-1]){
                coords[vcount++]=coords[i];
            }
        }
        int[] head = new int[vcount];
        int[] degdiff = new int[vcount];
        Arrays.fill(head, -1);
        int[] to = new int[ecount];
        int[] next = new int[ecount];
        for (int i = 0; i< ecount; i++){
            int u = Arrays.binarySearch(coords, 0, vcount, pairs[i][0]);
            int v = Arrays.binarySearch(coords, 0, vcount, pairs[i][1]);
            to[i]=v;
            next[i]= head[u];
            head[u]=i;
            degdiff[u]++;
            degdiff[v]--;
        }
        int start = 0;
        for (int i =0; i<vcount; i++){
            if(degdiff[i]==1){
                start = i;
                break;
            }
        }
        int[] stack = new int[ecount+1];
        int top = 0;
        stack[0]= start;
        int[][] ans = new int[ecount][2];
        int writeidx = ecount;
        int prevnode = -1;
        while(top >= 0){
            int u = stack[top];
            int edge = head[u];
            if(edge != -1){
                head[u]=next[edge];
                stack[++top]=to[edge];
            }
            else{
                top--;
                if(prevnode != -1){
                    writeidx--;
                    ans[writeidx][0]=coords[u];
                    ans[writeidx][1]=coords[prevnode];
                }
                prevnode = u;
            }
        }
        return ans;
    }
}