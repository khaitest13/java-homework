public class EvenSumCalculatorLoop {

    /**
     * Bài tập 3: Tính tổng các số chẵn từ 0 đến n bằng vòng lặp.
     *
     * @param n Giới hạn trên (số nguyên dương).
     * @return Tổng các số chẵn.
     */
    public static long calculateEvenSumLoop(int n) {
        // Sử dụng long để tránh tràn số nếu n rất lớn
        long sum = 0;

        // Bắt đầu từ 0, tăng dần i lên 2 mỗi lần lặp (0, 2, 4, ...)
        for (int i = 0; i <= n; i += 2) {
            sum += i;
        }

        return sum;
    }
}
