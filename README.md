# leetcode-java

Daily DSA + LeetCode practice in Java 21, tested with JUnit 5 + AssertJ.

## Structure

```
src/main/java/com/anil/leetcode/<pattern>/P<NNNN><ProblemName>.java
src/test/java/com/anil/leetcode/<pattern>/P<NNNN><ProblemName>Test.java
```

Pattern packages: `arrayshashing`, `twopointers`, `slidingwindow`, `stack`, `binarysearch`,
`linkedlist`, `trees`, `heap`, `design`, `graphs`, `dp`.

## Conventions

1. Each solution's Javadoc includes: link, pattern, approach, time/space complexity, trade-offs.
2. Each solution has a parameterized test, including edge cases.
3. If not solved within 25 minutes, mark it as `REVIEW` in `PROGRESS.md`.
4. Commit messages follow Conventional Commits: `feat(arrayshashing): 1 two sum`.

## Running

```bash
mvn test                          # all tests
mvn test -Dtest=P0001TwoSumTest   # single problem
```

Progress: [PROGRESS.md](PROGRESS.md)