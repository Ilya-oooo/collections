package ru.moon.spring;

import java.util.Arrays;
import java.util.List;

public class SuffixSum {

    public static void main(String[] args) {
        int[] arr = {1,3,4,8};
        int[][] queries = {{0,1}, {1,2}, {0,3}, {3,3}};
        System.out.println(Arrays.toString(xorQueries(arr, queries)));
        System.out.println(14 ^ 6);
    }


    public static int[] xorQueries(int[] arr, int[][] queries) {
        int[] prefix_sum = new int[arr.length + 1];
        prefix_sum[1] = arr[0];
        for (int i = 2; i < prefix_sum.length; i++) {
            prefix_sum[i] = prefix_sum[i - 1] ^ arr[i - 1];
        }

        int[] answer = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            answer[i] = prefix_sum[queries[i][1] + 1] ^ prefix_sum[queries[i][0]];
        }
        System.out.println(Arrays.toString(prefix_sum));

        return answer;
    }

//    int[] array1 = {1,2};
//    int[] array2 = {3,10,21};
//
//    int[] array3 = {2,3,5,-5,-1};
//    int[] array4 = {-3,2,-3,4,2};
//        System.out.println(minStartValue(array4));

    public static int minStartValue(int[] nums) {
        int[] prefix_sum = new int[nums.length];
        prefix_sum[0] = nums[0];
        for (int i = 1; i < nums.length; i++) {
            prefix_sum[i] = prefix_sum[i - 1] + nums[i];
        }
        int min = prefix_sum[0];
        for (int i = 1; i < prefix_sum.length; i++) {
            if(min > prefix_sum[i]){
                min = prefix_sum[i];
            }
        }
        System.out.println(Arrays.toString(prefix_sum) + "      min - " + min);

        return (min > 0) ? 1 : -min + 1;
    }


//    int[] array1 = {4,5,2,1};
//    int[] array2 = {3,10,21};
//
//    int[] array3 = {2,3,4,5};
//    int[] array4 = {1};
//
//    int[] array5 = {736411,184882,914641,37925,214915};
//    int[] array6 = {331244,273144,118983,118252,305688,718089,665450};
//
//
//    int[] array7 = {23423,432432,32423};
//    int[] array8 = {1,2,3};
//
//
//    int[] array9 = {736411,184882,914641,37925,214915};
//    int[] array11 = {331244,273144,118983,118252,305688,718089,665450};  // excepted [2,2,1,1,2,3,3]
//
//        System.out.println(Arrays.toString(answerQueries(array9, array11)));
////        System.out.println(Arrays.toString(answerQueries(array1, array2)));

    public static int[] answerQueries(int[] nums, int[] queries) {
        Arrays.sort(nums); // Сортируем nums
        int n = nums.length;

        int[] prefixSum = new int[n];
        prefixSum[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefixSum[i] = prefixSum[i - 1] + nums[i];
        }

        int[] result = new int[queries.length];
        for (int j = 0; j < queries.length; j++) {
            int pos = Arrays.binarySearch(prefixSum, queries[j]);
            System.out.println(pos);
            if (pos < 0) {
                pos = -pos - 1; // Если элемент не найден, находим место вставки
            } else {
                pos += 1; // Если нашли точное совпадение, берём на 1 больше
            }
            result[j] = pos;
        }

        return result;
    }

    public static int pivotInteger(int n) {

        int[] prefix_sum = new int[n + 1];
        for (int i = 1; i < n + 1; i++) {
            prefix_sum[i] += prefix_sum[i - 1] + i;
        }

        for (int i = 1; i < n + 1; i++) {
            if(prefix_sum[i] == prefix_sum[n] - prefix_sum[i - 1])
                return i;
        }
        return -1;
    }


//    int[] array = {1,2,3,4,5};
//    int[] array1 = {1,4,2,5,3};
//    int[] array2 = {1,2};
//    int[] array3 = {1,2,3,4,5,6,7,8,9,2,2,3,4,5,6,7,4,2,4,5,62,7,5}; // it was 14178
//    int[] array4 = {6,9,14,5,3,8,7,12,13,1}; // it was 1098 except 878
//
//        System.out.println(sumOddLengthSubArrays(array4));

    public static int sumOddLengthSubArrays(int[] arr) {
        int[] prefix_sum = new int[arr.length * arr.length];
        int i =0;
        for (; i < arr.length; i++) {
            prefix_sum[i] = arr[i];
        }
        for (int k = 2, u = 0; k < arr.length; k = k + 2) {
            for (int j = k; j < arr.length; j++) {
                prefix_sum[i++] = arr[j] + arr[j - 1] + prefix_sum[u++];
            }
            u = u + 2;
        }
        return Arrays.stream(prefix_sum).sum();
        //        int i = 0;
//        for (int k = 0, u = 0; k < arr.length; k++) {
//            prefix_sum[i] = arr[k]; // 1, 4, 2, ...,
//            i++;
//            if(k % 2 == 0 && k >= 2) { //
//                for (int j = k; j < arr.length; j++) {
//                    prefix_sum[i++] = arr[j] + arr[j - 1] + prefix_sum[u];
//                    u++;
//                }
//            }
//
//        }
//        int len = arr.length;
//        int[] prefix_sum = new int[len];
//        int[] prefix_sumX3 = new int[len / 3];
//        int sum = 0;
//        prefix_sum[0] = arr[0];
//        int sum = prefix_sum[0];
//        for (int i = 1; i < len; i++) {
//            prefix_sum[i] = prefix_sum[i - 1] + arr[i];
//        }
//        sum = prefix_sum[prefix_sum.length - 1];
//        System.out.println(Arrays.toString(prefix_sum));
//        System.out.println(sum + " - sum");
//        sum += arr[0];
//        for(int i = 1; i < arr.length; i++){
//            sum += arr[i];
//            if ((i + 1) % 2 != 0){
//                for (int j = 0; j + 2 < arr.length; j++) {
//                    sum += ;
//                }
//            }
//        }
//
//        return sum;
    }


//    int[][] array = {{1,2}, {3, 4}, {5, 6}}; // 2 5
//    int[][] array1 = {{1,10}, {10, 20}}; // 21 21
//    int[][] array2 = {{1,1}}; // 1 50
//        System.out.println(isCovered(array2, 1, 50));

    public static boolean isCovered(int[][] ranges, int left, int right) {
            int[] used = new int[52];

            for(int i = 0; i < ranges.length; i++){
                used[ranges[i][0]]++;
                used[ranges[i][1] + 1]--;
            }

            for (int i = 1; i < used.length; i++) {
                used[i] += used[i - 1];
            }
            System.out.println(Arrays.toString(used));
            for (int i = left; i < right + 1; i++) {
                if(used[i] == 0)
                    return false;

            }
            return true;
    }



    public int numberOfPoints(List<List<Integer>> nums) {
        int n = 0;
        for(List<Integer> i : nums){
            n = Math.max(n, i.get(1));
        }
        int[] used = new int[n+2];

        for(List<Integer> i : nums){
            used[i.get(0)]++;
            used[i.get(1) + 1]--;
        }
        System.out.println(Arrays.toString(used));

        for(int i = 1; i < used.length; i++){
            used[i] += used[i - 1];
        }
        System.out.println(Arrays.toString(used));

        int sum = 0;
        for(int i = 0; i < used.length; i++){
            if(used[i] != 0) {
                sum++;
            }
        }

        return sum;

    }
}
