public class Main {
    public static void main(String[] args) {
        Data.init(); // Ініціалізуємо дані
        int threadsCount = 4; // Скільки потоків хочемо
        CalculationThread[] threads = new CalculationThread[threadsCount];

        long startTime = System.currentTimeMillis();

        // Створюємо та запускаємо потоки
        for (int i = 0; i < threadsCount; i++) {
            int start = i * (Data.N / threadsCount);
            int end = (i == threadsCount - 1) ? Data.N : (i + 1) * (Data.N / threadsCount);
            threads[i] = new CalculationThread(start, end);
            threads[i].start();
        }

        // Чекаємо завершення всіх потоків
        for (CalculationThread t : threads) {
            try { t.join(); } catch (InterruptedException e) {}
        }

        long endTime = System.currentTimeMillis();
        System.out.println("Обчислення завершено за: " + (endTime - startTime) + " мс");
        System.out.println("Результат A[0] = " + Data.A[0]);
    }
}