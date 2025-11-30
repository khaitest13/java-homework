import java.util.LinkedHashSet;
import java.util.Set;

public class DuplicateCharacterRemover {

    /**
     * Bài tập 8: Phương thức xóa các ký tự lặp lại khỏi chuỗi, giữ lại thứ tự xuất hiện đầu tiên.
     *
     * @param inputString Chuỗi đầu vào có chứa ký tự lặp lại.
     * @return Chuỗi mới chỉ chứa các ký tự duy nhất theo đúng thứ tự.
     */
    public static String removeDuplicates(String inputString) {
        if (inputString == null || inputString.isEmpty()) {
            return inputString;
        }

        // LinkedHashSet được sử dụng vì 2 lý do:
        // 1. Nó là một Set, chỉ lưu trữ các phần tử duy nhất (không trùng lặp).
        // 2. Nó là Linked, duy trì thứ tự các phần tử được chèn vào.
        Set<Character> seenCharacters = new LinkedHashSet<>();

        // StringBuilder hiệu quả hơn trong việc xây dựng chuỗi khi có nhiều lần thay đổi.
        StringBuilder resultBuilder = new StringBuilder();

        // Duyệt qua từng ký tự trong chuỗi đầu vào
        for (char character : inputString.toCharArray()) {
            // Nếu ký tự này chưa được thấy (chưa có trong Set)
            if (seenCharacters.add(character)) {
                // Thêm ký tự đó vào Set để đánh dấu là đã thấy
                // Và thêm ký tự đó vào chuỗi kết quả
                resultBuilder.append(character);
            }
            // Nếu add() trả về false (ký tự đã tồn tại), chúng ta bỏ qua ký tự đó
        }

        return resultBuilder.toString();
    }
}