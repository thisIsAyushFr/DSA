class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {
        int nb = numBottles;
        int re = numBottles;
        int ne = numExchange;
        int count = numBottles;
        while(re>=ne){
            re=re-ne+1;
            count=count+1;
        }
        return count;
    }
}