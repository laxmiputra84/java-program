# Bubble Sort

## Problem

Given an array, sort the elements in ascending order.

Example:
Input:
5 4 3 2 1

Output:
1 2 3 4 5

-------------------------------------

## Problem Explanation (English)

We need to arrange the array from smallest to largest.
We repeatedly compare adjacent elements.
If the left element is greater than the right element, we swap them.
After every pass, the largest unsorted element moves to the end.

-------------------------------------

## ಕನ್ನಡ Explanation

ನಮಗೆ array ಅನ್ನು ascending order ನಲ್ಲಿ sort ಮಾಡಬೇಕು.

ಪ್ರತಿ ಬಾರಿ ಪಕ್ಕದ ಎರಡು elements ಅನ್ನು compare ಮಾಡುತ್ತೇವೆ.

Left element ದೊಡ್ಡದಿದ್ದರೆ swap ಮಾಡುತ್ತೇವೆ.

ಪ್ರತಿ pass ನಂತರ ದೊಡ್ಡ element ಕೊನೆಯ ಸ್ಥಾನಕ್ಕೆ ಹೋಗುತ್ತದೆ.

-------------------------------------

## Dry Run

5 4 3 2 1

Pass 1

5 > 4 ✅ Swap

4 5 3 2 1

5 > 3 ✅ Swap

4 3 5 2 1

5 > 2 ✅ Swap

4 3 2 5 1

5 > 1 ✅ Swap

4 3 2 1 5

Largest element is fixed.

-------------------------------------

## Pattern

Adjacent Comparison + Swapping

-------------------------------------

## Algorithm

1. Start from index 0.
2. Compare adjacent elements.
3. Swap if left > right.
4. Repeat until array is sorted.

-------------------------------------

## Time Complexity

Best: O(n)

Average: O(n²)

Worst: O(n²)

-------------------------------------

## Space Complexity

O(1)

-------------------------------------

## Interview Question

Why is it called Bubble Sort?

Answer:

Because after every pass, the largest element "bubbles" to the end of the array.

-------------------------------------

## My Mistakes

-