# Linear-Time Sorted Array Merger

![Java](https://img.shields.io/badge/Language-Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Technique](https://img.shields.io/badge/Technique-Two--Pointer-0969DA?style=for-the-badge)

A **Java** implementation that merges two pre-sorted integer arrays into a single sorted array in linear $O(n + m)$ time.

## Overview
- **Two-Pointer Merging:** Compares elements across both sorted arrays simultaneously without requiring a secondary sort.
- **Tail Flushing:** Appends remaining elements cleanly once either input array is exhausted.

## Run Locally
    javac MergeSortedArrays.java
    java MergeSortedArrays
