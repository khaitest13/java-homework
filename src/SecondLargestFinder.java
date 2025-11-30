import java.util.Arrays;

    public class SecondLargestFinder {
        /**
         * Bài tập 2: Tìm giá trị lớn thứ hai trong mảng số nguyên.
         *
         * @param numbers Mảng số nguyên đầu vào.
         * @return Giá trị lớn thứ hai. Trả về Integer.MIN_VALUE nếu không tìm thấy.
         */
        public static int findSecondLargest(int[] numbers) {
            // Yêu cầu 1: Kiểm tra nếu mảng có ít hơn 2 phần tử
            if (numbers == null || numbers.length < 2) {
                return Integer.MIN_VALUE;
            }

            // Khởi tạo hai biến để lưu trữ giá trị lớn nhất và lớn thứ hai.
            // Gán giá trị ban đầu là giá trị nhỏ nhất có thể của kiểu int.
            int largest = Integer.MIN_VALUE;
            int secondLargest = Integer.MIN_VALUE;

            // Duyệt qua mảng một lần
            for (int number : numbers) {

                // Nếu phần tử hiện tại lớn hơn số lớn nhất đã tìm thấy
                if (number > largest) {
                    // Cập nhật secondLargest thành giá trị của largest cũ
                    secondLargest = largest;
                    // Cập nhật largest thành phần tử hiện tại
                    largest = number;
                }
                // Nếu phần tử hiện tại KHÔNG bằng largest,
                // VÀ nó lớn hơn secondLargest đã tìm thấy
                else if (number > secondLargest && number != largest) {
                    // Cập nhật secondLargest thành phần tử hiện tại
                    secondLargest = number;
                }
            }

            // Trả về kết quả sau khi duyệt xong mảng.
            // Nếu secondLargest vẫn là Integer.MIN_VALUE (trong trường hợp tất cả các số
            // trong mảng đều giống nhau, ví dụ [10, 10, 10]), thì đây chính là giá trị
            // đặc biệt theo yêu cầu.
            return secondLargest;
        }
}
