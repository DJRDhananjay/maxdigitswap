public class Main {

    static String max;

    static void solve(char arr[], int k, int index) {

        if (k == 0 || index == arr.length)
            return;

        char largest = arr[index];

        // Find largest digit
        for (int i = index + 1; i < arr.length; i++) {
            if (arr[i] > largest) {
                largest = arr[i];
            }
        }

        if (largest != arr[index])
            k--;

        // Try every occurrence of largest digit
        for (int i = arr.length - 1; i >= index; i--) {

            if (arr[i] == largest) {

                // Swap
                char temp = arr[index];
                arr[index] = arr[i];
                arr[i] = temp;

                // Build current string manually
                String current = "";

                for (int j = 0; j < arr.length; j++) {
                    current = current + arr[j];
                }

                // Compare manually
                boolean greater = false;

                for (int j = 0; j < current.length(); j++) {

                    if (current.charAt(j) > max.charAt(j)) {
                        greater = true;
                        break;
                    } else if (current.charAt(j) < max.charAt(j)) {
                        break;
                    }
                }

                if (greater)
                    max = current;

                solve(arr, k, index + 1);

                // Backtrack
                temp = arr[index];
                arr[index] = arr[i];
                arr[i] = temp;
            }
        }
    }

    public static void main(String[] args) {

        String number = "129814999";
        int k = 4;

        max = number;

        // Convert manually to char array
        char arr[] = new char[number.length()];

        for (int i = 0; i < number.length(); i++) {
            arr[i] = number.charAt(i);
        }

        solve(arr, k, 0);

        System.out.println("Maximum Number = " + max);
    }
}
