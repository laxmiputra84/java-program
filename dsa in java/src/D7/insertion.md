# Insertion Sort

## Definition
Insertion Sort inserts each element into its correct position in the sorted part of the array.

## Kannada
ಒಂದು element (key) ಅನ್ನು ತೆಗೆದುಕೊಂಡು,
ಅದನ್ನು sorted ಭಾಗದಲ್ಲಿ ಸರಿಯಾದ ಸ್ಥಾನಕ್ಕೆ insert ಮಾಡುತ್ತೇವೆ.

---

## Steps

1. Start from the second element.
2. Store current element in `key`.
3. Compare `key` with previous elements.
4. Shift larger elements to the right.
5. Insert `key` in the correct position.

---

## Example

Input:
5 2 4 6 1 3

Output:
1 2 3 4 5 6

---

## Pattern

Take Key

↓

Shift

↓

Insert

---

## Time Complexity

- Best: O(n)
- Average: O(n²)
- Worst: O(n²)

---

## Space Complexity

O(1)

---

## Interview Point

- Uses **Shift**, not Swap.
- Good for small or nearly sorted arrays.

---

## Keywords

- Key
- Shift
- Insert
- Sorted Part