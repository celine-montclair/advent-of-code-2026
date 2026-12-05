
# Advent of Code 2026
[![Java CI](https://github.com/celine-montclair/advent-of-code-2026/actions/workflows/ci.yml/badge.svg)](https://github.com/celine-montclair/advent-of-code-2026/actions/workflows/ci.yml)
![Java](https://img.shields.io/badge/Java-17-ED8B00)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36)
![JUnit](https://img.shields.io/badge/JUnit-5-25A162)
![Progress](https://img.shields.io/badge/Stars-8%2F24-yellow)
A Java-based programming practice repository focused on
algorithmic problem-solving, software quality, and
continuous learning.

## Technology Stack

- Java 17
- Apache Maven
- JUnit 5
- Git

## Engineering Principles

- Separation of concerns
- Clean and expressive code
- Defensive programming
- Immutability
- Automated testing
- Incremental refactoring
- Algorithm complexity analysis


## Progress

| Day | Challenge | Part 1 | Part 2 | Tests |
|-----|-----------|--------|--------|-------|
| 01 | Dusty Shed | Completed | Completed | 7/7 |
| 02 | Fulminating Farmland | Completed | Completed | 18/18 |
| 03 | Foggy Forest | Completed | Completed | 22/22 |
| 04 | Perilous Pier | Completed | Completed | 29/29 |



## Architecture

The project separates input processing, algorithmic
logic, and application orchestration to improve
maintainability and testability.

## Algorithm Complexity

### Day 01

- Time complexity: O(n + k log k)
- Auxiliary algorithm space: O(k)
- Total space including input: O(n + k)

Where n is the number of input elements and k is
the number of distinct identifiers.

### Day 02

- Part 1: Modular arithmetic
- Part 2: Greedy algorithm and frequency counting
- Time complexity: O(n)
- Auxiliary algorithm space: O(1)
- Total space including input: O(n)


Where n is the number of instructions.


### Day 03

- Part 1: Axis-aligned square detection
- Part 2: Rotated square detection using vector geometry
- Part 1 time complexity: O(RC + sum(t_i²))
- Part 1 auxiliary space: O(R + C)
- Part 2 time complexity: O(RC + T²)
- Part 2 auxiliary space: O(R + T)


### Day 04

- Part 1: Minimum period detection with wildcard constraints.
- Part 2: Document concatenation and global periodicity detection.
- Technique: Modular arithmetic and early conflict detection.
- Part 1 time complexity: O(sum(n_i²))
- Part 1 auxiliary space: O(max(n_i))
- Part 2 time complexity: O(N²)
- Part 2 auxiliary space: O(N)

Where:
- n_i is the length of barcode i.
- N is the total length of the concatenated document.

Both parts reuse the same period detection algorithm,
avoiding duplicated logic and unnecessary allocations.


Where:
- R is the number of rows.
- C is the number of columns.
- T is the total number of trees.
- t_i is the number of trees in row i.

## Running Tests

```bash
mvn clean test
```

## Learning Approach

This project includes AI-assisted implementations
and technical guidance as part of a structured
software engineering learning journey.

## Puzzle Inputs

Personal puzzle inputs and original puzzle statements
are not distributed in this repository.

## References

- https://adventofcode.com/2026
