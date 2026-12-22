import java.util.PriorityQueue;

public class TopKLargest2 {
    public static int findTopK(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : nums) {

            // Without set to remove duplicates, we can just add all elements to the min-heap
            // and maintain its size to k. The smallest element in the heap will be the kth 
            // largest element in the array.

            // if (!minHeap.contains(num)) { // Check for duplicates
            //     minHeap.offer(num);
            //     if (minHeap.size() > k) {
            //         minHeap.poll(); // remove the smallest in top K
            //     }
            // }

            minHeap.offer(num);
            if (minHeap.size() > k) {
                minHeap.poll(); // remove the smallest in top K
            }
        }

        return minHeap.poll();
    }

    public static void main(String[] args) {
        // int[] nums = { 3,2,1,5,6,4 };
        // int k = 2; // output: 5, the 2nd largest element

        // int result = TopKLargest2.findTopK(nums, k);
        // System.out.println(result);

        int[] nums2 = { 3,2,3,1,2,4,5,5,5,6 };
        int k2 = 4; // output : 5
        // if the expected value is 4 then we can use a set to remove duplicates and then find the kth largest element
        int result2 = TopKLargest2.findTopK(nums2, k2);
        System.out.println(result2);

        // Duplicate handling
    }
}


/*
✅ Approach 1: Sorting (Baseline)
Time: O(n log n)
Space: O(1) if in-place
Sort the array.

Return the kth largest → at index -k.
This works, but isn't optimal.

✅ Approach 2: Min-Heap (Efficient and Intuitive)
Time: O(n log k)
Space: O(k)
This is the most interview-friendly and practical method when sorting is not allowed.

What's a Min-Heap?
A min-heap is a data structure that always keeps the smallest item at the top. Think of it
like a container that holds k elements, and it always tosses out the smallest one to make room for a larger one.

Steps:
Create a min-heap of size k.
Go through each element in nums.
Add it to the heap.
If the heap size > k, remove the smallest element (to keep only the k largest).
At the end, the top of the heap is the kth largest.

Why does this work?
You're always keeping the k biggest numbers, and the smallest of them is the one you want (the kth largest overall).

✅ Approach 3: Quickselect (Advanced, Most Efficient)
Time: Average O(n)
Worst-case: O(n²)
Space: O(1)
This is based on the QuickSort partition logic. It’s tricky but very efficient.

Instead of fully sorting, we only partition around a pivot to focus on the part of the array that contains the k-th largest.

But it’s more complex and can be unstable in worst cases — use this if you're asked for best performance.
 */