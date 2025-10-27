# Lab 8: Recursion
**Software Construction**  
**Abdullah Ijaz - SE-14-B-465756**

## Overview
This project contains implementations of recursive algorithms for file searching and string permutation generation, along with comprehensive JUnit test suites.

## Project Structure
```
Lab_8_Abdullah_Ijaz_SE_14_B_465756/
├── src/
│   ├── main/java/
│   │   ├── FileSearch.java              # Recursive file search utility
│   │   ├── FileSearchMain.java          # CLI for file search
│   │   ├── StringPermutations.java      # Recursive permutation generator
│   │   └── PermutationMain.java         # CLI for permutations
│   └── test/java/
│       ├── FileSearchTest.java          # Tests for file search
│       └── StringPermutationsTest.java  # Tests for permutations
├── pom.xml                               # Maven build configuration
└── README.md                             # This file
```

## Task 1: Recursive File Search

### Features
- Recursively search for files in directories and subdirectories
- Case-sensitive and case-insensitive search modes
- Search for multiple files in a single run
- Count occurrences of specific files
- Comprehensive error handling

### Classes

#### FileSearch.java
Core utility class for recursive file searching.

**Key Methods:**
- `searchFile(String directoryPath, String fileName)` - Search for a single file
- `searchMultipleFiles(String directoryPath, String... fileNames)` - Search for multiple files
- `countFileOccurrences(String directoryPath, String fileName)` - Count file occurrences
- `setCaseSensitive(boolean)` - Set case sensitivity

**Time Complexity:** O(n) where n is the number of files in the directory tree

#### FileSearchMain.java
Command-line interface for file search operations.

**Usage:**
```bash
# Search for a single file
java FileSearchMain "C:\Users\Documents" "README.txt"

# Case-insensitive search
java FileSearchMain --case-insensitive "C:\Users" "readme.txt"

# Search for multiple files
java FileSearchMain "C:\Project" "file1.txt" "file2.txt" "file3.txt"

# Display help
java FileSearchMain
```

### Example Output
```
Searching for file: README.txt
In directory: C:\Project
Case sensitive: true
-------------------
Found 2 occurrence(s):
  - C:\Project\README.txt
  - C:\Project\docs\README.txt
```

---

## Task 2: Recursive String Permutations

### Features
- Generate all permutations using recursive algorithm
- Generate all permutations using iterative algorithm
- Handle duplicate characters
- Exclude duplicate permutations (optional)
- Performance comparison between recursive and iterative approaches

### Classes

#### StringPermutations.java
Core utility class for generating string permutations.

**Key Methods:**
- `generatePermutationsRecursive(String)` - Generate permutations using recursion
- `generatePermutationsIterative(String)` - Generate permutations using iteration
- `comparePerformance(String)` - Compare both approaches
- `setAllowDuplicates(boolean)` - Control duplicate handling

**Time Complexity Analysis:**
- **Recursive:** O(n! * n) where n is the string length
  - n! permutations are generated
  - Each permutation requires n character placements
- **Iterative:** O(n! * n²) where n is the string length
  - Similar to recursive but with additional overhead from array manipulation

#### PermutationMain.java
Interactive and command-line interface for permutation generation.

**Usage:**

**Command-line mode:**
```bash
# Generate permutations recursively
java PermutationMain abc

# Use iterative algorithm
java PermutationMain --iterative abc

# Exclude duplicate permutations
java PermutationMain --no-duplicates aab

# Compare performance
java PermutationMain --compare hello
```

**Interactive mode:**
```bash
java PermutationMain
```
Then follow the prompts to enter strings and choose options.

### Example Output
```
Generating permutations for: "abc"
Allow duplicates: true
Mode: recursive
====================================

Generated 6 permutation(s)
Time taken: 0 ms

Permutations:
  1. abc
  2. acb
  3. bac
  4. bca
  5. cab
  6. cba
```

---

## Task 3: Testing Recursive Programs

### Test Coverage

#### FileSearchTest.java (16 test cases)
**Base Cases:**
- Empty directory search
- Single file in root directory
- File not found

**Recursive Cases:**
- Nested directory structures
- Deeply nested directories (5+ levels)
- Multiple occurrences of same file

**Edge Cases:**
- Null and empty inputs
- Non-existent directories
- Case sensitivity (sensitive vs insensitive)
- Absolute path verification

**Enhancements:**
- Multiple file search
- File occurrence counting
- Case-insensitive search

#### StringPermutationsTest.java (21 test cases)
**Base Cases:**
- Empty string
- Single character
- Two characters

**Recursive Cases:**
- Three characters (6 permutations)
- Multiple characters with verification
- All unique characters

**Edge Cases:**
- Null input handling
- Duplicate characters
- All same characters
- Case-sensitive characters
- Numeric characters

**Enhancements:**
- Duplicate exclusion
- Iterative algorithm verification
- Consistency between recursive and iterative
- Long input performance
- Permutation correctness verification

### Running Tests
```bash
# Compile the project
mvn compile

# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=FileSearchTest
mvn test -Dtest=StringPermutationsTest

# Run with verbose output
mvn test -X
```

---

## Build and Run Instructions

### Prerequisites
- Java 11 or higher
- Maven 3.6 or higher (optional, for testing)

### Manual Compilation and Execution

**Compile:**
```bash
javac -d bin -sourcepath src/main/java src/main/java/*.java
```

**Run Task 1 - File Search:**
```bash
java -cp bin FileSearchMain "directory_path" "filename"
```

**Run Task 2 - Permutations:**
```bash
java -cp bin PermutationMain "input_string"
```

### Maven Build

**Build and test:**
```bash
mvn clean compile test
```

**Package JAR:**
```bash
mvn package
```

---

## Algorithm Details

### Recursive File Search Algorithm
```
function searchFileRecursive(directory, fileName, results):
    if directory has no files:
        return
    
    for each item in directory:
        if item is a directory:
            searchFileRecursive(item, fileName, results)  // Recursive call
        else:
            if item.name matches fileName:
                results.add(item.path)  // Base case
```

### Recursive Permutation Algorithm
```
function generatePermutations(chars, index, results):
    if index == chars.length - 1:
        results.add(chars)  // Base case
        return
    
    for i from index to chars.length:
        swap(chars, index, i)
        generatePermutations(chars, index + 1, results)  // Recursive call
        swap(chars, index, i)  // Backtrack
```

---

## Specifications and Documentation

### Specifications
All classes include:
- **Javadoc comments** for all public methods
- **Method specifications** describing inputs, outputs, and behavior
- **Complexity analysis** for algorithms
- **Error handling** with meaningful exception messages

### Key Design Decisions
1. **Error Handling:** Use IllegalArgumentException for invalid inputs
2. **Flexibility:** Support both recursive and iterative approaches
3. **Modularity:** Separate core logic from UI/main classes
4. **Testing:** Comprehensive edge case coverage
5. **Performance:** Efficient algorithms with documented complexity

---

## Test Results Summary

Expected test coverage:
- **FileSearchTest:** 16/16 tests passing
- **StringPermutationsTest:** 21/21 tests passing

All tests cover:
- Base cases
- Recursive cases
- Edge cases
- Enhancements

---

## Author Information
- **Name:** Abdullah Ijaz
- **Roll Number:** SE-14-B-465756
- **Course:** Software Construction
- **Lab:** Lab 8 - Recursion

---

## License
This project is created for educational purposes as part of the Software Construction course.

#   l a b 8  
 