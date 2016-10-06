// # tl;dr Java

// ## Getting Started

// ### Class

// Classes are the starting point for everything you create in Java.
// **All** classes implicitly extend from `java.lang.Object`.
// Each top-level class must be in a file of the same name.
// Class names use camel case with an upper-case first letter.
public class GettingStarted {
  // ### Comments

  // A single-line comment starts with `//`.
  // Multi-line comments start with `/*` and end with `*/`.
  /* A multiline comment can start on one line
     and keep going on the lines after it.

     Even with spaces between the lines.
     On and on until it encounters these closing characters
     anywhere in the text. -> */

  private String message = "Hello world!";

  // ### Main method

  // This is the entry point for any Java class that is called by the JVM directly from the command line (e.g. java GettingStarted).  This method must always follow this form.
  public static void main(String[] argv) {
    System.out.println(message);
  }
}

