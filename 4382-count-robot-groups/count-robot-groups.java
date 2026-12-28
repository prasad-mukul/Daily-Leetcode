class Solution {
    public int countGroups(int[] position, int[] speed, int distance) {
        int n=speed.length;
        ArrayList<Integer> leaders=new ArrayList<>();
        for(int i=0;i<n;i++)
        {
            if(i==n-1 || position[i+1]-position[i]>distance)
            {
            leaders.add(i);
            }
        }
        int c=1;
        int rleader=leaders.get(leaders.size()-1);
        for(int k=leaders.size()-2;k>=0;k--)
        {
        int lleader=leaders.get(k);
        if(speed[lleader]>speed[rleader])
        {
            
        }
        else
        {
            c++;
            rleader=lleader;
        }
        }
        return c;
    }
}