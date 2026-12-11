
public class MaximumOccurringElement {
    public static void main(String[] args) {

        int arr[] = {4, 2, 4, 3, 2, 4, 2};

        int maxCount = 0;
        int result = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {

            int count = 0;

            for (int j = 0; j < arr.length; j++) {

                if (arr[i] == arr[j]) {
                    count++;
                }
            }

            if (count > maxCount) {
                maxCount = count;
                result = arr[i];
            } else if (count == maxCount && arr[i] < result) {
                result = arr[i];
            }
        }

        System.out.println(result);
    }
}
