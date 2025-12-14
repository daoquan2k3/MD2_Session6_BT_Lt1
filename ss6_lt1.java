package ss6;

import java.util.Arrays;
import java.util.Scanner;

public class ss6_lt1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Số lượng sinh viên: ");
        int n = sc.nextInt();
        sc.nextLine();
        String[] name = new String[n];
        float[] point = new float[n];
        float avgPoint = 0;
        float sumPoint = 0;
        float maxPoint = point[0];
        float minPoint = point[0];
        int count = 0;
        do {
            System.out.println("*************MENU*************");
            System.out.println("1. Nhập danh sách điểm sinh viên.");
            System.out.println("2. In danh sách điểm");
            System.out.println("3. Tính điểm trung bình của các sinh viên");
            System.out.println("4. Tìm điểm cao nhất và thấp nhất");
            System.out.println("5. Đếm số lượng sinh viên đaạt và trượt");
            System.out.println("6. Sắp xếp điểm tăng dần");
            System.out.println("7. Thống kê số lươợng sinh viên giỏi và xuất sắc");
            System.out.println("8. Thoát");
            System.out.println("Nhập lựa chọn của bạn: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    for (int i = 0; i < n; i++) {
                        System.out.println("Sinh viên thứ "+ (i+1) + ":");
                        System.out.println("Nhập tên: ");
                        name[i] = sc.nextLine();
                        System.out.println("Nhập điểm: ");
                        point[i] = sc.nextFloat();
                        sc.nextLine();
                    }
                    break;
                case 2:
                    for (int i = 0; i < n; i++) {
                        System.out.printf("%-5s %d: Tên: %-20s | Điểm: %.2f\n",
                                "SV", (i+1), name[i], point[i]);
                    }
                    break;
                case 3:
                    for (int i = 0; i < n; i++) {
                        sumPoint += point[i];
                    }
                    avgPoint = sumPoint / n;
                    System.out.println("Đểm trung bình của các sinh viên là: " + avgPoint);
                    break;
                case 4:
                    for (int i = 0; i < n; i++) {
                        if(maxPoint < point[i]) {
                            maxPoint = point[i];
                        }
                        System.out.println("Điểm cao nhất: "+   maxPoint);
                        if(minPoint > point[i]) {
                            minPoint = point[i];
                        }
                        System.out.println("Điểm thấp nhất: "+ minPoint);
                    }
                    break;
                case 5:
                    for (int i = 0; i < n; i++) {
                        if (point[i] >= 5) {
                            System.out.println("Đạt");
                        } else if (point[i] >= 8) {
                            System.out.println("Giỏi");
                        } else {
                            System.out.println("Trượt");
                        }
                    }
                    break;
                case 6:
                    bubbleSort(point);
                    System.out.println("Danh sách sau khi sắp xếp là: " + Arrays.toString(point));
                    break;
                case 7:
                    for (int i = 0; i < n; i++) {
                        if(point[i] >= 8) {
                            count++;
                        }
                    }
                    System.out.println("Số lượng sv giỏi/xuất sắc là: " + count);
                    break;
                case 8:
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ");
                    break;
            }
        } while (true);
    }
    public static void bubbleSort(float[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    float temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}
