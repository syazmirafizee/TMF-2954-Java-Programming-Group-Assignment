/*
 * Project: TMF2954 Java Programming Group Assignment
 * File: Learnable.java
 * Creator: Member 1
 * Tester: To be confirmed
 *
 * Purpose:
 * This interface defines the required methods
 * for educational lesson content in the learning module.
 */

public interface Learnable {

    // Returns the lesson title
    String getTitle();

    // Returns the lesson explanation
    String getExplanation();

    // Returns the Java code example
    String getCodeExample();

    // Returns the expected program output
    String getExpectedOutput();

    // Returns the lesson image path
    String getImagePath();
}