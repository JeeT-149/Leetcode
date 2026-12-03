import java.util.Arrays;
import java.util.List;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int totalGroups = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = totalGroups++;
            }
        }

        int totalEdges = 0;
        for (int i = 0; i < n; i++) {
            totalEdges += beforeItems.get(i).size();
        }

        // Flat forward-star graph for items
        int[] itemHead = new int[n];
        int[] itemTo = new int[totalEdges];
        int[] itemNext = new int[totalEdges];
        int[] itemInDeg = new int[n];
        Arrays.fill(itemHead, -1);

        // Flat forward-star graph for groups
        int[] groupHead = new int[totalGroups];
        int[] groupTo = new int[totalEdges];
        int[] groupNext = new int[totalEdges];
        int[] groupInDeg = new int[totalGroups];
        Arrays.fill(groupHead, -1);

        int itemEdgeIdx = 0;
        int groupEdgeIdx = 0;

        for (int curr = 0; curr < n; curr++) {
            List<Integer> preds = beforeItems.get(curr);
            int currGroup = group[curr];
            for (int k = 0; k < preds.size(); k++) {
                int prev = preds.get(k);

                itemTo[itemEdgeIdx] = curr;
                itemNext[itemEdgeIdx] = itemHead[prev];
                itemHead[prev] = itemEdgeIdx++;
                itemInDeg[curr]++;

                int prevGroup = group[prev];
                if (prevGroup != currGroup) {
                    groupTo[groupEdgeIdx] = currGroup;
                    groupNext[groupEdgeIdx] = groupHead[prevGroup];
                    groupHead[prevGroup] = groupEdgeIdx++;
                    groupInDeg[currGroup]++;
                }
            }
        }

        // Stage 1: Topological sort of groups
        int[] groupOrder = new int[totalGroups];
        int gHead = 0;
        int gTail = 0;
        for (int g = 0; g < totalGroups; g++) {
            if (groupInDeg[g] == 0) {
                groupOrder[gTail++] = g;
            }
        }
        while (gHead < gTail) {
            int u = groupOrder[gHead++];
            for (int e = groupHead[u]; e != -1; e = groupNext[e]) {
                int v = groupTo[e];
                if (--groupInDeg[v] == 0) {
                    groupOrder[gTail++] = v;
                }
            }
        }
        if (gTail < totalGroups) {
            return new int[0];
        }

        // Stage 2: Topological sort of items
        int[] itemOrder = new int[n];
        int iHead = 0;
        int iTail = 0;
        for (int i = 0; i < n; i++) {
            if (itemInDeg[i] == 0) {
                itemOrder[iTail++] = i;
            }
        }
        while (iHead < iTail) {
            int u = itemOrder[iHead++];
            for (int e = itemHead[u]; e != -1; e = itemNext[e]) {
                int v = itemTo[e];
                if (--itemInDeg[v] == 0) {
                    itemOrder[iTail++] = v;
                }
            }
        }
        if (iTail < n) {
            return new int[0];
        }

        // Bucket sorted items into contiguous group slices via counting offsets
        int[] groupCount = new int[totalGroups];
        for (int i = 0; i < n; i++) {
            groupCount[group[i]]++;
        }

        int[] groupOffset = new int[totalGroups];
        int running = 0;
        for (int i = 0; i < totalGroups; i++) {
            int g = groupOrder[i];
            groupOffset[g] = running;
            running += groupCount[g];
        }

        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            int item = itemOrder[i];
            int g = group[item];
            ans[groupOffset[g]++] = item;
        }

        return ans;
    }
}