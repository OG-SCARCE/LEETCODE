class Solution {
    public String[] assignUmbrella(int[] rain) {
        int n =  rain.length;
        String[] ans = new String[n];

        int alice = 0;
        int bob = 0;

        for(int i = 0; i < n; i++){
            boolean aliceneed = (i < n - 1 && rain[i] == 1 && rain[i + 1] == 1);
            boolean bobneed = (rain[i] == 1);
            if(aliceneed && bobneed){
                if(alice <= bob){
                    ans[i] = "Alice";
                    alice++;
                    
                }
                else {
                    ans[i] = "Bob";
                    bob++;
                }
            }
            else if(aliceneed){
                ans[i] = "Alice";
                alice++;
            }else if (bobneed){
                ans[i] = "Bob";
                bob++;
            }else{
                ans[i] = "None";
            }
        }
        return ans;
    }
}
