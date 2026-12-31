class Solution {
    public int findCenter(int[][] edges) {
        int centre = -1;
        int u = edges[0][0];
        int v = edges[0][1];
        for(int i = 1 ; i < edges.length ; i++){
            int u2 = edges[i][0];
            int v2 = edges[i][1];

            if(u == u2 || u == v2){
                centre = u;
            }
            else if(v == u2 || v == v2){
                centre = v;
            }
        }
        return centre;
    }
}