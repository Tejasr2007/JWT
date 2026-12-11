
public class MinimumDistance {
    public static void main(String[] args) {

        int arr[] = {3, 5, 4, 2, 6, 5, 6, 6, 5, 4, 8};

        int x = 5;
        int y = 6;

        int min = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr.length; j++) {

                if ((arr[i] == x && arr[j] == y) ||
                    (arr[i] == y && arr[j] == x)) {

                    int distance = Math.abs(i - j);

                    if (distance < min) {
                        min = distance;
                    }
                }
            }
        }

        if (min == Integer.MAX_VALUE) {
            System.out.println(-1);
        } else {
            System.out.println(min);
        }
    }
}
