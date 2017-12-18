# Radix Sort in Java

Distribute values into byte buckets from least to most significant, preserving order within each bucket. Flip the sign bit during digit extraction to handle negative integers.

## Big O complexity

For n elements, the implementation uses O(d(n + b)) time and O(n + b) auxiliary space. For Java integers, d = 4 byte passes and b = 256 buckets, giving O(n) time and space.

## Run

```sh
javac RadixSort.java
java RadixSort
```

Expected output

```text
[-2, 0, 4, 4, 5]
```
