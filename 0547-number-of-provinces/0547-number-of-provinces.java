import java.util.*;

class Solution {
    
    public int findCircleNum(int[][] isConnected) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0; i<isConnected.length;i++)
        {
            
            adj.add(new ArrayList<>());
        }
        boolean[] visited= new boolean[isConnected.length];
        Arrays.fill(visited,false);
        for(int i = 0; i<isConnected.length;i++)
        {
            for(int j = 0; j<isConnected[0].length;j++)
            {
                if(i!=j && isConnected[i][j]==1)
                {
                    adj.get(i).add(j);
                }
            }
        }
        int count = 0;
        for(int i = 0; i<isConnected.length;i++)
        {
            if(visited[i]==false)
            {dfs(i,visited,adj);
            count++;}
        }
        return count;
        
    }
    public void dfs(int i , boolean[] visited,List<List<Integer>> adj)
    {
        visited[i] = true;
        List<Integer> inneradj = adj.get(i);
        for(int j : inneradj)
        {
            if(visited[j]==false)
            {
                dfs(j,visited,adj);
            }
        }
    }
}