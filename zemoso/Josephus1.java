/*
The Josephus Problem is a classic theoretical problem related to a group of people standing in a circle waiting to be eliminated. 
Every k-th person is eliminated in the circle until only one survives.

🧠 Problem Statement

Given:
n people in a circle (numbered from 1 to n)
A step size k — every k-th person is eliminated
Goal: Find the position (1-based) of the person who survives.
 */
/*
Suppose n = 5 and k = 2.
People (i)	    Calculation	    Survivor index
1	            Base case	        0
2	            (0 + 2) % 2	        0
3	            (0 + 2) % 3	        2
4	            (2 + 2) % 4	        0
5	            (0 + 2) % 5	        2
The final index is 2.
Converting to 1-based indexing:
2 + 1 = 3

Answer: Person 3 survives.
Complexity
- Time: O(n) — the loop runs n - 1 times.
- Space: O(1) — only one extra variable is used.

One important detail: This implementation assumes n >= 1 and k >= 1. If n = 0, the function needs input validation.
*/
// 1823. Find the Winner of the Circular Game
public class Josephus1 {

    //Iterative function to find the position of the survivor
    public static int josephus(int n, int k) {

        // Base case: If there's only one person, they are the survivor
        if (n == 1) {
            return 1;
        }
        int survivor = 0;

        // Loop through each number of people from 2 to n
        // starting from 2 because the base case for 1 person is already handled
        for (int i = 2; i <= n; i++) {
            // Update the position of the survivor based on the current number of people
            survivor = (survivor + k) % i;
        }

        // Convert from 0-based index to 1-based index
        return survivor + 1;
    }
    //Recursive function to find the position of the survivor
    //n: number of people, k: step size
    public static int findSurvivor(int n, int k) {
        if (n == 1) {
            return 1;
        } else {
            return (findSurvivor(n - 1, k) + k - 1) % n + 1;
        }
    }

    public static void main(String[] args) {
        int n = 7; // Number of people
        int k = 3; // Step size
        int survivor = findSurvivor(n, k);
        System.out.println("The survivor is at position: " + survivor);
    }
}