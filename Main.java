package bt04;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập danh sách số điện thoại:");
        String list = sc.nextLine();
        String[] phoneArray = list.split(",");
        List<String> validPhone = new ArrayList<>();
        List<String> invalidPhone = new ArrayList<>();
        for (String p : phoneArray) {
            String phone = p.trim();
            try {
                InvalidPhoneNumberLengthException.validatePhoneNumber(phone);
                validPhone.add(phone);
            }
            catch (InvalidPhoneNumberLengthException e) {
                invalidPhone.add(phone + " : " + e.getMessage());
            }
        }
        System.out.println("Số điện thoại hợp lệ:");
        for (String vp : validPhone) {
            System.out.println(" - " + vp);
        }
        System.out.println("Số điện thoại không hợp lệ:");
        for (String vp : invalidPhone) {
            System.out.println(" - " + vp);
        }
        sc.close();
    }
}