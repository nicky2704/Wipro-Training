public class RandomNumbers {
    public static void main(String[] args) {
        int[] numbers = new int[10];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = (int) (Math.random() * 100);
        }

        System.out.println("Random Numbers:");
        for (int number : numbers) {
            System.out.println(number);
        }
    }
}
