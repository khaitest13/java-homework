public class PersonalIncomeTaxCalculator {
    /**
     * Bài tập 6: Phương thức tính thuế thu nhập cá nhân theo biểu thuế lũy tiến từng phần.
     * @param income Thu nhập chịu thuế hàng năm.
     * @return Tổng số thuế phải trả.
     */
    public static double calculateTax(double income) {
        double tax = 0;

        // Bậc 1: 0 - 5 triệu (5%)
        if (income <= 5000000) {
            tax = income * 0.05;
        }
        // Bậc 2: 5 triệu - 10 triệu (10% cho phần vượt)
        else if (income <= 10000000) {
            // Thuế bậc 1 cố định (5tr * 5%) + Thuế bậc 2 (phần còn lại * 10%)
            tax = (5000000 * 0.05) + ((income - 5000000) * 0.10);
        }
        // Bậc 3: 10 triệu - 18 triệu (15% cho phần vượt)
        else if (income <= 18000000) {
            // Thuế bậc 1 + 2 cố định + Thuế bậc 3 (phần còn lại * 15%)
            tax = (5000000 * 0.05) + (5000000 * 0.10) + ((income - 10000000) * 0.15);
        }
        // Bậc 4: 18 triệu - 32 triệu (20% cho phần vượt)
        else if (income <= 32000000) {
            tax = (5000000 * 0.05) + (5000000 * 0.10) + (8000000 * 0.15) + ((income - 18000000) * 0.20);
        }
        // Bậc 5: 32 triệu - 52 triệu (25% cho phần vượt)
        else if (income <= 52000000) {
            tax = (5000000 * 0.05) + (5000000 * 0.10) + (8000000 * 0.15) + (14000000 * 0.20) + ((income - 32000000) * 0.25);
        }
        // Bậc 6: 52 triệu - 80 triệu (30% cho phần vượt)
        else if (income <= 80000000) {
            tax = (5000000 * 0.05) + (5000000 * 0.10) + (8000000 * 0.15) + (14000000 * 0.20) + (20000000 * 0.25) + ((income - 52000000) * 0.30);
        }
        // Bậc 7: Trên 80 triệu (35% cho phần vượt)
        else {
            tax = (5000000 * 0.05) + (5000000 * 0.10) + (8000000 * 0.15) + (14000000 * 0.20) + (20000000 * 0.25) + (28000000 * 0.30) + ((income - 80000000) * 0.35);
        }

        return tax;
    }
}

