

## Research update: data-structure design and search-state practice (13 Dec 2026)

A targeted coverage check against recent pattern-first interview curricula suggests useful practice in **API-style data structure design** and **search where the state is more than a single node/cell**. These are learning recommendations—not claims about company question frequency. Use canonical public problem pages for requirements; this repository adds only original study prompts and pattern notes.

| Pattern / skill | Problem | Difficulty | What to practise |
|---|---|---|---|
| Hash map + doubly linked list; O(1) operations | [LRU Cache — LeetCode 146](https://leetcode.com/problems/lru-cache/) | Medium | Define recency precisely; handle update vs insert, eviction, capacity one and repeated keys; explain why a plain queue cannot support O(1) promotion |
| Ordered map / binary search over timestamps | [Time Based Key-Value Store — LeetCode 981](https://leetcode.com/problems/time-based-key-value-store/) | Medium | Multiple values for one key, non-exact timestamp lookup, monotonic timestamp assumption, and binary-search boundary behavior |
| BFS over implicit word graph | [Word Ladder — LeetCode 127](https://leetcode.com/problems/word-ladder/) | Hard | Define neighbors without materializing every edge; visitation timing, shortest-path guarantee, absent end word and complexity of wildcard buckets |
| Trie + backtracking on a grid | [Word Search II — LeetCode 212](https://leetcode.com/problems/word-search-ii/) | Hard | Combine prefix pruning with visited-cell restoration; avoid duplicate output; discuss trie pruning after a word is found and board/word constraints |

### Interview follow-up drills

- **LRU Cache:** What changes if capacity is zero? Which operations must update recency? Why must map and list updates remain consistent after eviction?
- **TimeMap:** Why is binary search valid only if per-key timestamps are ordered? What should a lookup return when the query precedes the first timestamp?
- **Word Ladder:** Compare ordinary BFS with bidirectional BFS. What is the correct visited key when using wildcard buckets, and how do you avoid repeatedly expanding a bucket?
- **Word Search II:** What invariant guarantees that the current path contains no repeated cell? When is it safe to remove a trie branch? Explain the worst-case search cost and why pruning helps without changing correctness.

### Sources and provenance

- [Masai — DSA interview patterns and practice problems, updated 12 Dec 2026](https://www.masaischool.com/resources/dsa-interview-questions): pattern-led practice and coverage guidance.
- [TeachTrails — 100 DSA problems by pattern, published 8 Dec 2026](https://teachtrails.com/dsa/dsa-interview-problem-list/): beginner-oriented study sequencing and problem coverage.
- [InterviewTech — coding pattern learning path](https://www.interviewtech.in/series/coding/): concept-first explanations for hashing, windows, DSU, intervals, DP and search patterns.

Sources are study guides, not official employer question banks. Titles, IDs and difficulty labels above refer to the linked LeetCode catalog entries; verify the platform's current metadata when using them in a formal tracker. No problem statements, editorial solutions or proprietary workbook content are reproduced.
