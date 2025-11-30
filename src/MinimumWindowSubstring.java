import java.util.HashMap;
import java.util.Map;

public class MinimumWindowSubstring {

    /**
     *  Bài tập 11: Tìm chuỗi con nhỏ nhất của s chứa tất cả các ký tự trong t.
     * Độ phức tạp thời gian: O(S + T), Độ phức tạp không gian: O(S + T)
     */
    public static String minWindow(String s, String t) {
        if (s == null || t == null || s.length() == 0 || t.length() == 0 || t.length() > s.length()) {
            return "";
        }

        // Bước 1: Đếm tần suất ký tự trong T
        Map<Character, Integer> counts = new HashMap<>();
        for (char c : t.toCharArray()) {
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }

        int left = 0;
        int count = counts.size(); // Số lượng các loại ký tự duy nhất cần tìm
        int minLength = Integer.MAX_VALUE;
        int minStart = 0;

        // Duyệt chuỗi S bằng con trỏ phải (right)
        for (int right = 0; right < s.length(); right++) {
            char charR = s.charAt(right);
            if (counts.containsKey(charR)) {
                counts.put(charR, counts.get(charR) - 1);
                if (counts.get(charR) == 0) {
                    count--; // Một loại ký tự đã được tìm đủ
                }
            }

            // Khi tìm đủ tất cả các ký tự (count == 0), cố gắng thu hẹp cửa sổ từ trái
            while (count == 0) {
                char charL = s.charAt(left);
                int currentWindowLength = right - left + 1;

                if (currentWindowLength < minLength) {
                    minLength = currentWindowLength;
                    minStart = left;
                }

                // Thu hẹp cửa sổ: Đẩy con trỏ trái (left) tiến lên
                if (counts.containsKey(charL)) {
                    counts.put(charL, counts.get(charL) + 1);
                    if (counts.get(charL) > 0) {
                        count++; // Cần tìm lại ký tự này
                    }
                }
                left++;
            }
        }

        if (minLength == Integer.MAX_VALUE) {
            return "";
        }

        return s.substring(minStart, minStart + minLength);
    }
}