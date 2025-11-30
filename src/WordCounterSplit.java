public class WordCounterSplit {

    /**
     * Bài tập 4: Đếm số từ trong một chuỗi bằng cách tách chuỗi dựa trên khoảng trắng.
     *
     * @param sentence Chuỗi đầu vào.
     * @return Số lượng từ.
     */
    public static int countWords(String sentence) {
        // Kiểm tra trường hợp chuỗi rỗng hoặc chỉ chứa khoảng trắng
        if (sentence == null || sentence.trim().isEmpty()) {
            return 0;
        }

        // Tách chuỗi bằng regex "\\s+"
        // "\\s" đại diện cho bất kỳ ký tự khoảng trắng nào (dấu cách, tab, xuống dòng)
        // "+" nghĩa là một hoặc nhiều ký tự khoảng trắng liên tiếp
        // Điều này xử lý tốt trường hợp có nhiều dấu cách giữa các từ.
        String[] words = sentence.trim().split("\\s+");

        // Độ dài của mảng chính là số từ
        return words.length;
    }
}