package ru.moon.spring;

import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double c = scanner.nextDouble();

        double l = 1;
        double r = c;
        for (int i = 0; i < 100; i++) {
                double mid = (l + r) / 2.;
                if (mid * mid + Math.sqrt(mid) < c) {
                    l = mid;
                } else {
                    r = mid;
                }

        }
        System.out.println(r);

    }


//    Scanner scanner = new Scanner(System.in);
//    double c = scanner.nextDouble();
//        System.out.println(mySqrt(c));//2147395599

    public static double mySqrt(double x) {
        double l = 1;
        double r = x;
        for (int i = 0; i < 100; i++) {
                double mid = (l + r) / 2.;
                if (mid * mid + Math.sqrt(mid) < x) {
                    l = mid;
                } else {
                    r = mid;
                }

        }
        return r;
    }

    private static double squareOk(double mid, double x) {
        if(mid <= x/mid){
            return mid * mid;
        }
        return x;
    }

    private static double sqrtOk(double d, double x) {
        if(d * d <= x){
            System.out.println("Вычисление корня        " +  d);
            return d;
        }
        return x;
    }


    public static int binarySearch(int[] arr, int target){
        int l = 0;
        int r = arr.length - 1;
        int ans = 0;
        while(l <= r){
            System.out.println("Enter!");
            int mid = (l + r) / 2;
            if(arr[mid] >= target){ // ближнее число - >=, r = mid - 1, l = mid + 1,
                // если дальнее число - <=, l = mid + 1, r = mid - 1
                ans = mid;
//                l = mid + 1;
                r = mid - 1;
            }
            else{
//                r = mid - 1;
                l = mid + 1;
            }

        }
        return ans;
    }

    private static boolean ok(int mid, int[] arr, int x) {
        return arr[mid] <= x;
    }
}
