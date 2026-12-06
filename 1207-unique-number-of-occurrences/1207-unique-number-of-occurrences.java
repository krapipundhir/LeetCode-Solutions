class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        Arrays.sort(arr);

        int[] freq = new int[arr.length];
        int index = 0;

        int count = 1;

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] == arr[i - 1]) {
                count++;
            } else {
                freq[index++] = count;
                count = 1;
            }
        }

        freq[index++] = count;

        for (int i = 0; i < index; i++) {
            for (int j = i + 1; j < index; j++) {

                if (freq[i] == freq[j]) {
                    return false;
                }
            }
        }

        return true;
    }
}