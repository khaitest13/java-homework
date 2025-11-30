import java.util.Arrays;
import java.util.Scanner;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.HashMap;
import java.util.Map;

public class Main {
//    // Bài tập 1:
//    public static void main(String[] args) {
//        String input1 = "Cybersoft";
//        String output1 = VowelRemover.removeVowels(input1);
//        System.out.println("Input: \"" + input1 + "\"; Output: \"" + output1 + "\"");
//
//        String input2 = "hello";
//        String output2 = VowelRemover.removeVowels(input2);
//        System.out.println("Input: \"" + input2 + "\"; Output: \"" + output2 + "\"");
//    }
//}

//    Bài tập 2:
//    public static void main(String[] args) {
//    int[] input1 = {1, 3, 4, 5, 0, 2};
//    System.out.println("Input: " + Arrays.toString(input1) + "; Output: " + SecondLargestFinder.findSecondLargest(input1));
//    int[] input2 = {10, 5, 10};
//    System.out.println("Input: " + Arrays.toString(input2) + "; Output: " + SecondLargestFinder.findSecondLargest(input2));
//
//    int[] input3 = {3};
//    int result3 = SecondLargestFinder.findSecondLargest(input3);
//    System.out.println("Input: " + Arrays.toString(input3) + "; Output: " + (result3 == Integer.MIN_VALUE ? "Integer.MIN_VALUE" : result3));
//}
//}

    // Bài tập 3:
//    public static void main(String[] args) {
//        int input1 = 10;
//        System.out.println("Input: " + input1 + "; Output: " + EvenSumCalculatorLoop.calculateEvenSumLoop(input1));
//
//        int input2 = 5;
//        System.out.println("Input: " + input2 + "; Output: " + EvenSumCalculatorLoop.calculateEvenSumLoop(input2));
//
//        int input3 = 100;
//        System.out.println("Input: " + input3 + "; Output: " + EvenSumCalculatorLoop.calculateEvenSumLoop(input3));
//    }

    // Bài tập 4:
//    public static void main(String[] args) {
//        String input1 = "Xin chào các bạn";
//        System.out.println("Input: \"" + input1 + "\"; Output: " + WordCounterSplit.countWords(input1));
//
//        String input2 = "Hello World";
//        System.out.println("Input: \"" + input2 + "\"; Output: " + WordCounterSplit.countWords(input2));
//
//        String input4 = "";
//        System.out.println("Input: \"" + input4 + "\"; Output: " + WordCounterSplit.countWords(input4));
//    }

    // Bài tập 5:
//    public static void main(String[] args) {
//        String input1 = "Xin chào các bạn";
//        System.out.println("Input: \"" + input1 + "\"; Output: \"" + FirstLetterPrinter.getFirstLetters(input1) + "\"");
//
//        String input2 = "Hello World";
//        System.out.println("Input: \"" + input2 + "\"; Output: \"" + FirstLetterPrinter.getFirstLetters(input2) + "\"");
//
//        String input4 = "";
//        System.out.println("Input: \"" + input4 + "\"; Output: \"" + FirstLetterPrinter.getFirstLetters(input4) + "\"");
//    }

//    Bài tập 6:
//        public static void main(String[] args) {
//            Scanner scanner = new Scanner(System.in);
//            System.out.println("--- Chương trình tính thuế thu nhập cá nhân ---");
//            System.out.print("Vui lòng nhập tổng thu nhập hàng năm (VNĐ): ");
//
//            double annualIncome = 0;
//            try {
//                annualIncome = scanner.nextDouble();
//                if (annualIncome < 0) {
//                    System.out.println("Thu nhập không thể là số âm. Vui lòng nhập lại.");
//                    return;
//                }
//            } catch (java.util.InputMismatchException e) {
//                System.out.println("Đầu vào không hợp lệ. Vui lòng nhập một số.");
//                return;
//            } finally {
//                scanner.close();
//            }
//
//            double tax = PersonalIncomeTaxCalculator.calculateTax(annualIncome);
//
//            System.out.printf("Tổng thu nhập hàng năm của bạn là: %.2f VNĐ%n", annualIncome);
//            System.out.printf("Số thuế thu nhập cá nhân phải trả là: %.2f VNĐ%n", tax);
//        }

//    Bài tập 7:
//    public static void main(String[] args) {
//        String input1 = "madam";
//        String input2 = "hello";
//        String input3 = "A man, a plan, a canal: Panama"; // Ví dụ phức tạp hơn
//
//        System.out.println("Input: \"" + input1 + "\" -> Output: " + PalindromeChecker.isPalindrome(input1));
//        System.out.println("Input: \"" + input2 + "\" -> Output: " + PalindromeChecker.isPalindrome(input2));
//        System.out.println("Input: \"" + input3 + "\" -> Output: " + PalindromeChecker.isPalindrome(input3));
//    }

//    Bài tập 8:
//    public static void main(String[] args) {
//        String input1 = "programming";
//        String input2 = "abca";
//        String input3 = "Live long and prosper";
//
//        System.out.println("Input: \"" + input1 + "\" -> Output: \"" + DuplicateCharacterRemover.removeDuplicates(input1) + "\"");
//        System.out.println("Input: \"" + input2 + "\" -> Output: \"" + DuplicateCharacterRemover.removeDuplicates(input2) + "\"");
//        System.out.println("Input: \"" + input3 + "\" -> Output: \"" + DuplicateCharacterRemover.removeDuplicates(input3) + "\"");
//    }

//    Bài tập 9:
//public static void main(String[] args) {
//    int[] numbers1 = {2, 7, 11, 15};
//    int target1 = 9;
//    int[] result1 = TwoSumSorted.twoSum(numbers1, target1);
//    System.out.println("Input: numbers = [2,7,11,15], target = 9");
//    System.out.println("Output: [" + result1[0] + "," + result1[1] + "]");
//
//    int[] numbers2 = {2, 3, 4};
//    int target2 = 6;
//    int[] result2 = TwoSumSorted.twoSum(numbers2, target2);
//    System.out.println("\nInput: numbers = [2,3,4], target = 6");
//    System.out.println("Output: [" + result2[0] + "," + result2[1] + "]");
//
//    int[] numbers3 = {-1, 0};
//    int target3 = -1;
//    int[] result3 = TwoSumSorted.twoSum(numbers3, target3);
//    System.out.println("\nInput: numbers = [-1, 0], target = -1");
//    System.out.println("Output: [" + result3[0] + "," + result3[1] + "]");
//}

//    Bài tập 10:
//public static void main(String[] args) {
//    String input1 = "babad";
//    String input2 = "cbbd";
//    String input3 = "forgeeksskeegfor";
//
//    System.out.println("Input: \"" + input1 + "\" -> Output: \"" + LongestPalindromicSubstring.findLongestPalindrome(input1) + "\"");
//    System.out.println("Input: \"" + input2 + "\" -> Output: \"" + LongestPalindromicSubstring.findLongestPalindrome(input2) + "\"");
//    System.out.println("Input: \"" + input3 + "\" -> Output: \"" + LongestPalindromicSubstring.findLongestPalindrome(input3) + "\"");
//}

//    Bài tập 11:
public static void main(String[] args) {
    String s = "ADOBECODEBANC";
    String t = "ABC";
    System.out.println("Input: s = \"" + s + "\", t = \"" + t + "\"");
    System.out.println("Output: \"" + MinimumWindowSubstring.minWindow(s, t) + "\"");

    String s2 = "a";
    String t2 = "a";
    System.out.println("Input: s = \"" + s2 + "\", t = \"" + t2 + "\"");
    System.out.println("Output: \"" + MinimumWindowSubstring.minWindow(s2, t2) + "\"");
}
}
