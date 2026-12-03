class Solution {
    public int passThePillow(int n, int time) {
        int stepsPerPass = n - 1;
        int fullPasses = time / stepsPerPass;
        int extraSteps = time % stepsPerPass;

        if (fullPasses % 2 == 0) {
            return 1 + extraSteps;
        } else {
            return n - extraSteps;
        }
    }
}
