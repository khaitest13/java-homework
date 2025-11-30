import java.util.StringJoiner;

public class FirstLetterPrinter {

    /**
     * Bài tập 5: Trích xuất chữ cái đầu tiên của mỗi từ trong chuỗi và nối chúng lại.
     *
     * @param sentence Chuỗi đầu vào.
     * @return Chuỗi chứa các chữ cái đầu tiên, cách nhau bằng dấu cách.
     */
    public static String getFirstLetters(String sentence) {
        // Kiểm tra trường hợp chuỗi rỗng hoặc null
        if (sentence == null || sentence.trim().isEmpty()) {
            return "";
        }

        // Tách chuỗi thành mảng các từ dựa trên một hoặc nhiều khoảng trắng.
        String[] words = sentence.trim().split("\\s+");

        // Sử dụng StringBuilder hoặc StringJoiner để xây dựng chuỗi kết quả hiệu quả.
        // StringJoiner giúp quản lý dấu cách giữa các chữ cái dễ dàng hơn.
        StringJoiner result = new StringJoiner(" ");

        for (String word : words) {
            // Đảm bảo từ đó không rỗng (trường hợp có nhiều khoảng trắng ở đầu/cuối)
            if (!word.isEmpty()) {
                // Lấy ký tự đầu tiên (ở index 0) và thêm vào trình nối chuỗi
                result.add(String.valueOf(word.charAt(0)));
            }
        }

        return result.toString();
    }
}
