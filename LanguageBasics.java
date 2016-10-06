// # tl;dr Java

// ## Language Basics

// Packages are a way to organize your code into logical divisions.  It's namespacing.
// If there is a package, it must be stated first.  Classes should be in a folder structure that resembles the packages (e.g. com/tldrjava).
package com.tldrjava;

// Import statements tell the compiler that we want to use classes that are defined outside of this class and are on the classpath.
// They come after the package statement, or first, if there is no package statement.
import java.util.ArrayList;
import java.util.List;

public class LanguageBasics {
  // ### Variables
  // The primitive types are
  // * `boolean` - `true` or `false`
  // * `byte`, `short`, `int`, `long` - small integers to large integers
  // * `float`, `double` - reasonable decimals to more precise decimals

  // An `int` literal doesn't require any special characters.
  private int count = 1;

  // A `double` literal includes a decimal and requires no special characters.
  private double incremental = 2.2;

  // `long` literals are suffixed with 'L'. A `long` can store integers that are twice as big (bit wise) as `int`.
  private long bigCount = 10L;

  // `float` literals are suffixed with 'f'. A `float` is half the size and precision of a double.
  private float floaty = 2.1f;

  // Single characters are represented using apostrophes around the character.
  private char oneCharacter = 'c';

  // Strings using quotes.  Single characters wrapped in quotes are strings, too.  A string is not a primitive type but it is final and immutable.
  private String moreCharacters = "Several characters";

  // Final variables can only be set at the time of declaration **or** in the constructor.  Once the value is set, it cannot be changed.
  private final boolean setByConstructor;

  // Since this variable is defined at declaration, it can never be changed even in a constructor.
  private final double cantChange = 2.1;

  private String[] messages = new String[] {
    "Welcome to tl;dr Java",
    "Have fun learning Java"
  };

  // ### Constructors

  // A constructor without parameters is called the "default constructor". If no constructors are defined, the compiler will inject a parameterless constructor.
  public LanguageBasics() {
    setByConstructor = false;
  }

  public LanguageBasics(int count) {
    setByConstructor = true;
    this.count = count;
  }

  // Method definitions follow the form of:
  // 1. start with a scope (optional)
  // 1. possibly followed by `final` and/or `static` (both are optional)
  // 1. definitely followed by a return type. Use `void` if nothing is returned
  // 1.
  public int getCount() {
    return count;
  }

  public void count() {
    count++;
  }
}

