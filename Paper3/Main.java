public class Main {
    public static void main(String[] args) {

        int[] arr = {2, 7, 4, 5, 3, 8, 1};
        int target = 9;

        System.out.println("Pairs whose sum is " + target + ":");

        for (int i = 0; i < arr.length; i++) {

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] + arr[j] == target) {
                    System.out.println("(" + arr[i] + ", " + arr[j] + ")");
                }
            }
        }
    }
}