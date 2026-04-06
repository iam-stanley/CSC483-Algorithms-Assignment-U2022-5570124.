package com.csc483;

import com.csc483.search.*;
import com.csc483.util.DataGenerator;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int n = 10000;
        Product[] products = DataGenerator.generateProducts(n);
        Arrays.sort(products, (a, b) -> a.getProductId() - b.getProductId());

        int targetId = products[n / 2].getProductId();

        long start = System.nanoTime();
        SearchAlgorithms.sequentialSearchById(products, targetId);
        long seqTime = (System.nanoTime() - start) / 1_000_000;

        start = System.nanoTime();
        SearchAlgorithms.binarySearchById(products, targetId);
        long binTime = (System.nanoTime() - start) / 1_000_000;

        System.out.println("Sequential Search: " + seqTime + " ms");
        System.out.println("Binary Search: " + binTime + " ms");
    }
}