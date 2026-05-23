# Skyline Problem — Divide and Conquer (Java)

A Java implementation of the skyline problem using the divide and conquer strategy, developed as part of a Computer Algorithm Design course at Eskişehir Technical University.

## Problem

Given a set of buildings defined by (left, right, height), find the critical points that describe the visible outer silhouette (skyline) when viewed from a distance.

## My Contribution

Responsible for implementing:
- `MergeSort.java` — merge sort algorithm to sort and merge skyline segments
- `FindSkyline.java` — recursive divide and conquer logic to compute the skyline

## How It Works

1. Recursively splits the set of buildings into halves
2. Solves each half independently
3. Merges the resulting skylines using a modified merge sort

## Course

Computer Algorithm Design — Eskişehir Technical University, 2026
