
class Solution {
    public int monotoneIncreasingDigits(int n) {

        char[] arr = String.valueOf(n).toCharArray();

        int index = arr.length;

        for (int i = arr.length - 1; i > 0; i--) {

            if (arr[i] < arr[i - 1]) {
                arr[i - 1]--;
                index = i;
            }
        }

        for (int i = index; i < arr.length; i++) {
            arr[i] = '9';
        }

        return Integer.parseInt(new String(arr));
    }
}
