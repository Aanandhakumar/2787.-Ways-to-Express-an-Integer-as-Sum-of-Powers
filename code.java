//2787. Ways to Express an Integer as Sum of Powers in java....

//using memoization 

class Solution {
    private static  final int mod = 1_000_000_007;
    private int[][] mem;
    public int numberOfWays(int n, int x) {
        List<Integer> powers = new ArrayList<>();
        for(int i = 1; Math.pow(i,x)<=n; i++){
            powers.add((int)Math.pow(i,x));
        }
        mem = new int[n+1][powers.size()];
        for(int[] row : mem) Arrays.fill(row,-1);
        return dfa(powers,n,0);
    }
    private int dfa(List<Integer> powers, int remaining, int index){
        if(remaining==0) return 1;

        if(remaining<0 || index>=powers.size()) return 0;
        
        if(mem[remaining][index] != -1){
            return mem[remaining][index];
        }


       int take = dfa(powers,remaining-powers.get(index), index+1);
       int skip = dfa(powers,remaining, index+1);

       return mem[remaining][index] = (int)((take+skip)%mod);       
    }
}

// Time Complexity: O(n * m) where n is the target number and m is the number of powers
// Space Complexity: O(n * m) for memoization table