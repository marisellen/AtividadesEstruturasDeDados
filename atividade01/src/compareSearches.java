public class compareSearches {
        public static int BinarySearch(int[] arr, int key){
            for (int i = 0; i < arr.length; i++){
                if (arr[i] == key) return i;
            }
            return -1;
        }

        public static int linearSearch(int[] arr, int key){
            int start = 0;
            int end = arr.length - 1;
            while (start <= end) {
                int middle = (start + end) / 2;
                if (arr[middle] == key) {
                    return middle;
                }else if (arr[middle] < key) {
                    start = middle + 1;
                }else end = middle -1;
            }
            return -1;
        }






}