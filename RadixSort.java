import java.util.Arrays;

public final class RadixSort {
    public static void sort(int[] a) {
        int[] source = a;
        int[] target = new int[a.length];
        for (int shift = 0; shift < Integer.SIZE; shift += 8) {
            int[] offsets = new int[256];
            for (int value : source) offsets[digit(value, shift)]++;
            int next = 0;
            for (int i = 0; i < offsets.length; i++) {
                int count = offsets[i];
                offsets[i] = next;
                next += count;
            }
            for (int value : source) target[offsets[digit(value, shift)]++] = value;
            int[] temp = source;
            source = target;
            target = temp;
        }
        // Four passes place the final result back in the original array.
    }

    private static int digit(int value, int shift) {
        return ((value ^ Integer.MIN_VALUE) >>> shift) & 255;
    }

    public static void main(String[] args) {
        int[] values = {5, -2, 4, 4, 0};
        sort(values);
        System.out.println(Arrays.toString(values));
    }
}
