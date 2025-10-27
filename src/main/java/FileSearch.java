import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * FileSearch - A utility class for recursively searching files in a directory
 * 
 * This class provides methods to search for files within a directory and its
 * subdirectories. It supports case-sensitive and case-insensitive searches,
 * multiple file searches, and counting occurrences of files.
 * 
 * @author Abdullah Ijaz
 * @version 1.0
 */
public class FileSearch {
    
    private boolean caseSensitive;
    
    /**
     * Default constructor - creates a FileSearch instance with case-sensitive search
     */
    public FileSearch() {
        this.caseSensitive = true;
    }
    
    /**
     * Constructor with case sensitivity option
     * 
     * @param caseSensitive true for case-sensitive search, false otherwise
     */
    public FileSearch(boolean caseSensitive) {
        this.caseSensitive = caseSensitive;
    }
    
    /**
     * Searches for a single file in the given directory and its subdirectories
     * 
     * @param directoryPath the root directory to search in
     * @param fileName the name of the file to search for
     * @return a list of full paths where the file was found
     * @throws IllegalArgumentException if directoryPath is null or empty
     */
    public List<String> searchFile(String directoryPath, String fileName) {
        if (directoryPath == null || directoryPath.isEmpty()) {
            throw new IllegalArgumentException("Directory path cannot be null or empty");
        }
        if (fileName == null || fileName.isEmpty()) {
            throw new IllegalArgumentException("File name cannot be null or empty");
        }
        
        List<String> results = new ArrayList<>();
        File directory = new File(directoryPath);
        
        if (!directory.exists()) {
            System.err.println("ERROR: Directory does not exist: " + directoryPath);
            return results;
        }
        
        if (!directory.isDirectory()) {
            System.err.println("ERROR: Path is not a directory: " + directoryPath);
            return results;
        }
        
        searchFileRecursive(directory, fileName, results);
        return results;
    }
    
    /**
     * Recursive helper method to search for a file in the directory tree
     * 
     * @param directory the current directory to search in
     * @param fileName the name of the file to search for
     * @param results the list to store found file paths
     */
    private void searchFileRecursive(File directory, String fileName, List<String> results) {
        File[] files = directory.listFiles();
        
        if (files == null) {
            return;
        }
        
        for (File file : files) {
            if (file.isDirectory()) {
                // Recursive case: search in subdirectory
                searchFileRecursive(file, fileName, results);
            } else {
                // Base case: check if current file matches the search criteria
                String currentFileName = file.getName();
                
                if (matchesSearchCriteria(currentFileName, fileName)) {
                    results.add(file.getAbsolutePath());
                }
            }
        }
    }
    
    /**
     * Searches for multiple files in the given directory and its subdirectories
     * 
     * @param directoryPath the root directory to search in
     * @param fileNames the names of the files to search for
     * @return a map of file names to their found paths (list of full paths for each file)
     */
    public java.util.Map<String, List<String>> searchMultipleFiles(String directoryPath, String... fileNames) {
        java.util.Map<String, List<String>> results = new java.util.HashMap<>();
        
        for (String fileName : fileNames) {
            results.put(fileName, searchFile(directoryPath, fileName));
        }
        
        return results;
    }
    
    /**
     * Counts the number of times a specific file appears in the directory tree
     * 
     * @param directoryPath the root directory to search in
     * @param fileName the name of the file to count
     * @return the count of occurrences of the file
     */
    public int countFileOccurrences(String directoryPath, String fileName) {
        List<String> results = searchFile(directoryPath, fileName);
        return results.size();
    }
    
    /**
     * Sets the case sensitivity for search operations
     * 
     * @param caseSensitive true for case-sensitive search, false otherwise
     */
    public void setCaseSensitive(boolean caseSensitive) {
        this.caseSensitive = caseSensitive;
    }
    
    /**
     * Gets the current case sensitivity setting
     * 
     * @return true if case-sensitive, false otherwise
     */
    public boolean isCaseSensitive() {
        return caseSensitive;
    }
}

