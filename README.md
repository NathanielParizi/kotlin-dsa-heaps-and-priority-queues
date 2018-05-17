# Heaps and priority queues in Kotlin

Keep the k largest values in a min-heap. For merging, keep one cursor per active sorted array.

## Big O complexity

Selection takes O(n log(k+1)) time and O(k) space. Merging s arrays with N total elements takes O(s+N log(s+1)) time and O(s) extra space beyond output.

## Run the example and tests

```sh
kotlinc Solution.kt Tests.kt -d example.jar
kotlin -classpath example.jar SolutionKt
kotlin -classpath example.jar Tests
```

Example output

```text
5
```
