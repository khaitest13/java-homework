public class TwoSumSorted {

    /**
     * Bài tập 9: Tìm hai số trong mảng đã sắp xếp có tổng bằng target.
     *
     * @param numbers Mảng số nguyên đã được sắp xếp tăng dần.
     * @param target  Giá trị tổng cần tìm.
     * @return Một mảng chứa chỉ số (dựa trên 1) của hai số đó.
     */
    public static int[] twoSum(int[] numbers, int target) {
        // Khởi tạo hai con trỏ
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int currentSum = numbers[left] + numbers[right];

            if (currentSum == target) {
                // Tìm thấy cặp số. Trả về index dựa trên 1 (nên cộng 1 vào chỉ số 0-based)
                return new int[]{left + 1, right + 1};
            } else if (currentSum < target) {
                // Tổng quá nhỏ, cần tăng giá trị bên trái lên
                left++;
            } else {
                // Tổng quá lớn, cần giảm giá trị bên phải xuống
                right--;
            }
        }

        // Theo yêu cầu đề bài, luôn có chính xác một giải pháp,
        // nên vòng lặp while sẽ luôn kết thúc bằng việc trả về kết quả.
        // Dòng này chỉ để thỏa mãn yêu cầu của trình biên dịch Java.
        return new int[]{-1, -1};
    }
}