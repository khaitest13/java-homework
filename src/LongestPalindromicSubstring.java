public class LongestPalindromicSubstring {

    // Biến toàn cục để lưu trữ chuỗi đối xứng dài nhất được tìm thấy
    private static String longestPalindrome = "";

    /**
     * Bài tập 10: Phương thức chính tìm chuỗi con đối xứng dài nhất.
     */
    public static String findLongestPalindrome(String s) {
        if (s == null || s.length() < 1) return "";

        longestPalindrome = "";

        for (int i = 0; i < s.length(); i++) {
            // Mở rộng từ tâm là một ký tự đơn (ví dụ: 'a' trong "bab")
            expandAroundCenter(s, i, i);

            // Mở rộng từ tâm là hai ký tự (ví dụ: "bb" trong "cbbd")
            expandAroundCenter(s, i, i + 1);
        }

        return longestPalindrome;
    }

    /**
     * Phương thức mở rộng từ một tâm cho trước và cập nhật chuỗi dài nhất.
     *
     * @param s     Chuỗi gốc.
     * @param left  Vị trí bắt đầu bên trái (tâm).
     * @param right Vị trí bắt đầu bên phải (tâm).
     */
    private static void expandAroundCenter(String s, int left, int right) {
        int l = left;
        int r = right;

        // Mở rộng khi các ký tự bên trái và bên phải còn giống nhau và nằm trong giới hạn chuỗi
        while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
            // Tính chiều dài hiện tại của chuỗi đối xứng
            int currentLength = r - l + 1;

            // Nếu chuỗi đối xứng hiện tại dài hơn chuỗi đối xứng dài nhất đã lưu
            if (currentLength > longestPalindrome.length()) {
                // Cập nhật chuỗi đối xứng dài nhất
                longestPalindrome = s.substring(l, r + 1);
            }
            l--; // Di chuyển sang trái
            r++; // Di chuyển sang phải
        }
    }
}