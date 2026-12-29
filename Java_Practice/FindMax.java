public class FindMax {
    static <T extends Number & Comparable<T>> T findMax(T a, T b) {
        return (a.compareTo(b) > 0) ? a : b;
    }
    public static void main(String[] args) {
        Integer int1 = 10, int2 = 20;
        System.out.println("Max of " + int1 + " and " + int2 + " is: " + findMax(int1, int2));

        Double double1 = 15.5, double2 = 12.3;
        System.out.println("Max of " + double1 + " and " + double2 + " is: " + findMax(double1, double2));

        Float float1 = 5.5f, float2 = 7.7f;
        System.out.println("Max of " + float1 + " and " + float2 + " is: " + findMax(float1, float2));
    }
}
