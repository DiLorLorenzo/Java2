package Es1;

public class Main {

    public static boolean stringaPariDispari(String s) {
        if (s.length() % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        String parola1 = "cane";
        String parola2 = "java";
        String parola3 = "hello";

        System.out.println(stringaPariDispari(parola1)); // true
        System.out.println(stringaPariDispari(parola2)); // true
        System.out.println(stringaPariDispari(parola3)); // false
    }
}
