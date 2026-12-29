public class GenericMax {

    static <T extends Number & Comparable<T>> T findMax(T a, T b) {
        if (a.compareTo(b) >= 0) {
            return a;
        } else {
            return b;
        }
    }

    public static void main(String[] args) {
        Integer a = 25, b = 40;
        Double c = 12.5, d = 18.7;
        Float e = 15.5f, f = 10.5f;

        System.out.println("Maximum Integer: " + findMax(a, b));
        System.out.println("Maximum Double: " + findMax(c, d));
        System.out.println("Maximum Float: " + findMax(e, f));
    }
}