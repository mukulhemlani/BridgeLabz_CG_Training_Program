public class Q5maxsumsubarray {
    public static void main(String[] args) {
        int[] a = {-2, 1, -3, 4, -1, 2, 1, -5};
        int sum = a[0];
        int cs = a[0];
        for (int i = 01; i <a.length ; i++) {
            sum = Math.max(a[i],sum + a[i]);
            cs = Math.max(cs,sum);
        }
        System.out.println(cs);
    }
}
