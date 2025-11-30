public class VowelRemover {

    /**
     * Bài tập 1: Xóa tất cả các nguyên âm (a, e, i, o, u) khỏi chuỗi đầu vào.
     *
     * @param inputString Chuỗi ban đầu.
     * @return Chuỗi mới sau khi đã xóa nguyên âm.
     */
    public static String removeVowels(String inputString) {
        // Sử dụng StringBuilder để xây dựng chuỗi kết quả một cách hiệu quả hơn
        // so với việc nối chuỗi thông thường.
        StringBuilder result = new StringBuilder();

        // Chuyển chuỗi đầu vào sang chữ thường để việc kiểm tra nguyên âm
        // được đơn giản, bao gồm cả chữ hoa và chữ thường.
        String lowerCaseInput = inputString.toLowerCase();

        // Duyệt qua từng ký tự trong chuỗi đầu vào
        for (int i = 0; i < inputString.length(); i++) {
            char originalChar = inputString.charAt(i);
            char lowerChar = lowerCaseInput.charAt(i);

            // Kiểm tra nếu ký tự hiện tại KHÔNG phải là nguyên âm
            if (lowerChar != 'a' && lowerChar != 'e' && lowerChar != 'i' && lowerChar != 'o' && lowerChar != 'u') {
                // Nếu không phải nguyên âm, thêm ký tự gốc (giữ nguyên hoa/thường) vào chuỗi kết quả
                result.append(originalChar);
            }
        }

        // Trả về chuỗi kết quả cuối cùng
        return result.toString();
    }
}