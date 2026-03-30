public class Data {
    public static int N = 1000; // Розмірність
    public static double alpha = 5.5;
    
    public static double[] A = new double[N];
    public static double[] B = new double[N];
    public static double[] C = new double[N];
    
    public static double[][] MB = new double[N][N];
    public static double[][] MC = new double[N][N];
    public static double[][] MD = new double[N][N];

    // Метод для заповнення одиницями (для тесту)
    public static void init() {
        for (int i = 0; i < N; i++) {
            B[i] = 1; C[i] = 1;
            for (int j = 0; j < N; j++) {
                MB[i][j] = 1; MC[i][j] = 1; MD[i][j] = 1;
            }
        }
    }
}