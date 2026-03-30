public class CalculationThread extends Thread {
    private int start, end;

    public CalculationThread(int start, int end) {
        this.start = start;
        this.end = end;
    }

    @Override
    public void run() {
        System.out.println("Потік " + getName() + " розпочав роботу (" + start + "-" + end + ")");
        
        for (int i = start; i < end; i++) {
            double part1 = 0;
            double part2 = 0;
            for (int j = 0; j < Data.N; j++) {
                part1 += Data.B[j] * Data.MB[j][i];
                part2 += Data.C[j] * (Data.MC[j][i] + Data.alpha * Data.MD[j][i]);
            }
            Data.A[i] = part1 + part2;
        }

        try {
            Thread.sleep(100); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Потік " + getName() + " завершив роботу.");
    }
}