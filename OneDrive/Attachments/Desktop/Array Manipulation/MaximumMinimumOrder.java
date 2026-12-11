
public class MaximumMinimumOrder {
    public static void main(String[] args) {

        int arr[] = {1, 2, 3, 4, 5, 6};

        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {

            if (start != end) {
                System.out.print(arr[end] + " ");
                System.out.print(arr[start] + " ");
            } else {
                System.out.print(arr[start]);
            }

            start++;
            end--;
        }
    }
}
