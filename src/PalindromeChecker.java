public class PalindromeChecker {

    /**
     * Bài tập 7: Kiểm tra chuỗi đối xứng bằng phương pháp hai con trỏ.
     * Bỏ qua chữ hoa/thường và các ký tự không phải chữ cái/số.
     */

    public static boolean isPalindrome(String str) {
        // Xử lý chuỗi đầu vào: chuyển sang chữ thường và loại bỏ khoảng trắng/ký tự đặc biệt
        String cleanedStr = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        int left = 0;
        int right = cleanedStr.length() - 1;

        while (left < right) {
            // So sánh ký tự ở hai đầu
            if (cleanedStr.charAt(left) != cleanedStr.charAt(right)) {
                return false; // Nếu không khớp, không phải chuỗi đối xứng
            }
            left++; // Di chuyển con trỏ trái vào trong
            right--; // Di chuyển con trỏ phải vào trong
        }

        return true; // Nếu vòng lặp kết thúc mà không trả về false, chuỗi là đối xứng
    }
}