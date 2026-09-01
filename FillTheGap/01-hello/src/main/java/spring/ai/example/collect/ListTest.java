package spring.ai.example.collect;

import java.util.*;

public class ListTest {
    private static final int COUNT = 100_000;  // 10 万条
    public static void main(String[] args) {

            // 1. ArrayList 头部插入
            List<Integer> arrayList = new ArrayList<>();
            long start = System.nanoTime();
            for (int i = 0; i < COUNT; i++) {
                arrayList.add(0, i);   // 每次在索引 0 处插入
            }
            long end = System.nanoTime();
            System.out.printf("ArrayList 头部插入 %d 条耗时: %.2f ms%n", COUNT, (end - start) / 1_000_000.0);

            // 2. ArrayList 尾部插入
            arrayList = new ArrayList<>();
            start = System.nanoTime();
            for (int i = 0; i < COUNT; i++) {
                arrayList.add(i);      // 尾部追加
            }
            end = System.nanoTime();
            System.out.printf("ArrayList 尾部插入 %d 条耗时: %.2f ms%n", COUNT, (end - start) / 1_000_000.0);

            // 3. LinkedList 头部插入
            LinkedList<Integer> linkedList = new LinkedList<>();
            start = System.nanoTime();
            for (int i = 0; i < COUNT; i++) {
                linkedList.addFirst(i); // 头部插入（等价于 add(0,i)）
            }
            end = System.nanoTime();
            System.out.printf("LinkedList 头部插入 %d 条耗时: %.2f ms%n", COUNT, (end - start) / 1_000_000.0);

            // 4. LinkedList 尾部插入
            linkedList = new LinkedList<>();
            start = System.nanoTime();
            for (int i = 0; i < COUNT; i++) {
                linkedList.add(i);      // 尾部追加（等价于 addLast）
            }
            end = System.nanoTime();
            System.out.printf("LinkedList 尾部插入 %d 条耗时: %.2f ms%n", COUNT, (end - start) / 1_000_000.0);
        }
    }


