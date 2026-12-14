# leetcode-java

Günlük DSA + LeetCode hattı (20-30 dk/gün). Çözümler Java 21, testler JUnit 5 + AssertJ.

## Yapı

```
src/main/java/com/anil/leetcode/<pattern>/P<NNNN><ProblemAdi>.java
src/test/java/com/anil/leetcode/<pattern>/P<NNNN><ProblemAdi>Test.java
```

Pattern paketleri: `arrayshashing`, `twopointers`, `slidingwindow`, `stack`, `binarysearch`,
`linkedlist`, `trees`, `heap`, `design`, `graphs`, `dp`.

## Kurallar

1. Her çözümün Javadoc'unda: link, pattern, yaklaşım, time/space complexity, trade-off.
2. Her çözümün parametrik bir testi olur (edge case'ler dahil).
3. 25 dakikada çözülemezse `PROGRESS.md`'de `REVIEW` olarak işaretle.
4. Commit mesajı: `feat(arrayshashing): 1 two sum` (Conventional Commits).

## Çalıştırma

```bash
mvn test                                   # tüm testler
mvn test -Dtest=P0001TwoSumTest            # tek problem
```

İlerleme: [PROGRESS.md](PROGRESS.md)
