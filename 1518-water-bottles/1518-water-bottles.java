class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {
        int totalDrunk = numBottles;
        int emptyBottles = numBottles;

        while (emptyBottles >= numExchange) {
            int newFullBottles = emptyBottles / numExchange;
            int remainingEmpty = emptyBottles % numExchange;

            totalDrunk += newFullBottles;
            emptyBottles = newFullBottles + remainingEmpty;
        }

        return totalDrunk;
    }
}