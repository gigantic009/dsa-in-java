# Hashing — Membership, Frequencies and Grouping

## Implemented examples

- [Two Sum](TwoSum.java) — LeetCode 1
- [Contains Duplicate](ContainsDuplicate.java) — LeetCode 217
- [Group Anagrams](GroupAnagrams.java) — LeetCode 49; this implementation assumes lowercase English letters

## 1. HashMap and HashSet

A HashMap stores key/value pairs; a HashSet stores unique values. A hash function chooses a bucket, and equality determines whether keys represent the same value.

- Expected lookup, insertion and removal: O(1) under typical hash distribution.
- Worst-case behavior can be slower when many keys collide.
- Iteration order is not sorted and should not be relied on.
- Objects used as keys should have consistent equals and hashCode methods. Avoid changing fields that affect hashing while an object is stored as a key.

## 2. Worked trace: Two Sum

For [2, 7, 11, 15] with target 9:

1. At value 2, the needed complement is 7. It is not in the map, so store 2 → index 0.
2. At value 7, the needed complement is 2. The map contains it, so return [0, 1].

The lookup happens before insertion, so one array position cannot be used twice.

## 3. Frequency maps

For [1, 2, 1, 3, 2, 1], the frequency map becomes:

| Value | Count |
|---:|---:|
| 1 | 3 |
| 2 | 2 |
| 3 | 1 |

Use a frequency map when the problem asks how many times each value occurs, whether two collections have the same multiplicities, or which values are most frequent.

## 4. Group anagrams

For lowercase English words, a 26-element count array can act as a key. Words with the same letter counts belong to the same group. The implemented example uses this lowercase-English assumption; it is not a general Unicode anagram normalizer.

For n words of average length L, building all count keys takes O(n × L) time and storing the groups/keys takes O(n × L) space, with the alphabet size fixed at 26.

## Complexity

| Example | Expected time | Extra space |
|---|---|---|
| Contains Duplicate | O(n) | O(n) |
| Two Sum | O(n) | O(n) |
| Group Anagrams | O(n × L) | O(n × L) |

## Future practice (not implemented here)

- Frequency map exercise, array intersection and valid anagram.
- Longest consecutive sequence, subarray sum K, distinct window counts and four sum.
- Subarray XOR K.

## Checkpoint

Trace a map after every input element. Explain why lookup happens before insertion in Two Sum, and state the equality/hashCode contract for custom keys.
