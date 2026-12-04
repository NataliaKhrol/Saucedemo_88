public class Main {
    public static void main(String[] args) {
        String number = "1111 2222 3333 4444";
        String last = number.substring(14);
        String mask = "**** **** ****";
        String maskNumber = mask + last;
        System.out.println(maskNumber);
    }
}